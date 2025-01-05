package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.TsbgResponse;

import java.util.List;

public interface TsbgService {
    String getCountIpHttp(WordTimeRequset wordTimeRequset);

    String getFVEYIpHttp(WordTimeRequset wordTimeRequset);

    List<TsbgResponse> getCountryHttp(WordTimeRequset wordTimeRequset);

    String getCountIpDns(WordTimeRequset wordTimeRequset);

    String getFVEYIpDns(WordTimeRequset wordTimeRequset);

    List<TsbgResponse> getCountryDns(WordTimeRequset wordTimeRequset);

    String getCountIpIcmp(WordTimeRequset wordTimeRequset);

    String getFVEYIpIcmp(WordTimeRequset wordTimeRequset);

    List<TsbgResponse> getCountryIcmp(WordTimeRequset wordTimeRequset);

    String getCountIpFtp(WordTimeRequset wordTimeRequset);

    String getFVEYIpFtp(WordTimeRequset wordTimeRequset);

    List<TsbgResponse> getCountryFtp(WordTimeRequset wordTimeRequset);

    String getCountIpSmtp(WordTimeRequset wordTimeRequset);

    String getFVEYIpSmtp(WordTimeRequset wordTimeRequset);

    List<TsbgResponse> getCountrySmtp(WordTimeRequset wordTimeRequset);

}
