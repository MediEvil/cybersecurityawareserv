package com.linkelee.api.service.cvas;

import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.*;

import java.util.List;

public interface CityLonLatService {


    /**
     *  根据地区名称查询经纬度
     */
    List<GetLinLatByCityResponse> getLinLatByCity(GetLinLatByCityRequest getLinLatByCityRequest);


}

