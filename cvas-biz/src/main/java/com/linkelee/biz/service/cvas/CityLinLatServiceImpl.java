package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.cvas.Area;
import com.linkelee.api.request.cvas.GetLinLatByCityRequest;
import com.linkelee.api.response.cvas.*;
import com.linkelee.api.service.cvas.CityLonLatService;
import com.linkelee.biz.mapper.cvas.CityLinLatMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("CityLonLatService")
public class CityLinLatServiceImpl extends ServiceImpl<CityLinLatMapper, Area> implements CityLonLatService {

    @Override
    public List<GetLinLatByCityResponse> getLinLatByCity(GetLinLatByCityRequest getLinLatByCityRequest) {
        return baseMapper.getLinLatByCity(getLinLatByCityRequest);
    }
}
