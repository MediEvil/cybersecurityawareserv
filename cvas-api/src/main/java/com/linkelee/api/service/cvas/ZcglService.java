package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.request.cvas.ZcRequest;
import com.linkelee.api.response.cvas.ZcResponse;

import java.util.List;

public interface ZcglService {
    Page<ZcResponse> getZclb(Page<ZcResponse> page ,ZcRequest zcRequest);

    Integer zcAdd(ZcRequest zcRequest);

    Integer zcDel(String id);

    Integer zcUpdate(ZcRequest zcRequest);

    List<ZcResponse> getZc(ZcRequest zcRequest);

}
