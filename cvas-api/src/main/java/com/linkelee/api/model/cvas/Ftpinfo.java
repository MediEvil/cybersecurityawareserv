package com.linkelee.api.model.cvas;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("app01_ftpinfo")
public class Ftpinfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private Integer Id;

    //抓包时间
    private Date sniffTime;

    //源IP
    private String srcIp;

    //源端口
    private Integer srcPort;

    //目的IP
    private String dstIp;

    //目的地区
    private String dstCountry;

    //目的州省
    private String dstRegion;

    //目的城市
    private String dstCity;

    //目的端口
    private Integer dstProt;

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

    //ftp用户名
    private String ftpUser;

    //FTP密码
    private String ftpPassword;

    //FTP动作
    private String ftpAction;

    //FTP具体内容
    private String ftpContent;

    //攻击数量
    private Integer value;

    //占比
    private BigDecimal accounted;


}
