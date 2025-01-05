package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.cvas.TZRequset;
import com.linkelee.api.response.cvas.ProbeResponse;
import com.linkelee.api.service.cvas.ProbeService;
import com.linkelee.biz.mapper.cvas.ProbeMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("ProbeService")
@DataSource("slave2")
public class ProbeServiceImpl extends ServiceImpl<ProbeMapper, ProbeResponse> implements ProbeService {
    @Override
    public Page<ProbeResponse> getProbeList(Page<ProbeResponse> page, TZRequset tzRequset) {
        List<ProbeResponse> getProbeList = baseMapper.getProbeList(page,tzRequset.getId(),tzRequset.getProbeNum());
        return page.setRecords(getProbeList);
    }

    @Override
    public Integer addProbe(TZRequset tzRequset) {
        return baseMapper.addProbe(tzRequset);
    }

    @Override
    public Integer updateProbe(TZRequset tzRequset) {
        return baseMapper.updateProbe(tzRequset);
    }

    @Override
    public List<ProbeResponse> getProbe(TZRequset tzRequset) {
        return baseMapper.getProbe(tzRequset);
    }
}
