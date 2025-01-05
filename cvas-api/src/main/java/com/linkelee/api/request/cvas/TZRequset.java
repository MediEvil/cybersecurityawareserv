package com.linkelee.api.request.cvas;

import lombok.Data;

@Data
public class TZRequset {

    private String id;
    private String probeNum;
    private String probeName;
    private String intranetIp;
    private String networkIp;
    private String position;
    private String remark;
    private Integer page;
    private Integer limit;
}
