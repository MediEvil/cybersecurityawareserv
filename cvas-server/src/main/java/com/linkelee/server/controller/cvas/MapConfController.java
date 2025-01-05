package com.linkelee.server.controller.cvas;

import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.MapLonlat;
import com.linkelee.api.model.cvas.MapType;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.request.cvas.UpdateMapConfRequest;
import com.linkelee.api.response.cvas.GetLinLatByCityResponse;
import com.linkelee.api.response.cvas.GetMapLaLoResponse;
import com.linkelee.api.service.cvas.CityLonLatService;
import com.linkelee.api.service.cvas.MapLonLatService;
import com.linkelee.api.service.cvas.MapTypeService;
import com.linkelee.api.service.cvas.ZttsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/mapConf")
public class MapConfController {

    @Autowired
    private MapTypeService mapTypeService;

    @Autowired
    private CityLonLatService cityLonLatService;


    @Autowired
    private MapLonLatService mapLonLatService;

    /**
     * 获取地图配置信息
     */
    @PostMapping("/getMapVersion")
    public JsonResult getMapVersion() {
        Map<String, Object> dataMap = new HashMap<>();
        //地图版本
        MapType mapType = mapTypeService.getMapType().get(0);
        //地图默认经纬度
        MapLonlat mapLonlat = mapLonLatService.getMapLonLatList().get(0);
        dataMap.put("mapTypeId", mapType.getId());
        dataMap.put("mapType", mapType.getType());

        dataMap.put("mapLonLatId", mapLonlat.getId());
        dataMap.put("province", mapLonlat.getProvince());
        dataMap.put("province_code", mapLonlat.getProvinceCode());
        dataMap.put("city", mapLonlat.getCity());
        dataMap.put("city_code", mapLonlat.getCityCode());
        dataMap.put("district", mapLonlat.getDistrict());
        dataMap.put("district_code", mapLonlat.getDistrictCode());
        dataMap.put("longitude", mapLonlat.getLongitude());
        dataMap.put("latitude", mapLonlat.getLatitude());
        return JsonResult.ok().put("data", dataMap);
    }


    /**
     * 根据地区名称，查询经纬度
     */
    @PostMapping("/getLinLatByCity")
    public JsonResult getLinLatByCity(@RequestBody GetLinLatByCityRequest getLinLatByCityRequest) {
        GetLinLatByCityResponse getLinLatByCityResponse = cityLonLatService.getLinLatByCity(getLinLatByCityRequest).get(0);
        return JsonResult.ok().put("data", getLinLatByCityResponse);
    }


    /**
     * 更新地图配置信息
     */
    @PostMapping("/updateMapConf")
    public JsonResult updateMapConf(@RequestBody UpdateMapConfRequest updateMapConfRequest) {
        MapType mapType = new MapType();
        mapType.setId(updateMapConfRequest.getMapTypeId());
        mapType.setType(updateMapConfRequest.getMapType());
        mapTypeService.updateMapType(mapType);

        MapLonlat mapLonlat = new MapLonlat();
        mapLonlat.setId(updateMapConfRequest.getMapLonLatId());
        mapLonlat.setProvince(updateMapConfRequest.getProvince());
        mapLonlat.setProvinceCode(updateMapConfRequest.getProvinceCode());
        mapLonlat.setCity(updateMapConfRequest.getCity());
        mapLonlat.setCityCode(updateMapConfRequest.getCityCode());
        mapLonlat.setDistrict(updateMapConfRequest.getDistrict());
        mapLonlat.setDistrictCode(updateMapConfRequest.getDistrictCode());
        mapLonlat.setLongitude(updateMapConfRequest.getLongitude());
        mapLonlat.setLatitude(updateMapConfRequest.getLatitude());
        mapLonLatService.updateMapLonLat(mapLonlat);
        return JsonResult.ok();
    }
}
