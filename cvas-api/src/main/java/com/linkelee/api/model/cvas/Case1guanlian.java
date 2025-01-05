package com.linkelee.api.model.cvas;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("app01_case1guanlian")
public class Case1guanlian implements Serializable {
    private static final long serialVersionUID = 1L;

    private String localIp;

    private String internetIp;

    private String server;



}
