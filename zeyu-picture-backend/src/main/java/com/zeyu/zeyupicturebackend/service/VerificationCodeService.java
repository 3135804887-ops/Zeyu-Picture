package com.zeyu.zeyupicturebackend.service;

/**
 * 验证码服务
 */
public interface VerificationCodeService {

    /**
     * 生成并存储验证码
     *
     * @param email 邮箱
     * @return 验证码
     */
    String generateCode(String email);

    /**
     * 验证验证码
     *
     * @param email 邮箱
     * @param code  验证码
     * @return 是否验证通过
     */
    boolean verifyCode(String email, String code);

    /**
     * 删除验证码
     *
     * @param email 邮箱
     */
    void deleteCode(String email);
}
