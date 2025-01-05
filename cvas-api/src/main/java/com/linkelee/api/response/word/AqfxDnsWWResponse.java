package com.linkelee.api.response.word;

import lombok.Data;

@Data
public class AqfxDnsWWResponse {
    private Integer id;
    private String dataTime;
    private String dstIp;
    private String qty;
    private String srcBytes;
    private String dstBytes;
    private String bytes;
}
