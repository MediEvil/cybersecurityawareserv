package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.response.word.AqfxIcmpNWCResponse;
import com.linkelee.api.response.word.AqfxIcmpNWResponse;
import com.linkelee.api.response.word.AqfxIcmpThreatResponse;
import com.linkelee.api.response.word.AqfxIcmpWWCResponse;
import org.mapstruct.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface AqfxImplMapper extends BaseMapper<AqfxIcmpNWResponse> {
    List<AqfxIcmpNWResponse> getCountIcmp(Date startTime, Date endTime);

    List<AqfxIcmpNWResponse> getCountIcmpTopOne(Date startTime, Date endTime);

    String getIcmpWWCount(Date startTime, Date endTime);

    List<AqfxIcmpThreatResponse> getThreatType(Date startTime, Date endTime);

    String getIcmpNWCcount(Date startTime, Date endTime);

    List<AqfxIcmpNWCResponse> getThreatTypeTop(Date startTime, Date endTime);

    String getIcmpWWCcount(Date startTime, Date endTime);

    List<AqfxIcmpWWCResponse> getWWCountryTop(Date startTime, Date endTime);
}
