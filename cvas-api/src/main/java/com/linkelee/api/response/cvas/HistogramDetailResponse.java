package com.linkelee.api.response.cvas;

import lombok.Data;
import org.joda.time.DateTime;

import java.util.Date;

@Data
public class HistogramDetailResponse {
    private String serverType;
    private String srcIp;
    private String dstIp;
    private String dstCountry;
    private String srcCountry;
    private String sniffTime;
}
