package com.zeyu.zeyupicturebackend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeyu.zeyupicturebackend.common.BaseResponse;
import com.zeyu.zeyupicturebackend.common.ResultUtils;
import com.zeyu.zeyupicturebackend.exception.BusinessException;
import com.zeyu.zeyupicturebackend.exception.ErrorCode;
import com.zeyu.zeyupicturebackend.exception.ThrowUtils;
import com.zeyu.zeyupicturebackend.model.dto.comment.AddCommentRequest;
import com.zeyu.zeyupicturebackend.model.dto.comment.CommentQueryRequest;
import com.zeyu.zeyupicturebackend.model.dto.comment.DeleteCommentRequest;
import com.zeyu.zeyupicturebackend.model.entity.PictureComment;
import com.zeyu.zeyupicturebackend.model.entity.User;
import com.zeyu.zeyupicturebackend.model.vo.CommentVO;
import com.zeyu.zeyupicturebackend.service.PictureCommentService;
import com.zeyu.zeyupicturebackend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * 图片评论接口
 */
@Slf4j
@RestController
@RequestMapping("/comment")
public class PictureCommentController {

    @Resource
    private PictureCommentService pictureCommentService;

    @Resource
    private UserService userService;

    /**
     * 添加评论
     */
    @PostMapping("/add")
    public BaseResponse<Long> addComment(@RequestBody AddCommentRequest addCommentRequest,
                                          HttpServletRequest request) {
        ThrowUtils.throwIf(addCommentRequest == null, ErrorCode.PARAMS_ERROR);

        // 获取登录用户
        User loginUser = userService.getLoginUser(request);

        // 构建评论对象
        PictureComment pictureComment = new PictureComment();
        BeanUtils.copyProperties(addCommentRequest, pictureComment);

        // 添加评论
        Long commentId = pictureCommentService.addComment(pictureComment, loginUser);
        return ResultUtils.success(commentId);
    }

    /**
     * 删除评论
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> deleteComment(@RequestBody DeleteCommentRequest deleteCommentRequest,
                                                HttpServletRequest request) {
        ThrowUtils.throwIf(deleteCommentRequest == null || deleteCommentRequest.getId() == null,
                ErrorCode.PARAMS_ERROR);

        // 获取登录用户
        User loginUser = userService.getLoginUser(request);

        // 删除评论
        boolean result = pictureCommentService.deleteComment(deleteCommentRequest.getId(), loginUser);
        return ResultUtils.success(result);
    }

    /**
     * 分页获取评论列表
     */
    @PostMapping("/list/page/vo")
    public BaseResponse<Page<CommentVO>> listCommentVOByPage(@RequestBody CommentQueryRequest commentQueryRequest) {
        ThrowUtils.throwIf(commentQueryRequest == null, ErrorCode.PARAMS_ERROR);

        long current = commentQueryRequest.getCurrent();
        long size = commentQueryRequest.getPageSize();

        // 限制爬虫
        ThrowUtils.throwIf(size > 20, ErrorCode.PARAMS_ERROR);

        Page<CommentVO> commentVOPage = pictureCommentService.listCommentVOByPage(commentQueryRequest);
        return ResultUtils.success(commentVOPage);
    }
}
