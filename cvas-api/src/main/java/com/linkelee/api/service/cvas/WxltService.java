package com.linkelee.api.service.cvas;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.LtRequest;
import com.linkelee.api.response.cvas.LtResponse;
import com.linkelee.api.response.cvas.lsListResponse;

import java.util.List;

public interface WxltService{
    List<LtResponse> getLTDataList();

    List<lsListResponse> getICMPDetails(LtRequest request);

    List<lsListResponse> getDnsDetails(LtRequest request);

    List<lsListResponse> getFtpDetails(LtRequest request);

    String icmpTime(LtRequest request);

    String FtpTime(LtRequest request);

    String DnsTime(LtRequest request);

    List<LtResponse> getServer(LtRequest ltRequest);

    Page<LtResponse> getLTList(Page<LtResponse> page,LtRequest ltRequest);

    List<LtResponse> getIPList(LtRequest ltRequest);
}
