package com.linkelee.api.response.cvas;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ZttsCommResponse {
    //目的地区
    private String dstCountry;
    //攻击数量
    private Integer qty;

    /**
     * 默认构造方法,添加此默认构造方法即可解决问题
     * 创建一个新的实例 MyEntity.
     *
     */
    public ZttsCommResponse(){
    }

    // 构造方法
    public ZttsCommResponse(String dstCountry, int qty) {
        this.dstCountry = dstCountry;
        this.qty = qty;
    }

}
