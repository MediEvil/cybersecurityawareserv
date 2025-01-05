package com.linkelee.api.model.dns;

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
@TableName("app01_dnsinfonot")
public class App01Dnsinfonot extends Model {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 抓包时间
     */
    private Date sniffTime;

    /**
     * 告警类型
     */
    private String warningType;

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
目的端口，例：80

     */
    private Integer dstPort;

    /**
     * dns使用的协议，例：tcp
     */
    private String proto;

    /**
     * 持续时间
     */
    private Double duration;

    /**
     * 源IP发送数据包数量
     */
    private Integer srcPkts;

    /**
     * 源IP发送数据包字节大小
     */
    private Integer srcBytes;

    /**
     * 目的IP发送数据数量
     */
    private Integer dstPkts;

    /**
     * 目的IP发送数据包字节大小
     */
    private Integer dstBytes;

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
