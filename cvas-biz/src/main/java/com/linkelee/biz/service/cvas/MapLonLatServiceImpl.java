package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.cvas.Area;
import com.linkelee.api.model.cvas.MapLonlat;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.GetLinLatByCityResponse;
import com.linkelee.api.service.cvas.CityLonLatService;
import com.linkelee.api.service.cvas.MapLonLatService;
import com.linkelee.biz.mapper.cvas.CityLinLatMapper;
import com.linkelee.biz.mapper.cvas.MapLonLatMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("MapLonLatService")
public class MapLonLatServiceImpl extends ServiceImpl<MapLonLatMapper, MapLonlat> implements MapLonLatService {

    @Override
    public List<MapLonlat> getMapLonLatList() {
        return baseMapper.getMapLonLatList();
    }

    @Override
    public int updateMapLonLat(MapLonlat mapLonlat) {
        return baseMapper.updateById(mapLonlat);
    }


}
