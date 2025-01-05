package com.linkelee.api.response.cvas;

import lombok.Data;

@Data
public class GetMapAllResponse {
    private String name;
    private Integer ftp;
    private Integer icmp;
    private Integer smtp;
    private Integer http;
    private Integer dns;
    private Integer wxsj;
}
