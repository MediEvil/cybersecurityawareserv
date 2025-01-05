package com.linkelee.api.model.cvas;

import lombok.Data;

@Data
public class ServerType {
    //协议id
    private String  id;
    //协议名称
    private String  name;
    //线颜色
    private String  lineColor;
    //按钮颜色
    private String  buttonColor;
}
