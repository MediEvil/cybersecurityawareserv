package com.linkelee.api.service.cvas;

import com.linkelee.api.model.cvas.More;
import com.linkelee.api.request.cvas.TZRequset;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.response.cvas.*;

import javax.annotation.Resource;
import java.util.List;

public interface ZttsService  {

    List<ZttsCommResponse> getIcmpInfo();

    List<ZttsCommResponse> getFtpInfo();

    List<ZttsCommResponse> getSmtpInfo();

    List<ZttsCommResponse> getHttpInfo();

    List<ZttsCommResponse> getDnsInfo();

    List<ZttsCommResponse> wxsjList();

    List<GetServerMapAllResponse> getDnsMap();

    List<GetServerMapAllResponse> getFtpMap();

    List<GetServerMapAllResponse> getHttpMap();

    List<GetServerMapAllResponse> getIcmpMap();

    List<GetServerMapAllResponse> getSmtpMap();

    List<GetServerMapAllResponse> getThreatMap();

    List<More> getMore();

}

