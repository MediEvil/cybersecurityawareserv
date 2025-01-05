package com.linkelee.api.response.cvas;

import lombok.Data;

import java.util.Date;

@Data
public class GetServerMapAllResponse {
    private String dstPosition;
    private String srcPosition;
    private String dstCountry;
    private String dstRegion;
    private String dstCity;
    private String dstLatitude;
    private String dstLongitude;
    private String srcCountry;
    private String srcRegion;
    private String srcCity;
    private String srcLatitude;
    private String srcLongitude;
    private Integer deviceId;
    private String type;
    //抓包时间
    private String sniffTime;
    //相差秒
    private long  millisecond;
    //协议id
    private String  serverId;
    //协议名称
    private String  serverName;
    //线颜色
    private String  lineColor;
    //按钮颜色
    private String  buttonColor;



}
