package com.linkelee.api.service.cvas;

import com.linkelee.api.model.cvas.*;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.HistogramDetailResponse;
import com.linkelee.api.response.cvas.MoreResponse;
import org.apache.poi.ss.formula.functions.T;

import java.util.List;

public interface WxtsService {
    List<MoreResponse> getHTTPList();

    List<MoreResponse> getFTPList();

    List<MoreResponse> getSMTPList();

    List<MoreResponse> getDNSList();

    List<MoreResponse> getICMPList();

    List<WXSJ> getWXSJList();

    List<MoreResponse> getWXSJMoreList();


    List<GetServerMapAllResponse> getDnsMap();

    List<GetServerMapAllResponse> getFtpMap();

    List<GetServerMapAllResponse> getHttpMap();

    List<GetServerMapAllResponse> getIcmpMap();

    List<GetServerMapAllResponse> getSmtpMap();

    List<GetServerMapAllResponse> getThreatMap();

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
