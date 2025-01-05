package com.linkelee.api.request.word;

import lombok.Data;

import java.util.Date;
@Data
public class WordTimeRequset {
    private Date startTime;

    private Date endTime;

    private String threatType;
}
