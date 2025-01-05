package com.linkelee.api.response.cvas;

import lombok.Data;

import java.util.Date;

/**
 * @ClassName: GetXtglResponse
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 10:24
 * @Version: v1.0
 */
@Data
public class GetXtglResponse {
    /**
     * 系统状态
     */
    private String xtzt;
    /**
     * 账号
     */
    private String userName;
    /**
     * 登陆类型
     */
    private String operation;
    /**
     *登陆时间
     */
    private Date createDate;
    /**
     * 登录IP
     */
    private String Ip;
}
