package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.*;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.HistogramDetailResponse;
import com.linkelee.api.response.cvas.MoreResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.poi.ss.formula.functions.T;

import java.util.Date;
import java.util.List;

@Mapper
public interface WxtsMapper extends BaseMapper<Httpinfokuajing> {
    List<MoreResponse> getHTTPList();

    List<MoreResponse> getFTPList();

    List<MoreResponse> getSMTPList();

    List<MoreResponse> getDNSList();

    List<MoreResponse> getICMPList();

    List<WXSJ> getWXSJList();

    List<GetServerMapAllResponse> getDnsMap();

    List<GetServerMapAllResponse> getFtpMap();

    List<GetServerMapAllResponse> getHttpMap();

    List<GetServerMapAllResponse> getIcmpMap();

    List<GetServerMapAllResponse> getSmtpMap();

    List<GetServerMapAllResponse> getThreatMap();

    List<MoreResponse> getWXSJMoreList();

    List<WxtsMore> getMore();

    List<HistogramDetailResponse> wxsjHttpDetail();

    List<HistogramDetailResponse> zdgjHttpDetail();

    List<HistogramDetailResponse> jwnlHttpDetail();

    List<HistogramDetailResponse> wxsjIcmpDetail();

    List<HistogramDetailResponse> zdgjIcmpDetail();

    List<HistogramDetailResponse> jwnlIcmpDetail();

    List<HistogramDetailResponse> wxsjSmtpDetail();

    List<HistogramDetailResponse> zdgjSmtpDetail();

    List<HistogramDetailResponse> jwnlSmtpDetail();

    List<HistogramDetailResponse> wxsjFtpDetail();

    List<HistogramDetailResponse> zdgjFtpDetail();

    List<HistogramDetailResponse> jwnlFtpDetail();

    List<HistogramDetailResponse> wxsjDnsDetail();

    List<HistogramDetailResponse> zdgjDnsDetail();

    List<HistogramDetailResponse> jwnlDnsDetail();

    List<HistogramDetailResponse> fbxyDnsDetail();

    List<HistogramDetailResponse> kjxlDnsDetail();

    List<HistogramDetailResponse> tharetDiDetail();

    List<HistogramDetailResponse> tharetZhongDetail();

    List<HistogramDetailResponse> tharetGaoDetail();
}
