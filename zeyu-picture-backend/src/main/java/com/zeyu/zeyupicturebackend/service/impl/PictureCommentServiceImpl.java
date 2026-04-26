package com.zeyu.zeyupicturebackend.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeyu.zeyupicturebackend.exception.BusinessException;
import com.zeyu.zeyupicturebackend.exception.ErrorCode;
import com.zeyu.zeyupicturebackend.exception.ThrowUtils;
import com.zeyu.zeyupicturebackend.mapper.PictureCommentMapper;
import com.zeyu.zeyupicturebackend.model.dto.comment.CommentQueryRequest;
import com.zeyu.zeyupicturebackend.model.entity.Picture;
import com.zeyu.zeyupicturebackend.model.entity.PictureComment;
import com.zeyu.zeyupicturebackend.model.entity.User;
import com.zeyu.zeyupicturebackend.model.vo.CommentVO;
import com.zeyu.zeyupicturebackend.model.vo.UserVO;
import com.zeyu.zeyupicturebackend.service.PictureCommentService;
import com.zeyu.zeyupicturebackend.service.PictureService;
import com.zeyu.zeyupicturebackend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 图片评论服务实现
 */
@Slf4j
@Service
public class PictureCommentServiceImpl extends ServiceImpl<PictureCommentMapper, PictureComment>
        implements PictureCommentService {

    @Resource
    private PictureService pictureService;

    @Resource
    private UserService userService;

    @Override
    public Long addComment(PictureComment pictureComment, User loginUser) {
        // 校验图片是否存在
        Long pictureId = pictureComment.getPictureId();
        Picture picture = pictureService.getById(pictureId);
        ThrowUtils.throwIf(picture == null, ErrorCode.NOT_FOUND_ERROR, "图片不存在");

        // 如果是回复评论，校验父评论是否存在
        Long parentId = pictureComment.getParentId();
        if (parentId != null && parentId > 0) {
            PictureComment parentComment = this.getById(parentId);
            ThrowUtils.throwIf(parentComment == null, ErrorCode.NOT_FOUND_ERROR, "父评论不存在");

            // 设置根评论ID
            Long rootId = parentComment.getRootId();
            if (rootId == null || rootId == 0) {
                // 父评论就是根评论
                pictureComment.setRootId(parentId);
            } else {
                // 父评论也是回复
                pictureComment.setRootId(rootId);
            }
        }

        // 设置用户ID
        pictureComment.setUserId(loginUser.getId());

        // 保存评论
        boolean result = this.save(pictureComment);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR, "评论失败");

        return pictureComment.getId();
    }

    @Override
    public boolean deleteComment(Long commentId, User loginUser) {
        // 校验评论是否存在
        PictureComment comment = this.getById(commentId);
        ThrowUtils.throwIf(comment == null, ErrorCode.NOT_FOUND_ERROR, "评论不存在");

        // 仅本人或管理员可删除
        if (!comment.getUserId().equals(loginUser.getId()) && !userService.isAdmin(loginUser)) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }

        // 删除评论
        boolean result = this.removeById(commentId);
        return result;
    }

    @Override
    public Page<CommentVO> listCommentVOByPage(CommentQueryRequest commentQueryRequest) {
        long current = commentQueryRequest.getCurrent();
        long size = commentQueryRequest.getPageSize();
        Long pictureId = commentQueryRequest.getPictureId();
        Long userId = commentQueryRequest.getUserId();
        Long rootId = commentQueryRequest.getRootId();

        // 构建查询条件
        QueryWrapper<PictureComment> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(pictureId != null, "pictureId", pictureId);
        queryWrapper.eq(userId != null, "userId", userId);

        // 如果指定了rootId，查询该评论的所有回复
        if (rootId != null) {
            queryWrapper.eq("rootId", rootId);
        } else {
            // 否则只查询根评论（parentId为null或0）
            queryWrapper.and(wrapper -> wrapper.isNull("parentId").or().eq("parentId", 0));
        }

        queryWrapper.orderByDesc("createTime");

        // 查询数据
        Page<PictureComment> commentPage = this.page(new Page<>(current, size), queryWrapper);
        Page<CommentVO> commentVOPage = new Page<>(current, size, commentPage.getTotal());

        List<PictureComment> commentList = commentPage.getRecords();
        if (CollUtil.isEmpty(commentList)) {
            return commentVOPage;
        }

        // 转换为VO
        List<CommentVO> commentVOList = commentList.stream()
                .map(this::getCommentVO)
                .collect(Collectors.toList());

        // 如果是查询根评论，加载每个评论的回复列表（只加载前几条）
        if (rootId == null) {
            for (CommentVO commentVO : commentVOList) {
                List<PictureComment> replyList = this.list(
                        new QueryWrapper<PictureComment>()
                                .eq("rootId", commentVO.getId())
                                .orderByDesc("createTime")
                                .last("LIMIT 3")
                );
                if (CollUtil.isNotEmpty(replyList)) {
                    List<CommentVO> replyVOList = replyList.stream()
                            .map(this::getCommentVO)
                            .collect(Collectors.toList());
                    commentVO.setReplyList(replyVOList);
                }
            }
        }

        commentVOPage.setRecords(commentVOList);
        return commentVOPage;
    }

    @Override
    public CommentVO getCommentVO(PictureComment pictureComment) {
        CommentVO commentVO = CommentVO.objToVo(pictureComment);

        // 关联查询用户信息
        Long userId = pictureComment.getUserId();
        if (userId != null && userId > 0) {
            User user = userService.getById(userId);
            UserVO userVO = userService.getUserVO(user);
            commentVO.setUser(userVO);
        }

        // 关联查询回复对象的用户信息
        Long replyToUserId = pictureComment.getReplyToUserId();
        if (replyToUserId != null && replyToUserId > 0) {
            User replyToUser = userService.getById(replyToUserId);
            UserVO replyToUserVO = userService.getUserVO(replyToUser);
            commentVO.setReplyToUser(replyToUserVO);
        }

        return commentVO;
    }
}
