package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.cvas.Dnsinfo;
import com.linkelee.api.service.cvas.CoordinateService;
import com.linkelee.biz.mapper.cvas.CoordinateMapper;

import java.util.List;

public class CoordinateServiceImpl extends ServiceImpl<CoordinateMapper, Dnsinfo> implements CoordinateService {
    @Override
    public List<Dnsinfo> getCoordinate() {
        return baseMapper.getCoordinate();
    }
}
