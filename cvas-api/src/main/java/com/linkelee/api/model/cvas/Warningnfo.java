package com.linkelee.api.model.cvas;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName: Warningnfo
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/16 11:01
 * @Version: v1.0
 */
@Data
@TableName("app01_warninginfo")
public class Warningnfo {

    private Integer id;
    /**
     * 抓包时间
     */
    @ExcelProperty("抓包时间")
    private Date sniff_time;

    /**
     * 协议，如http
     */
    @ExcelProperty("协议")
    private String protocol;

    /**
     * 源IP
     */
    @ExcelProperty("源IP")
    private String src_ip;

    /**
     * 源地区，例：美国
     */
    @ExcelProperty("源地区")
    private String src_country;

    /**
     * 源洲省，例：德克萨斯
     */
    @ExcelProperty("源洲省")
    private String src_region;

    /**
     * 源城市，例：北京
     */
    @ExcelProperty("源城市")
    private String src_city;

    /**
     * 源IP维度
     */
    @ExcelProperty("源IP伟度")
    private Double src_latitude;

    /**
     * 源IP经度
     */
    @ExcelProperty("源IP经度")
    private Double src_longitude;

    /**
     * 源端口，例：80
     */
    @ExcelProperty("源端口")
    private Integer src_port;
    /**
     * 目的IP
     */
    @ExcelProperty("目的IP")
    private String dst_ip;
    /**
     * 目的地区，例：美国
     */
    @ExcelProperty("目的地区")
    private String dst_country;
    /**
     * 目的洲省，例：德克萨斯
     */
    @ExcelProperty("目的洲省")
    private String dst_region;
    /**
     * 目的城市，例：北京
     */
    @ExcelProperty("目的城市")
    private String dst_city;
    /**
     * 目的IP维度
     */
    @ExcelProperty("目的IP伟度")
    private Double dst_latitude;
    /**
     * 目的IP经度
     */
    @ExcelProperty("目的IP经度")
    private Double dst_longitude;
    /**
     * 目的端口，例：80
     */
    @ExcelProperty("目的端口")
    private Integer dst_port;
    /**
     * 威胁内容
     */
    @ExcelProperty("威胁内容")
    private String threat;
    /**
     * 威胁类型
     */
    @ExcelProperty("威胁类型")
    private String threat_type;
    /**
     * 威胁等级 1：高  2：中 3：低
     */
    @ExcelProperty("威胁等级")
    private Integer threat_level;
    /**
     * 是否确认，0为未确认，1为已确认
     */
    @ExcelProperty("是否确认")
    private Integer is_checked;


}
