package com.linkelee.api.response.cvas;

import lombok.Data;

@Data
public class GetMapLaLoResponse {
    private String Name;
    private Integer dstLatitude;
    private Integer dstLongitude;
    private String dstRegion;
    private String dstCity;


}
