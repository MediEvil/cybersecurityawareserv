package com.linkelee.biz.service.cvasbackstage;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.request.cvasbackstage.GjRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.ProbeResponse;
import com.linkelee.api.service.cvasbackstage.GjxwService;
import com.linkelee.biz.mapper.cvasbackstage.GjxwMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("GjxwService")
@DataSource("slave2")
public class GjxwServiceImpl extends ServiceImpl<GjxwMapper, ProbeResponse> implements GjxwService {
    @Override
    public List<ProbeResponse> getProbe() {
        return baseMapper.getProbe();
    }

//    @Override
//    public Page<GetServerMapAllResponse> getThreatListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse> getThreatListTZ = baseMapper.getThreatListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getThreatListTZ);
//    }
//
//    @Override
//    public Page<GetServerMapAllResponse> getFtpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse> getFtpListTZ = baseMapper.getFtpListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getFtpListTZ);
//    }
//
//    @Override
//    public Page<GetServerMapAllResponse> getHttpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse> getHttpListTZ = baseMapper.getHttpListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getHttpListTZ);
//    }
//
//    @Override
//    public Page<GetServerMapAllResponse> getDnsListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse> getDnsListTZ = baseMapper.getDnsListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getDnsListTZ);
//    }
//
//    @Override
//    public Page<GetServerMapAllResponse> getIcmpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse> getIcmpListTZ = baseMapper.getIcmpListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getIcmpListTZ);
//    }
//
//    @Override
//    public Page<GetServerMapAllResponse> getSmtpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest) {
//        List<GetServerMapAllResponse > getSmtpListTZ = baseMapper.getSmtpListTZ(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getTZ());
//        return page.setRecords(getSmtpListTZ);
//    }

    @Override
    public Page<GetServerMapAllResponse> getGJList(Page<GetServerMapAllResponse> page ,TimeRequest timeRequest, GjRequest gjRequest) {
        List<GetServerMapAllResponse> getGJList = baseMapper.getGJList(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getProbe());
        return page.setRecords(getGJList);
    }

    @Override
    public Page<GetServerMapAllResponse> getWXGJList(Page<GetServerMapAllResponse> page, TimeRequest timeRequest, GjRequest gjRequest) {
        List<GetServerMapAllResponse> getWXGJList = baseMapper.getWXGJList(page,timeRequest.getStartTime(),timeRequest.getEndTime(),gjRequest.getProbe());
        return page.setRecords(getWXGJList);
    }
}
