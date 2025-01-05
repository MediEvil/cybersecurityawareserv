package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxDnsNWResponse;
import com.linkelee.api.response.word.AqfxDnsResponse;
import com.linkelee.api.response.word.AqfxDnsWWResponse;

import java.util.List;

public interface AqfxDnsService {
    String getDnsIpCount(WordTimeRequset wordTimeRequest);

    String getDnsIpFVEYCount(WordTimeRequset wordTimeRequest);

    List<AqfxDnsResponse> getCountryTop(WordTimeRequset wordTimeRequest);

    List<AqfxDnsNWResponse> getDnsIpTop(WordTimeRequset wordTimeRequest);

    List<AqfxDnsNWResponse> getDnsbytesTop(WordTimeRequset wordTimeRequest);

    String getDnsWNIpCount(WordTimeRequset wordTimeRequest);

    List<AqfxDnsWWResponse> getDnsWWIpTop(WordTimeRequset wordTimeRequest);

    List<AqfxDnsWWResponse> getDnsWWIBytespTop(WordTimeRequset wordTimeRequest);
}
