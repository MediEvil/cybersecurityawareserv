package com.linkelee.api.request.cvas;

import lombok.Data;

@Data
public class BjRequset {

    private String hostName;
    private String intranetIp ;
    private String networkIp ;
    private Integer page;
    private Integer limit;
}
