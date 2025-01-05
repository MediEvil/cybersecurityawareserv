package com.linkelee.api.response.cvas;

import lombok.Data;

import java.util.Date;

/**
 * @ClassName: GetBjbgResponse
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:06
 * @Version: v1.0
 */
@Data
public class GetBjbgResponse {



    /**
     *抓包时间
     */
    private Date sniffTime;
    /**
     *源IP
     */
    private String srcIp;
    /**
     *源地区
     */
    private String srcCountry;
    /**
     *目的IP
     */
    private String dstIp;
    /**
     * 目的地区
     */
    private String dstCountry;
    /**
     *威胁类型
     */
    private String threatType;
    /**
     *威胁等级 1：高  2：中 3：低
     */
    private String threatLevel;
    /**
     *使用的协议
     */
    private String protocol;
    /**
     *威胁内容
     */
    private String threat;

}
