package com.linkelee.api.response.cvas;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class LtResponse {
    private String sniffTime;
    //源IP
    private String localIp;
    private String srcCountry;
    private String srcRegion;
    private String srcCity;

    private String internetIp;
    private String dstCountry;
    private String dstRegion;
    private String dstCity;

    private String Server;
    private String srcPosition;
    private String dstPosition;


//    private String dns;
//    private String dnsTime;
//
//    private String icmp;
//    private String icmpTime;
//
//    private String ftp;
//    private String ftpTime;
//
//    private List<lsListResponse> dnsList;
//
//    private List<lsListResponse> icmpList;
//
//    private List<lsListResponse> ftpList;

    private   Map<String, List<LtResponse>> mapList;
    private   List<LtResponse> ipList;
}
