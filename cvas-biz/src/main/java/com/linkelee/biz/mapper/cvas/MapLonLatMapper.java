package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.Area;
import com.linkelee.api.model.cvas.MapLonlat;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.GetLinLatByCityResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MapLonLatMapper extends BaseMapper<MapLonlat> {

    /**
     *  根据地区名称查询经纬度
     */
    List<MapLonlat> getMapLonLatList();
}
