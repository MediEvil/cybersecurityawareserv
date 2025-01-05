package com.linkelee.api.response.word;

import lombok.Data;

@Data
public class JcfwResponse {

    private  Integer id;
    //内容
    private String projectName;
    //协议内容
    private String content;
    //项目名称
    private String agreeContent;
    private String summary;

}
