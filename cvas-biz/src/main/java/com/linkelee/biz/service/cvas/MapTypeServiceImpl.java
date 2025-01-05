package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.cvas.MapType;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.service.cvas.MapTypeService;
import com.linkelee.api.service.cvas.ServerService;
import com.linkelee.biz.mapper.cvas.GetServerMapper;
import com.linkelee.biz.mapper.cvas.MapTypeMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("MapTypeService")
public class MapTypeServiceImpl  extends ServiceImpl<MapTypeMapper, MapType> implements MapTypeService {
    @Override
    public List<MapType> getMapType() {
        return baseMapper.getMapType();
    }

    @Override
    public int updateMapType(MapType mapType) {
        return baseMapper.updateById(mapType);
    }
}
