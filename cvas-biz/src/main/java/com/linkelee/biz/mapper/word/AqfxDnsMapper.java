package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.response.word.AqfxDnsNWResponse;
import com.linkelee.api.response.word.AqfxDnsResponse;
import com.linkelee.api.response.word.AqfxDnsWWResponse;
import org.mapstruct.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface AqfxDnsMapper extends BaseMapper<AqfxDnsResponse> {
    String getDnsIpCount(Date startTime, Date endTime);

    String getDnsIpFVEYCount(Date startTime, Date endTime);

    List<AqfxDnsResponse> getCountryTop(Date startTime, Date endTime);

    List<AqfxDnsNWResponse> getDnsIpTop(Date startTime, Date endTime);

    List<AqfxDnsNWResponse> getDnsbytesTop(Date startTime, Date endTime);

    String getDnsWNIpCount(Date startTime, Date endTime);

    List<AqfxDnsWWResponse> getDnsWWIpTop(Date startTime, Date endTime);

    List<AqfxDnsWWResponse> getDnsWWIBytespTop(Date startTime, Date endTime);
}
