package com.linkelee.api.model.cvas;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("app01_icmppinfokuajing")
public class Icmppinfokuajing implements Serializable {

    private static final long serialVersionUID = 1L;
    //名字
    private String name;

    //数量
    private Integer value;
}
