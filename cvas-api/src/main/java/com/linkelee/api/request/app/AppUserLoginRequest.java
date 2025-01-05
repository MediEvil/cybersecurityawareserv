package com.linkelee.api.request.app;

import io.swagger.annotations.ApiModel;
import lombok.Data;


@Data
@ApiModel(value = "APP登录")
public class AppUserLoginRequest {
    /**
     * 电话
     */
    private String tel;
    /**
     * 验证码
     */
    private String telNum;
    /**
     * uuid
     */
    private String uuid;
    /**
     * 姓名
     */
    private String name;
    /**
     * 地址
     */
    private String address;

    /**
     * 状态
     */
    private String state;

    /**
     * 取货地址
     */
    private String pickAddress;
}
