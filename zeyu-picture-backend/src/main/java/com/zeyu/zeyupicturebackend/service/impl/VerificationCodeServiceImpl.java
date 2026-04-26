package com.zeyu.zeyupicturebackend.service.impl;

import com.zeyu.zeyupicturebackend.service.VerificationCodeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * 验证码服务实现
 */
@Service
@Slf4j
public class VerificationCodeServiceImpl implements VerificationCodeService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private static final String CODE_PREFIX = "verification:code:";
    private static final int CODE_LENGTH = 6;
    private static final long CODE_EXPIRE_TIME = 5; // 5分钟

    @Override
    public String generateCode(String email) {
        // 生成6位随机数字验证码
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(random.nextInt(10));
        }

        String codeStr = code.toString();
        String key = CODE_PREFIX + email;

        // 存储到Redis，5分钟过期
        stringRedisTemplate.opsForValue().set(key, codeStr, CODE_EXPIRE_TIME, TimeUnit.MINUTES);
        log.info("生成验证码成功，邮箱：{}，验证码：{}", email, codeStr);

        return codeStr;
    }

    @Override
    public boolean verifyCode(String email, String code) {
        String key = CODE_PREFIX + email;
        String storedCode = stringRedisTemplate.opsForValue().get(key);

        if (storedCode == null) {
            log.warn("验证码不存在或已过期，邮箱：{}", email);
            return false;
        }

        boolean isValid = storedCode.equals(code);
        log.info("验证码校验结果：{}，邮箱：{}", isValid ? "通过" : "失败", email);

        return isValid;
    }

    @Override
    public void deleteCode(String email) {
        String key = CODE_PREFIX + email;
        stringRedisTemplate.delete(key);
        log.info("删除验证码，邮箱：{}", email);
    }
}
