package com.zeyu.zeyupicturebackend.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeyu.zeyupicturebackend.annotation.AuthCheck;
import com.zeyu.zeyupicturebackend.common.BaseResponse;
import com.zeyu.zeyupicturebackend.common.DeleteRequest;
import com.zeyu.zeyupicturebackend.common.ResultUtils;
import com.zeyu.zeyupicturebackend.constant.UserConstant;
import com.zeyu.zeyupicturebackend.exception.BusinessException;
import com.zeyu.zeyupicturebackend.exception.ErrorCode;
import com.zeyu.zeyupicturebackend.exception.ThrowUtils;
import com.zeyu.zeyupicturebackend.manager.CosManager;
import com.zeyu.zeyupicturebackend.model.dto.user.*;
import com.zeyu.zeyupicturebackend.model.entity.User;
import com.zeyu.zeyupicturebackend.model.vo.LoginUserVO;
import com.zeyu.zeyupicturebackend.model.vo.UserVO;
import com.zeyu.zeyupicturebackend.service.EmailService;
import com.zeyu.zeyupicturebackend.service.UserService;
import com.zeyu.zeyupicturebackend.service.VerificationCodeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.nio.file.Files;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @Resource
    private EmailService emailService;

    @Resource
    private VerificationCodeService verificationCodeService;

    @Resource
    private CosManager cosManager;

    /**
     * 发送验证码
     */
    @PostMapping("/send/code")
    public BaseResponse<Boolean> sendCode(@RequestBody SendCodeRequest sendCodeRequest) {
        ThrowUtils.throwIf(sendCodeRequest == null, ErrorCode.PARAMS_ERROR);
        String email = sendCodeRequest.getEmail();
        String scene = sendCodeRequest.getScene();
        ThrowUtils.throwIf(email == null || email.isEmpty(), ErrorCode.PARAMS_ERROR, "邮箱不能为空");
        ThrowUtils.throwIf(scene == null || scene.isEmpty(), ErrorCode.PARAMS_ERROR, "场景不能为空");

        // 验证场景参数
        if (!"register".equals(scene) && !"reset".equals(scene)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "场景参数错误");
        }

        // 验证邮箱格式
        if (!email.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$")) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "邮箱格式不正确");
        }

        // 生成验证码
        String code = verificationCodeService.generateCode(email);

        // 发送邮件
        boolean result = emailService.sendVerificationCode(email, code, scene);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR, "验证码发送失败");

        return ResultUtils.success(true);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR);
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        String email = userRegisterRequest.getEmail();
        String code = userRegisterRequest.getCode();

        // 校验邮箱和验证码
        ThrowUtils.throwIf(email == null || email.isEmpty(), ErrorCode.PARAMS_ERROR, "邮箱不能为空");
        ThrowUtils.throwIf(code == null || code.isEmpty(), ErrorCode.PARAMS_ERROR, "验证码不能为空");

        // 验证验证码
        boolean isValid = verificationCodeService.verifyCode(email, code);
        ThrowUtils.throwIf(!isValid, ErrorCode.PARAMS_ERROR, "验证码错误或已过期");

        long result = userService.userRegister(userAccount, userPassword, checkPassword, email);

        // 注册成功后删除验证码
        verificationCodeService.deleteCode(email);

        return ResultUtils.success(result);
    }

    /**
     * 重置密码
     */
    @PostMapping("/reset/password")
    public BaseResponse<Boolean> resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest) {
        ThrowUtils.throwIf(resetPasswordRequest == null, ErrorCode.PARAMS_ERROR);
        String email = resetPasswordRequest.getEmail();
        String code = resetPasswordRequest.getCode();
        String newPassword = resetPasswordRequest.getNewPassword();
        String checkPassword = resetPasswordRequest.getCheckPassword();

        // 校验参数
        ThrowUtils.throwIf(email == null || email.isEmpty(), ErrorCode.PARAMS_ERROR, "邮箱不能为空");
        ThrowUtils.throwIf(code == null || code.isEmpty(), ErrorCode.PARAMS_ERROR, "验证码不能为空");

        // 验证验证码
        boolean isValid = verificationCodeService.verifyCode(email, code);
        ThrowUtils.throwIf(!isValid, ErrorCode.PARAMS_ERROR, "验证码错误或已过期");

        // 重置密码
        boolean result = userService.resetPassword(email, code, newPassword, checkPassword);

        // 重置成功后删除验证码
        verificationCodeService.deleteCode(email);

        return ResultUtils.success(result);
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(userLoginRequest == null, ErrorCode.PARAMS_ERROR);
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        LoginUserVO loginUserVO = userService.userLogin(userAccount, userPassword, request);
        return ResultUtils.success(loginUserVO);
    }

    /**
     * 获取当前登录用户
     */
    @GetMapping("/get/login")
    public BaseResponse<LoginUserVO> getLoginUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return ResultUtils.success(userService.getLoginUserVO(loginUser));
    }

    /**
     * 用户注销
     */
    @PostMapping("/logout")
    public BaseResponse<Boolean> userLogout(HttpServletRequest request) {
        ThrowUtils.throwIf(request == null, ErrorCode.PARAMS_ERROR);
        boolean result = userService.userLogout(request);
        return ResultUtils.success(result);
    }

    /**
     * 创建用户
     */
    @PostMapping("/add")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Long> addUser(@RequestBody UserAddRequest userAddRequest) {
        ThrowUtils.throwIf(userAddRequest == null, ErrorCode.PARAMS_ERROR);
        User user = new User();
        BeanUtil.copyProperties(userAddRequest, user);
        // 默认密码
        final String DEFAULT_PASSWORD = "12345678";
        String encryptPassword = userService.getEncryptPassword(DEFAULT_PASSWORD);
        user.setUserPassword(encryptPassword);
        // 插入数据库
        boolean result = userService.save(user);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(user.getId());
    }

    /**
     * 根据 id 获取用户（仅管理员）
     */
    @GetMapping("/get")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<User> getUserById(long id) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        User user = userService.getById(id);
        ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(user);
    }

    /**
     * 根据 id 获取包装类
     */
    @GetMapping("/get/vo")
    public BaseResponse<UserVO> getUserVOById(long id) {
        BaseResponse<User> response = getUserById(id);
        User user = response.getData();
        return ResultUtils.success(userService.getUserVO(user));
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean b = userService.removeById(deleteRequest.getId());
        return ResultUtils.success(b);
    }

    /**
     * 更新用户
     */
    @PostMapping("/update")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> updateUser(@RequestBody UserUpdateRequest userUpdateRequest) {
        if (userUpdateRequest == null || userUpdateRequest.getId() == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User user = new User();
        BeanUtils.copyProperties(userUpdateRequest, user);
        boolean result = userService.updateById(user);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(true);
    }

    /**
     * 分页获取用户封装列表（仅管理员）
     *
     * @param userQueryRequest 查询请求参数
     */
    @PostMapping("/list/page/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Page<UserVO>> listUserVOByPage(@RequestBody UserQueryRequest userQueryRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR);
        long current = userQueryRequest.getCurrent();
        long pageSize = userQueryRequest.getPageSize();
        Page<User> userPage = userService.page(new Page<>(current, pageSize),
                userService.getQueryWrapper(userQueryRequest));
        Page<UserVO> userVOPage = new Page<>(current, pageSize, userPage.getTotal());
        List<UserVO> userVOList = userService.getUserVOList(userPage.getRecords());
        userVOPage.setRecords(userVOList);
        return ResultUtils.success(userVOPage);
    }

    /**
     * 兑换会员
     */
    @PostMapping("/exchange/vip")
    public BaseResponse<Boolean> exchangeVip(@RequestBody VipExchangeRequest vipExchangeRequest,
                                             HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(vipExchangeRequest == null, ErrorCode.PARAMS_ERROR);
        String vipCode = vipExchangeRequest.getVipCode();
        User loginUser = userService.getLoginUser(httpServletRequest);
        // 调用 service 层的方法进行会员兑换
        boolean result = userService.exchangeVip(loginUser, vipCode);
        return ResultUtils.success(result);
    }

    /**
     * 更新当前登录用户头像（通过 URL）
     */
    @PostMapping("/update/avatar")
    public BaseResponse<Boolean> updateUserAvatar(@RequestBody UserUpdateAvatarRequest userUpdateAvatarRequest,
                                                   HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userUpdateAvatarRequest == null, ErrorCode.PARAMS_ERROR);
        String avatarUrl = userUpdateAvatarRequest.getAvatarUrl();
        User loginUser = userService.getLoginUser(httpServletRequest);
        boolean result = userService.updateUserAvatar(loginUser, avatarUrl);
        return ResultUtils.success(result);
    }

    /**
     * 更新当前登录用户个人信息
     */
    @PostMapping("/update/my")
    public BaseResponse<Boolean> updateMyInfo(@RequestBody UserUpdateMyRequest userUpdateMyRequest,
                                               HttpServletRequest httpServletRequest) {
        ThrowUtils.throwIf(userUpdateMyRequest == null, ErrorCode.PARAMS_ERROR);
        String userName = userUpdateMyRequest.getUserName();
        String userProfile = userUpdateMyRequest.getUserProfile();
        User loginUser = userService.getLoginUser(httpServletRequest);
        boolean result = userService.updateMyInfo(loginUser, userName, userProfile);
        return ResultUtils.success(result);
    }

    /**
     * 上传头像（通过文件上传）
     */
    @PostMapping("/upload/avatar")
    public BaseResponse<String> uploadAvatar(@RequestPart("file") MultipartFile multipartFile,
                                              HttpServletRequest httpServletRequest) {
        User loginUser = userService.getLoginUser(httpServletRequest);
        String filename = multipartFile.getOriginalFilename();
        String filepath = String.format("/avatar/%s/%s", loginUser.getId(), filename);
        File file = null;
        try {
            file = File.createTempFile(filepath, null);
            multipartFile.transferTo(file);
            cosManager.putObject(filepath, file);
            // 拼接可访问的完整 URL
            String avatarUrl = cosManager.getAccessUrl(filepath);
            // 更新用户头像
            userService.updateUserAvatar(loginUser, avatarUrl);
            return ResultUtils.success(avatarUrl);
        } catch (Exception e) {
            log.error("avatar upload error, filepath = " + filepath, e);
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "头像上传失败");
        } finally {
            if (file != null) {
                boolean delete = file.delete();
                if (!delete) {
                    log.error("file delete error, filepath = {}", filepath);
                }
            }
        }
    }

}
