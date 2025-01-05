package com.linkelee.api.response.word;

import lombok.Data;

@Data
public class TsbgResponse {
    private Integer id;
    //推送时间
    private String dataTime;
    //地区
    private String country;
    //地区ip总数
    private String countryIp;
    //类型（1 http  2 dns 3 ftp 4 icmp 5smtp）
    private String type;

}
