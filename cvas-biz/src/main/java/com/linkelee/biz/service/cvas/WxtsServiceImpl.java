package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.*;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.HistogramDetailResponse;
import com.linkelee.api.response.cvas.MoreResponse;
import com.linkelee.api.service.cvas.WxtsService;
import com.linkelee.biz.mapper.cvas.WxtsMapper;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.stereotype.Service;

import java.util.List;

@DataSource("slave2")
@Service("WxtsService")
public class WxtsServiceImpl extends ServiceImpl<WxtsMapper, Httpinfokuajing> implements WxtsService {
    @Override
    public List<MoreResponse> getHTTPList() {
        return baseMapper.getHTTPList();
    }

    @Override
    public List<MoreResponse> getFTPList() {
        return baseMapper.getFTPList();
    }

    @Override
    public List<MoreResponse> getSMTPList() {
        return baseMapper.getSMTPList();
    }

    @Override
    public List<MoreResponse> getDNSList() {
        return baseMapper.getDNSList();
    }

    @Override
    public List<MoreResponse> getICMPList() {
        return baseMapper.getICMPList();
    }

    @Override
    public List<WXSJ> getWXSJList() {
        return baseMapper.getWXSJList();
    }

    @Override
    public List<MoreResponse> getWXSJMoreList() {
        return baseMapper.getWXSJMoreList();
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
    public List<WxtsMore> getMore() {
        return baseMapper.getMore();
    }

    @Override
    public List<HistogramDetailResponse> wxsjHttpDetail() {
        return baseMapper.wxsjHttpDetail();
    }

    @Override
    public List<HistogramDetailResponse> zdgjHttpDetail() {
        return baseMapper.zdgjHttpDetail();
    }

    @Override
    public List<HistogramDetailResponse> jwnlHttpDetail() {
        return baseMapper.jwnlHttpDetail();
    }

    @Override
    public List<HistogramDetailResponse> wxsjIcmpDetail() {
        return baseMapper.wxsjIcmpDetail();
    }

    @Override
    public List<HistogramDetailResponse> zdgjIcmpDetail() {
        return baseMapper.zdgjIcmpDetail();
    }

    @Override
    public List<HistogramDetailResponse> jwnlIcmpDetail() {
        return baseMapper.jwnlIcmpDetail();
    }

    @Override
    public List<HistogramDetailResponse> wxsjSmtpDetail() {
        return baseMapper.wxsjSmtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> zdgjSmtpDetail() {
        return baseMapper.zdgjSmtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> jwnlSmtpDetail() {
        return baseMapper.jwnlSmtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> wxsjFtpDetail() {
        return baseMapper.wxsjFtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> zdgjFtpDetail() {
        return baseMapper.zdgjFtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> jwnlFtpDetail() {
        return baseMapper.jwnlFtpDetail();
    }

    @Override
    public List<HistogramDetailResponse> wxsjDnsDetail() {
        return baseMapper.wxsjDnsDetail();
    }

    @Override
    public List<HistogramDetailResponse> zdgjDnsDetail() {
        return baseMapper.zdgjDnsDetail();
    }

    @Override
    public List<HistogramDetailResponse> jwnlDnsDetail() {
        return baseMapper.jwnlDnsDetail();
    }

    @Override
    public List<HistogramDetailResponse> fbxyDnsDetail() {
        return baseMapper.fbxyDnsDetail();
    }

    @Override
    public List<HistogramDetailResponse> kjxlDnsDetail() {
        return baseMapper.kjxlDnsDetail();
    }

    @Override
    public List<HistogramDetailResponse> tharetDiDetail() {
        return baseMapper.tharetDiDetail();
    }

    @Override
    public List<HistogramDetailResponse> tharetZhongDetail() {
        return baseMapper.tharetZhongDetail();
    }

    @Override
    public List<HistogramDetailResponse> tharetGaoDetail() {
        return baseMapper.tharetGaoDetail();
    }
}
