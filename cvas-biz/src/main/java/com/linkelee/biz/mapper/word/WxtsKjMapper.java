package com.linkelee.biz.mapper.word;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.WxtskjResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface WxtsKjMapper extends BaseMapper<WxtskjResponse> {
    String getcountIpkjHttp(WordTimeRequset wordTimeRequest);

    String getFVEYIpkjHttp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrykjHttp(WordTimeRequset wordTimeRequest);

    String getcountIpkjIcmp(WordTimeRequset wordTimeRequest);

    String getFVEYIpkjIcmp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrykjIcmp(WordTimeRequset wordTimeRequest);

    String getcountIpkjDns(WordTimeRequset wordTimeRequest);

    String getFVEYIpkjDns(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrykjDns(WordTimeRequset wordTimeRequest);

    String getcountIpkjFtp(WordTimeRequset wordTimeRequest);

    String getFVEYIpkjFtp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrykjFtp(WordTimeRequset wordTimeRequest);

    String getcountIpkjSmpt(WordTimeRequset wordTimeRequest);

    String getFVEYIpkjSmpt(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrykjSmpt(WordTimeRequset wordTimeRequest);
}
