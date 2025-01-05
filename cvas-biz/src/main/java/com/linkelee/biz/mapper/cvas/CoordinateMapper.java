package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.Dnsinfo;

import java.util.List;

public interface CoordinateMapper extends BaseMapper<Dnsinfo> {
    List<Dnsinfo> getCoordinate();
}
