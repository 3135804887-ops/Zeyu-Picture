package com.zeyu.zeyupicturebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeyu.zeyupicturebackend.model.dto.user.UserQueryRequest;
import com.zeyu.zeyupicturebackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zeyu.zeyupicturebackend.model.vo.LoginUserVO;
import com.zeyu.zeyupicturebackend.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author 李鱼皮
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2024-12-09 20:03:03
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @param email         邮箱
     * @return 新用户 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword, String email);

    /**
     * 重置密码
     *
     * @param email         邮箱
     * @param code          验证码
     * @param newPassword   新密码
     * @param checkPassword 确认密码
     * @return 是否成功
     */
    boolean resetPassword(String email, String code, String newPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param userAccount  用户账户
     * @param userPassword 用户密码
     * @param request
     * @return 脱敏后的用户信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取加密后的密码
     *
     * @param userPassword
     * @return
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取当前登录用户
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 获得脱敏后的登录用户信息
     *
     * @param user
     * @return
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 获得脱敏后的用户信息
     *
     * @param user
     * @return
     */
    UserVO getUserVO(User user);

    /**
     * 获得脱敏后的用户信息列表
     *
     * @param userList
     * @return 脱敏后的用户列表
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 用户注销
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 获取查询条件
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * 是否为管理员
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);

    /**
     * 用户兑换会员（会员码兑换）
     */
    boolean exchangeVip(User user, String vipCode);

    /**
     * 更新当前登录用户头像
     *
     * @param user      当前登录用户
     * @param avatarUrl 新头像地址
     * @return 是否更新成功
     */
    boolean updateUserAvatar(User user, String avatarUrl);

    /**
     * 更新当前登录用户个人信息
     *
     * @param user        当前登录用户
     * @param userName    用户名
     * @param userProfile 用户简介
     * @return 是否更新成功
     */
    boolean updateMyInfo(User user, String userName, String userProfile);
}
