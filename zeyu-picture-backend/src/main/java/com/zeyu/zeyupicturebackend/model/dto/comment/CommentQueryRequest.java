package com.zeyu.zeyupicturebackend.model.dto.comment;

import com.zeyu.zeyupicturebackend.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 查询评论请求
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CommentQueryRequest extends PageRequest implements Serializable {

    /**
     * 图片ID
     */
    private Long pictureId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 根评论ID（查询某个评论的所有回复）
     */
    private Long rootId;

    private static final long serialVersionUID = 1L;
}
