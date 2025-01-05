package com.linkelee.api.service.word;

import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.WxtskjResponse;

import java.util.List;

public interface WxtsNlService {
    String getcountIpnlHttp(WordTimeRequset wordTimeRequest);

    String getFVEYIpnlHttp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrynlHttp(WordTimeRequset wordTimeRequest);

    String getcountIpnlIcmp(WordTimeRequset wordTimeRequest);

    String getFVEYIpnlIcmp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrynlIcmp(WordTimeRequset wordTimeRequest);

    String getcountIpnlDns(WordTimeRequset wordTimeRequest);

    String getFVEYIpnlDns(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrynlDns(WordTimeRequset wordTimeRequest);

    String getcountIpnlFtp(WordTimeRequset wordTimeRequest);

    String getFVEYIpnlFtp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrynlFtp(WordTimeRequset wordTimeRequest);

    String getcountIpnlSmtp(WordTimeRequset wordTimeRequest);

    String getFVEYIpnlSmtp(WordTimeRequset wordTimeRequest);

    List<WxtskjResponse> getcountrynlSmtp(WordTimeRequset wordTimeRequest);
}
