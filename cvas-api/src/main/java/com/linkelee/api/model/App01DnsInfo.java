package com.linkelee.api.model;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("app01_dnsinfo")
public class App01DnsInfo {

    @ExcelProperty("id")
    private long id;

    @ExcelProperty("抓包时间")
    private Date sniffTime;

    @ExcelProperty("源IP")
    private String srcIp;

    @ExcelProperty("源端口")
    private int srcPort;

    @ExcelProperty("目的IP")
    private String dstIp;

    @ExcelProperty("目的地区")
    private String dstCountry;

    @ExcelProperty("目的洲省")
    private String dstRegion;

    @ExcelProperty("目的城市")
    private String dstCity;

    @ExcelProperty("目的端口")
    private int dstPort;

    @ExcelProperty("dns协议")
    private String proto;

    @ExcelProperty("dns查询内容")
    private String query;

    @ExcelProperty("dns应答内容")
    private String answers;

    @ExcelProperty("源城市")
    private String srcCity;

    @ExcelProperty("源地区")
    private String srcCountry;

    @ExcelProperty("源洲省")
    private String srcRegion;

    @ExcelProperty("目的IP纬度")
    private double dstLatitude;

    @ExcelProperty("目的IP经度")
    private double dstLongitude;

    @ExcelProperty("源IP维、伟度")
    private double srcLatitude;

    @ExcelProperty("源IP经度")
    private double srcLongitude;

}
