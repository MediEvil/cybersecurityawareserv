package com.linkelee.api.response.ztts;

import lombok.Data;



@Data
public class GetBarChartDataResponse {
    //目的地区
    private String dstCountry;
    //攻击数量
    private Integer qty;

    public GetBarChartDataResponse(String dstCountry, Integer qty) {
        this.dstCountry = dstCountry;
        this.qty = qty;
    }
}
