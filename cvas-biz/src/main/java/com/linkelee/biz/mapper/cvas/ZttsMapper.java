package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.*;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.response.cvas.*;

import org.apache.ibatis.annotations.Mapper;
import org.apache.poi.ss.formula.functions.T;

import java.util.Date;
import java.util.List;

@Mapper
public interface ZttsMapper extends BaseMapper<Icmpinfo> {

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
