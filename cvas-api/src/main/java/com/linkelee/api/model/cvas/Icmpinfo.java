package com.linkelee.api.model.cvas;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("app01_icmpinfo")
public class Icmpinfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId
    private Integer Id;

    //抓包时间
    private Date sniffTime;

    //源IP
    private String srcIp;

    //目的IP
    private String dstIp;

    //目的地区
    private String dstCountry;

    //目的州省
    private String dstRegion;

    //目的城市
    private String dstCity;

    //源城市
    private String srcCity;

    //源地区
    private String srcCountry;

    //源州省
    private String srcRegion;

    //目的Ip维度
    private float dstLatitude;

    //目的Ip精度
    private float dstLongitude;

    //源IP维度
    private float srcLatitude;

    //源IP精度
    private float srcLongitude;

    //持续时间
    private float duration;

    //源IP发送数据包数量
    private Integer srcPkts;

    //源IP发送数据包字节大小
    private Integer srcBytes;

    //目的IP发送数据数量
    private Integer dstPkts;

    //目的IP发送数据包字节大小
    private Integer dstBytes;

    //攻击数量
    private Integer value;

    //占比
    private BigDecimal accounted;

}
