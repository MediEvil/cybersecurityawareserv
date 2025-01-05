package com.linkelee.api.response.cvas;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class WxsjResponse {
    //目的地区
    private String dstCountry;
    //攻击数量
    private BigDecimal qty;
}
