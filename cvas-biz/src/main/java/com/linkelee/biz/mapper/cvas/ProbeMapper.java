package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.TZRequset;
import com.linkelee.api.response.cvas.ProbeResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface ProbeMapper extends BaseMapper<ProbeResponse> {
    List<ProbeResponse> getProbeList(Page<ProbeResponse> page,String id,String probeNum);

    Integer addProbe(TZRequset tzRequset);

    Integer updateProbe(TZRequset tzRequset);

    List<ProbeResponse> getProbe(TZRequset tzRequset);
}
