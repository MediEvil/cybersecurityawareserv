package com.linkelee.api.request.sys;

import lombok.Data;

/**
 * 登录表单
 *
 * @author rjt
 */
@Data
public class SysLoginRequest {
    private String username;
    private String password;
    private String captcha;
    private String uuid;


}
