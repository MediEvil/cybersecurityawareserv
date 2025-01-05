package com.linkelee.biz.service.cvas;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.Case1guanlian;
import com.linkelee.api.request.cvas.LtRequest;
import com.linkelee.api.response.cvas.LtResponse;
import com.linkelee.api.response.cvas.lsListResponse;
import com.linkelee.api.service.cvas.WxltService;
import com.linkelee.biz.mapper.cvas.WxltMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@DataSource("slave2")
@Service("WxltService")
public class WxltServiceImpl extends ServiceImpl<WxltMapper, Case1guanlian> implements WxltService {
    @Override
    public List<LtResponse> getLTDataList() {
        return baseMapper.getLTDataList();
    }

    @Override
    public List<lsListResponse> getICMPDetails(LtRequest request) {
        return baseMapper.getICMPDetails(request);
    }

    @Override
    public List<lsListResponse> getDnsDetails(LtRequest request) {
        return baseMapper.getDnsDetails(request);
    }

    @Override
    public List<lsListResponse> getFtpDetails(LtRequest request) {
        return baseMapper.getFtpDetails(request);
    }

    @Override
    public String icmpTime(LtRequest request) {
        return baseMapper.icmpTime(request);
    }

    @Override
    public String FtpTime(LtRequest request) {
        return baseMapper.FtpTime(request);
    }

    @Override
    public String DnsTime(LtRequest request) {
        return baseMapper.DnsTime(request);
    }

    @Override
    public List<LtResponse> getServer(LtRequest ltRequest) {
        return baseMapper.getServer( ltRequest);
    }

    @Override
    public Page<LtResponse> getLTList(Page<LtResponse> page ,LtRequest ltRequest) {
        List<LtResponse> getLTList = baseMapper.getLTList(page,ltRequest);
        return page.setRecords(getLTList);
    }

    @Override
    public List<LtResponse> getIPList(LtRequest ltRequest) {
        return baseMapper.getIPList(ltRequest);
    }
}
