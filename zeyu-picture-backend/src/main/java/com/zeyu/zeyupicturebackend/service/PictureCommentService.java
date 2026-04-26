package com.zeyu.zeyupicturebackend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeyu.zeyupicturebackend.model.dto.comment.CommentQueryRequest;
import com.zeyu.zeyupicturebackend.model.entity.PictureComment;
import com.zeyu.zeyupicturebackend.model.entity.User;
import com.zeyu.zeyupicturebackend.model.vo.CommentVO;

/**
 * 图片评论服务
 */
public interface PictureCommentService extends IService<PictureComment> {

    /**
     * 添加评论
     *
     * @param pictureComment 评论对象
     * @param loginUser      当前登录用户
     * @return 评论ID
     */
    Long addComment(PictureComment pictureComment, User loginUser);

    /**
     * 删除评论
     *
     * @param commentId 评论ID
     * @param loginUser 当前登录用户
     * @return 是否删除成功
     */
    boolean deleteComment(Long commentId, User loginUser);

    /**
     * 分页获取评论列表（VO）
     *
     * @param commentQueryRequest 查询请求
     * @return 评论VO分页
     */
    Page<CommentVO> listCommentVOByPage(CommentQueryRequest commentQueryRequest);

    /**
     * 获取评论VO
     *
     * @param pictureComment 评论实体
     * @return 评论VO
     */
    CommentVO getCommentVO(PictureComment pictureComment);
}
