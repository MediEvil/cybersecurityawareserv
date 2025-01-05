package com.linkelee.api.request.word;

import lombok.Data;

@Data
public class WordRequest {
    private String startTime;
    private String endTime;
    private String behavior;
}
