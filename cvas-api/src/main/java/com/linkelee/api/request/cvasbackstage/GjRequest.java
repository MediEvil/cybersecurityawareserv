package com.linkelee.api.request.cvasbackstage;

import lombok.Data;



@Data
public class GjRequest {

    private String startTime;
    private String endTime;
    private String[] probe;
    private Integer page;
    private Integer limit;


}
