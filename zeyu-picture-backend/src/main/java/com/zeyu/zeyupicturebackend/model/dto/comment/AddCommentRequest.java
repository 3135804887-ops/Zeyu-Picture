package com.zeyu.zeyupicturebackend.model.dto.comment;

import lombok.Data;

import java.io.Serializable;

/**
 * 添加评论请求
 */
@Data
public class AddCommentRequest implements Serializable {

    /**
     * 图片ID
     */
    private Long pictureId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 父评论ID（一级评论为null）
     */
    private Long parentId;

    /**
     * 根评论ID（一级评论为null）
     */
    private Long rootId;

    /**
     * 回复给谁（用户ID）
     */
    private Long replyToUserId;

    private static final long serialVersionUID = 1L;
}
