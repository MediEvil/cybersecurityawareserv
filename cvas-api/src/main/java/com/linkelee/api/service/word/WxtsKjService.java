package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.WxtskjResponse;

import java.util.List;

public interface WxtsKjService {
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
