package com.zeyu.zeyupicturebackend.model.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 图片评论
 * @TableName picture_comment
 */
@TableName(value ="picture_comment")
@Data
public class PictureComment implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 图片 id
     */
    private Long pictureId;

    /**
     * 评论用户 id
     */
    private Long userId;

    /**
     * 父评论 id（一级评论为 null）
     */
    private Long parentId;

    /**
     * 根评论 id（一级评论为 null）
     */
    private Long rootId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 回复给哪个用户（一级评论为 null）
     */
    private Long replyToUserId;

    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否删除
     */
    @TableLogic
    private Integer isDelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
