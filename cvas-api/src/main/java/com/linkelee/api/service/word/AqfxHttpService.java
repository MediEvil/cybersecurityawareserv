package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxHttpResponse;

import java.util.List;

public interface AqfxHttpService {
    String getcountIpAqfxHttp(WordTimeRequset wordTimeRequest);

    List<AqfxHttpResponse> getcountryAqfxHttp(WordTimeRequset wordTimeRequest);

    String gettopThreatHttp(WordTimeRequset wordTimeRequest);

    List<AqfxHttpResponse> getcountryAqfxHttpTopOne(WordTimeRequset wordTimeRequest);

    List<AqfxHttpResponse> getcountryAqfxHttpCCTop(WordTimeRequset wordTimeRequest);

    List<AqfxHttpResponse> getcountryAqfxHttpDYTop(WordTimeRequset wordTimeRequest);
}
