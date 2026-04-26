package com.zeyu.zeyupicturebackend.service.impl;

import com.zeyu.zeyupicturebackend.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.mail.internet.MimeMessage;

/**
 * 邮件服务实现
 */
@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

    @Resource
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    public boolean sendVerificationCode(String toEmail, String code, String scene) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(toEmail);

            // 根据场景设置不同的邮件主题
            String subject = "register".equals(scene) ? "Rain图库 - 注册验证码" : "Rain图库 - 重置密码验证码";
            helper.setSubject(subject);

            String htmlContent = buildVerificationEmailHtml(code, scene);
            helper.setText(htmlContent, true);

            mailSender.send(mimeMessage);
            log.info("验证码邮件发送成功，收件人：{}，场景：{}", toEmail, scene);
            return true;
        } catch (Exception e) {
            log.error("验证码邮件发送失败，收件人：{}，错误：{}", toEmail, e.getMessage());
            return false;
        }
    }

    private String buildVerificationEmailHtml(String code, String scene) {
        boolean isRegister = "register".equals(scene);
        String title = isRegister ? "注册验证码" : "重置密码验证码";
        String description = isRegister ?
                "感谢您注册Rain图库账号，请使用以下验证码完成注册：" :
                "您正在重置Rain图库账号密码，请使用以下验证码完成操作：";

        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<meta charset='UTF-8'>" +
                "<meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
                "<style>" +
                "body { font-family: 'Microsoft YaHei', Arial, sans-serif; background-color: #f5f5f5; margin: 0; padding: 20px; }" +
                ".container { max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }" +
                ".header { background-color: #1890ff; padding: 30px 20px; text-align: center; }" +
                ".header h1 { color: #ffffff; margin: 0; font-size: 28px; font-weight: 600; }" +
                ".content { padding: 40px 30px; }" +
                ".greeting { font-size: 16px; color: #333333; margin-bottom: 20px; }" +
                ".code-box { background-color: #f8f9fa; border-left: 4px solid #1890ff; padding: 20px; margin: 30px 0; text-align: center; }" +
                ".code-label { font-size: 14px; color: #666666; margin-bottom: 10px; }" +
                ".code { font-size: 32px; font-weight: bold; color: #1890ff; letter-spacing: 5px; font-family: 'Courier New', monospace; }" +
                ".tips { background-color: #fff7e6; border-left: 4px solid #faad14; padding: 15px; margin: 20px 0; font-size: 14px; color: #ad6800; line-height: 1.8; }" +
                ".footer { padding: 20px 30px; background-color: #f8f9fa; text-align: center; font-size: 12px; color: #999999; }" +
                ".footer a { color: #1890ff; text-decoration: none; }" +
                "</style>" +
                "</head>" +
                "<body>" +
                "<div class='container'>" +
                "<div class='header'>" +
                "<h1>🌧️ Rain图库</h1>" +
                "</div>" +
                "<div class='content'>" +
                "<div class='greeting'>您好！</div>" +
                "<p style='color: #666; line-height: 1.6;'>" + description + "</p>" +
                "<div class='code-box'>" +
                "<div class='code-label'>您的验证码</div>" +
                "<div class='code'>" + code + "</div>" +
                "</div>" +
                "<div class='tips'>" +
                "⚠️ 温馨提示：<br>" +
                "• 验证码5分钟内有效，请尽快使用<br>" +
                "• 请勿将验证码泄露给他人<br>" +
                "• 如非本人操作，请忽略此邮件" +
                "</div>" +
                "</div>" +
                "<div class='footer'>" +
                "<p>此邮件由系统自动发送，请勿直接回复</p>" +
                "<p>© 2026 Rain图库 | <a href='#'>访问官网</a></p>" +
                "</div>" +
                "</div>" +
                "</body>" +
                "</html>";
    }
}
