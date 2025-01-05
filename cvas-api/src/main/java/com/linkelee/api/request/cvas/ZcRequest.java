package com.linkelee.api.request.cvas;

import lombok.Data;

@Data
public class ZcRequest {
    private Integer id;
    private String hostName ;
    private String cpuused ;
    private String memory ;
    private String storage ;
    private String operatingSystem ;
    private String alarmThreshold ;
    private String hostType ;
    private String intranetIp ;
    private String networkIp ;
    private String purpose ;
    private String createUser ;
    private Integer page;
    private Integer limit;
}
