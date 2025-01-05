package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.AqfxIcmpNWCResponse;
import com.linkelee.api.response.word.AqfxIcmpNWResponse;
import com.linkelee.api.response.word.AqfxIcmpThreatResponse;
import com.linkelee.api.response.word.AqfxIcmpWWCResponse;

import java.util.List;

public interface AqfxIcmpService {
    List<AqfxIcmpNWResponse> getCountIcmp(WordTimeRequset wordTimeRequest);

    List<AqfxIcmpNWResponse> getCountIcmpTopOne(WordTimeRequset wordTimeRequest);

    String getIcmpWWCount(WordTimeRequset wordTimeRequest);

    List<AqfxIcmpThreatResponse> getThreatType(WordTimeRequset wordTimeRequest);

    String getIcmpNWCcount(WordTimeRequset wordTimeRequest);

    List<AqfxIcmpNWCResponse> getThreatTypeTop(WordTimeRequset wordTimeRequest);

    String getIcmpWWCcount(WordTimeRequset wordTimeRequest);

    List<AqfxIcmpWWCResponse> getWWCountryTop(WordTimeRequset wordTimeRequest);
}
