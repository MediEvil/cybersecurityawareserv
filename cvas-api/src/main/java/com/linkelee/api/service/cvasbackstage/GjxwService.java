package com.linkelee.api.service.cvasbackstage;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.request.cvasbackstage.GjRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.ProbeResponse;

import java.util.List;

public interface GjxwService {
    List<ProbeResponse> getProbe();

//    Page<GetServerMapAllResponse> getThreatListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);
//
//    Page<GetServerMapAllResponse> getFtpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);
//
//    Page<GetServerMapAllResponse> getHttpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);
//
//    Page<GetServerMapAllResponse> getDnsListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);
//
//    Page<GetServerMapAllResponse> getIcmpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);
//
//    Page<GetServerMapAllResponse> getSmtpListTZ(Page<GetServerMapAllResponse> page, WordRequest timeRequest, GjRequest gjRequest);

    Page<GetServerMapAllResponse> getGJList(Page<GetServerMapAllResponse> page,TimeRequest timeRequest,GjRequest gjRequest );

    Page<GetServerMapAllResponse> getWXGJList(Page<GetServerMapAllResponse> page, TimeRequest timeRequest, GjRequest gjRequest);
}
