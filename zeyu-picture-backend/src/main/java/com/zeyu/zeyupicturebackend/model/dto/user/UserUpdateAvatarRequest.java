package com.zeyu.zeyupicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户更新头像请求
 */
@Data
public class UserUpdateAvatarRequest implements Serializable {

    /**
     * 新头像地址
     */
    private String avatarUrl;

    private static final long serialVersionUID = 1L;
}
