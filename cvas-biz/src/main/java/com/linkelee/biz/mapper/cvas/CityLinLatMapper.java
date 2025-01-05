package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.Area;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CityLinLatMapper extends BaseMapper<Area> {
    /**
     *  根据地区名称查询经纬度
     */
    List<GetLinLatByCityResponse> getLinLatByCity(GetLinLatByCityRequest getLinLatByCityRequest);

}
