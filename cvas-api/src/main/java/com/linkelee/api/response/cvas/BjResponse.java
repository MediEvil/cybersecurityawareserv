package com.linkelee.api.response.cvas;

import lombok.Data;
import org.joda.time.DateTime;

@Data
public class BjResponse {

    private Integer id ;
    private DateTime sniffTime ;
    private String protocol ;
    private String srcIp ;
    private String srcCountry ;
    private String srcRegion ;
    private String srcCity ;
    private String srclatitude ;
    private String srclongitude ;
    private Integer srcPort ;
    private String dstIp ;
    private String dstCountry ;
    private String dstRegion ;
    private String dstCity ;
    private String dstLatitude ;
    private String dstLongitude ;
    private Integer dstPort ;
    private String threat ;
    private String threatType ;
    private String threatLevel ;
    private String isChecked ;
    private String hostName ;
    private String alarmThreshold ;
    private String operatingSystem ;
    private String intranetIp ;
    private String networkIp ;
    private String purpose ;
}
