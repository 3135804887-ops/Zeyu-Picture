package com.zeyu.zeyupicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * 发送验证码请求
 */
@Data
public class SendCodeRequest implements Serializable {

    /**
     * 邮箱
     */
    private String email;

    /**
     * 场景：register-注册，reset-找回密码
     */
    private String scene;

    private static final long serialVersionUID = 1L;
}
