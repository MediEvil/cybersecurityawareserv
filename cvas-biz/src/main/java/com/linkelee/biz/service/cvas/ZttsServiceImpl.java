package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.*;
import com.linkelee.api.response.cvas.*;
import com.linkelee.api.service.cvas.ZttsService;
import com.linkelee.biz.mapper.cvas.ZttsMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("ZttsService")
@DataSource("slave2")
public class ZttsServiceImpl extends ServiceImpl<ZttsMapper, Icmpinfo> implements ZttsService {


    @Override
    public List<ZttsCommResponse> getIcmpInfo() {
        return baseMapper.getIcmpInfo();
    }

    @Override
    public List<ZttsCommResponse> getFtpInfo() {
        return baseMapper.getFtpInfo();
    }

    @Override
    public List<ZttsCommResponse> getSmtpInfo() {
        return baseMapper.getSmtpInfo();
    }

    @Override
    public List<ZttsCommResponse> getHttpInfo() {
        return baseMapper.getHttpInfo();
    }

    @Override
    public List<ZttsCommResponse> getDnsInfo() {
        return baseMapper.getDnsInfo();
    }


    @Override
    public List<ZttsCommResponse> wxsjList() {
        return baseMapper.wxsjList();
    }

    @Override
    public List<GetServerMapAllResponse> getDnsMap() {
        return baseMapper.getDnsMap();
    }

    @Override
    public List<GetServerMapAllResponse> getFtpMap() {
        return baseMapper.getFtpMap();
    }

    @Override
    public List<GetServerMapAllResponse> getHttpMap() {
        return baseMapper.getHttpMap();
    }

    @Override
    public List<GetServerMapAllResponse> getIcmpMap() {
        return baseMapper.getIcmpMap();
    }

    @Override
    public List<GetServerMapAllResponse> getSmtpMap() {
        return baseMapper.getSmtpMap();
    }

    @Override
    public List<GetServerMapAllResponse> getThreatMap() {
        return baseMapper.getThreatMap();
    }

    @Override
    public List<More> getMore() {
        return baseMapper.getMore();
    }

}
