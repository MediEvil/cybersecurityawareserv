package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.cvas.Case1guanlian;
import com.linkelee.api.request.cvas.LtRequest;
import com.linkelee.api.response.cvas.LtResponse;
import com.linkelee.api.response.cvas.lsListResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WxltMapper extends BaseMapper<Case1guanlian> {
    List<LtResponse> getLTDataList();

    List<lsListResponse> getICMPDetails(LtRequest request);

    List<lsListResponse> getDnsDetails(LtRequest request);

    List<lsListResponse> getFtpDetails(LtRequest request);

    String icmpTime(LtRequest request);

    String FtpTime(LtRequest request);

    String DnsTime(LtRequest request);

    List<LtResponse> getServer(LtRequest ltRequest);

    List<LtResponse> getLTList(Page<LtResponse> page, LtRequest ltRequest);

    List<LtResponse> getIPList(LtRequest ltRequest);
}
