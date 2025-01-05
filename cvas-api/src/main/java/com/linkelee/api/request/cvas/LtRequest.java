package com.linkelee.api.request.cvas;

import com.linkelee.api.annotation.DataSource;
import lombok.Data;

@Data
public class LtRequest {
    private String localIp;
    private String internetIp;
    private String server;
    private Integer page;
    private Integer limit;
}
