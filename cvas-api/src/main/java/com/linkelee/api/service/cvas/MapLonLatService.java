package com.linkelee.api.service.cvas;

import com.linkelee.api.model.cvas.MapLonlat;
import com.linkelee.api.model.cvas.MapType;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.GetLinLatByCityResponse;

import java.util.List;

public interface MapLonLatService {


    /**
     *  根据地区名称查询经纬度
     */
    List<MapLonlat> getMapLonLatList();

    /**
     *  更新地图默认位置
     */
    int updateMapLonLat(MapLonlat mapLonlat);
}

