package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.response.word.TsbgResponse;
import org.mapstruct.Mapper;

import java.util.Date;
import java.util.List;

@Mapper
public interface TsbgMapper extends BaseMapper<TsbgResponse> {
    String getCountIpHttp(Date startTime, Date endTime);

    String getFVEYIpHttp(Date startTime, Date endTime);

    List<TsbgResponse> getCountryHttp(Date startTime, Date endTime);

    String getCountIpDns(Date startTime, Date endTime);

    String getFVEYIpDns(Date startTime, Date endTime);

    List<TsbgResponse> getCountryDns(Date startTime, Date endTime);

    String getCountIpIcmp(Date startTime, Date endTime);

    String getFVEYIpIcmp(Date startTime, Date endTime);

    List<TsbgResponse> getCountryIcmp(Date startTime, Date endTime);

    String getCountIpFtp(Date startTime, Date endTime);

    String getFVEYIpFtp(Date startTime, Date endTime);

    List<TsbgResponse> getCountryFtp(Date startTime, Date endTime);

    String getCountIpSmtp(Date startTime, Date endTime);

    String getFVEYIpSmtp(Date startTime, Date endTime);

    List<TsbgResponse> getCountrySmtp(Date startTime, Date endTime);

}
