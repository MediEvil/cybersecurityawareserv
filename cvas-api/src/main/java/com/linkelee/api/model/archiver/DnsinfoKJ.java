package com.linkelee.api.model.archiver;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.linkelee.api.model.cvas.MaxId;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@TableName("app01_dnsinfokuajing")
public class DnsinfoKJ implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId
    private Integer Id;
    //抓包时间
    private Date sniffTime;
    //源IP
    private String srcIp;
    //源地区，例：美国
    private String srcCountry;
    //源洲省，例：德克萨斯
    private String srcRegion;
    //源城市，例：北京
    private String srcCity;
    //源端口
    private Integer srcPort;
    //目的IP
    private String dstIp;
    //目的地区
    private String dstCountry;
    //目的洲省
    private String dstRegion;
    //目的城市
    private String dstCity;
    //目的端口
    private Integer dstProt;
    //dns使用的协议
    private String proto;
    //dns查询内容
    private String query;
    //dns应答内容
    private String answers;
    //目的IP维度
    private float dstLatitude;
    //目的IP经度
    private float dstLongitude;
    //目的IP经度
    private float srcLatitude;
    //源IP经度
    private float srcLongitude;
    //威胁内容
    private String threat;
    //威胁类型
    private String threatType;
    //威胁等级
    private String threatLevel;
    //设备ID
    private float deviceId;


}
