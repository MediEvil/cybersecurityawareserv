package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.response.word.AqfxHttpResponse;
import org.mapstruct.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface AqfxHttpMapper extends BaseMapper<AqfxHttpResponse> {
    String getcountIpAqfxHttp(Date startTime, Date endTime);

    List<AqfxHttpResponse> getcountryAqfxHttp(Date startTime, Date endTime);

    String gettopThreatHttp(Date startTime, Date endTime);

    List<AqfxHttpResponse> getcountryAqfxHttpTopOne(String threatType ,Date startTime, Date endTime);

    List<AqfxHttpResponse> getcountryAqfxHttpCCTop(Date startTime, Date endTime);

    List<AqfxHttpResponse> getcountryAqfxHttpDYTop(Date startTime, Date endTime);
}
