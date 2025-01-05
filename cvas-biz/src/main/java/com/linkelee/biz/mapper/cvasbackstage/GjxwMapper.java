package com.linkelee.biz.mapper.cvasbackstage;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.ProbeResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface GjxwMapper extends BaseMapper<ProbeResponse> {
    List<ProbeResponse> getProbe();

//    List<GetServerMapAllResponse> getThreatListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);
//
//    List<GetServerMapAllResponse> getFtpListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);
//
//    List<GetServerMapAllResponse> getHttpListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);
//
//    List<GetServerMapAllResponse> getDnsListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);
//
//    List<GetServerMapAllResponse> getIcmpListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);
//
//    List<GetServerMapAllResponse> getSmtpListTZ(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] TZ);

    List<GetServerMapAllResponse> getGJList(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] probe);

    List<GetServerMapAllResponse> getWXGJList(Page<GetServerMapAllResponse> page, Date startTime, Date endTime, String[] probe);
}
