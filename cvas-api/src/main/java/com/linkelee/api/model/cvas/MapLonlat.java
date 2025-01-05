package com.linkelee.api.model.cvas;

import lombok.Data;

@Data
public class MapLonlat {
    private Integer id;
    private String province;
    private String provinceCode;
    private String city;
    private String cityCode;
    private String district;
    private String districtCode;
    private String longitude;
    private String latitude;
}
