package com.zeyu.zeyupicturebackend.model.vo;

import com.zeyu.zeyupicturebackend.model.entity.PictureComment;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 评论视图
 */
@Data
public class CommentVO implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 图片ID
     */
    private Long pictureId;

    /**
     * 评论用户ID
     */
    private Long userId;

    /**
     * 评论用户信息
     */
    private UserVO user;

    /**
     * 父评论ID
     */
    private Long parentId;

    /**
     * 根评论ID
     */
    private Long rootId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 回复给谁
     */
    private Long replyToUserId;

    /**
     * 回复给谁的用户信息
     */
    private UserVO replyToUser;

    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 子评论列表（回复列表）
     */
    private List<CommentVO> replyList;

    /**
     * 对象转包装类
     *
     * @param pictureComment
     * @return
     */
    public static CommentVO objToVo(PictureComment pictureComment) {
        if (pictureComment == null) {
            return null;
        }
        CommentVO commentVO = new CommentVO();
        BeanUtils.copyProperties(pictureComment, commentVO);
        return commentVO;
    }

    private static final long serialVersionUID = 1L;
}
