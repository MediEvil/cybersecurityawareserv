package com.linkelee.api.request.sys;

import lombok.Data;

/**
 * 密码表单
 *
 * @author rjt
 */
@Data
public class PasswordResult {
    /**
     * 原密码
     */
    private String password;
    /**
     * 新密码
     */
    private String newPassword;

}
