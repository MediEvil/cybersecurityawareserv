package com.linkelee.api.request.cvas;

import lombok.Data;

@Data
public class UpdateMapConfRequest {
    private Integer mapTypeId;
    private String mapType;

    private Integer mapLonLatId;
    private String province;
    private String provinceCode;
    private String city;
    private String cityCode;
    private String district;
    private String districtCode;
    private String longitude;
    private String latitude;
}
