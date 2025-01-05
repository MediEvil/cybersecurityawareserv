package com.linkelee.api.model.cvas;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@TableName("app01_dnsinfo")
public class Dnsinfo implements Serializable {
    private static final long serialVersionUID = 1L;

   @TableId
    @ExcelProperty("id")
    private Integer Id;

    @ExcelProperty("抓包时间")
    private Date sniffTime;

    @ExcelProperty("源IP")
    private String srcIp;

    @ExcelProperty("源端口")
    private Integer srcPort;

    @ExcelProperty("目的IP")
    private String dstIp;

    @ExcelProperty("目的地区")
    private String dstCountry;

    @ExcelProperty("目的洲省")
    private String dstRegion;

    @ExcelProperty("目的城市")
    private String dstCity;

    @ExcelProperty("目的端口")
    private Integer dstProt;

    @ExcelProperty("dns协议")
    private String protocol;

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
    private float dstLatitude;

    @ExcelProperty("目的IP经度")
    private float dstLongitude;

    @ExcelProperty("源IP维、伟度")
    private float srcLatitude;

    @ExcelProperty("源IP经度")
    private float srcLongitude;

    //攻击数量
    private Integer value;

    //占比
    private double accounted;


    private List<MaxId> getId;





}
