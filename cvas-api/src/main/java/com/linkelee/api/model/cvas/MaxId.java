package com.linkelee.api.model.cvas;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("max_id")
public class MaxId {
    private static final long serialVersionUID = 1L;

    private Integer case1guanlianMaxId;
    private Integer dnsinfoMaxId;
    private Integer dnsinfokuajingMaxId;
    private Integer dnsinfonotMaxId;
    private Integer ftpinfoMaxId;
    private Integer ftpinfokuajingMaxId;
    private Integer httpinfoMaxId;
    private Integer httpinfokuajingMaxId;
    private Integer icmpinfoMaxId;
    private Integer icmpinfokuajingMaxId;
    private Integer smtpinfoMaxId;
    private Integer smtpinfokuajingMaxId;
    private Integer warninginfoMaxId;
}
