package com.zeyu.zeyupicturebackend.service;

/**
 * 邮件服务
 */
public interface EmailService {

    /**
     * 发送验证码邮件
     *
     * @param toEmail 收件人邮箱
     * @param code    验证码
     * @param scene   场景：register-注册，reset-找回密码
     * @return 是否发送成功
     */
    boolean sendVerificationCode(String toEmail, String code, String scene);
}
