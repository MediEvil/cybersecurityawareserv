package com.linkelee.api.response.cvas;

import lombok.Data;

@Data
public class ZcResponse {
    private Integer id ;
    private String hostName ;
    private String cpuused ;
    private String memory ;
    private String storage ;
    private String operatingSystem ;
    private String hostType ;
    private String alarmThreshold ;
    private String intranetIp ;
    private String networkIp ;
    private String purpose ;
    private String isDel ;
}
