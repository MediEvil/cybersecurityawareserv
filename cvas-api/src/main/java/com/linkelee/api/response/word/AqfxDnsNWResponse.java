package com.linkelee.api.response.word;

import lombok.Data;

@Data
public class AqfxDnsNWResponse {
    private Integer id;
    private String dataTime;
    private String srcIp;
    private String qty;
    private String srcBytes;
    private String dstBytes;
}
