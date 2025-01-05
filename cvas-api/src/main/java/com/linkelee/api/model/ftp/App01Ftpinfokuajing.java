package com.linkelee.api.model.ftp;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 *
 * </p>
 *
 * @author rjt
 * @since 2023-07-24
 */
@Data
@TableName("app01_ftpinfokuajing")
public class App01Ftpinfokuajing extends Model {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 抓包时间
     */
    private Date sniffTime;

    /**
     * 源IP
     */
    private String srcIp;

    /**
     * 源地区，例：美国
     */
    private String srcCountry;

    /**
     * 源洲省，例：德克萨斯
     */
    private String srcRegion;

    /**
     * 源城市，例：北京
     */
    private String srcCity;

    /**
     * 源端口，例：80
     */
    private Integer srcPort;

    /**
     * 目的IP
     */
    private String dstIp;

    /**
     * 目的地区，例：美国
     */
    private String dstCountry;

    /**
     * 目的洲省，例：德克萨斯
     */
    private String dstRegion;

    /**
     * 目的城市，例：北京
     */
    private String dstCity;

    /**
     * 目的端口，例：80
     */
    private Integer dstPort;

    /**
     * ftp用户名，例：user
     */
    private String ftpUser;

    /**
     * FTP密码，例：123456
     */
    private String ftpPassword;

    /**
     * FTP动作，例：STOR
     */
    private String ftpAction;

    /**
     * FTP具体内容，例：172.16.101.2/test/1.cvs
     */
    private String ftpContent;

    /**
     * 目的IP维度
     */
    private Double dstLatitude;

    /**
     * 目的IP经度
     */
    private Double dstLongitude;

    /**
     * 源IP维度
     */
    private Double srcLatitude;

    /**
     * 源IP经度
     */
    private Double srcLongitude;

    /**
     * 威胁内容
     */
    private String threat;

    /**
     * 威胁等级
     */
    private Integer threatLevel;

    /**
     * 威胁类型
     */
    private String threatType;

    /**
     * 设备ID
     */
    private Integer deviceId;


}
