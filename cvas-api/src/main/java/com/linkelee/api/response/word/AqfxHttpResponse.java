package com.linkelee.api.response.word;

import lombok.Data;

@Data
public class AqfxHttpResponse {
    private Integer id;
    //推送时间
    private String dataTime;
    //抓包时间
    private String sniffTime;
    //源ip
    private String srcIp;
    //目标ip
    private String dstIp;
    //威胁内容
    private String threat;
    //威胁类型
    private String threatType;
    //攻击次数
    private String count;

}
