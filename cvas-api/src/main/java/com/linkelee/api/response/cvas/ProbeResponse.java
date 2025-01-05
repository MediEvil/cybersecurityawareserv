package com.linkelee.api.response.cvas;

import lombok.Data;

@Data
public class ProbeResponse {
    private String id;
    private String probeNum;
    private String probeName;
    private String intranetIp;
    private String networkIp;
    private String position;
    private String remark;
}
