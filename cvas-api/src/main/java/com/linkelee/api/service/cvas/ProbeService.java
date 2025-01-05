package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.TZRequset;
import com.linkelee.api.response.cvas.ProbeResponse;
import java.util.List;

public interface ProbeService {
    Page<ProbeResponse> getProbeList(Page<ProbeResponse> page , TZRequset tzRequset);

    Integer addProbe(TZRequset tzRequset);

    Integer updateProbe(TZRequset tzRequset);

    List<ProbeResponse> getProbe(TZRequset tzRequset);
}
