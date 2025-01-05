package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.request.cvas.ZcRequest;
import com.linkelee.api.response.cvas.ZcResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface ZcglMapper extends BaseMapper<ZcResponse> {
    List<ZcResponse> getZclb(Page<ZcResponse> page, String hostName, String intranetIp, String networkIp);

    Integer zcAdd(ZcRequest zcRequest);

    Integer zcDel(String id);

    Integer zcUpdate(ZcRequest zcRequest);

    List<ZcResponse> getZc(ZcRequest zcRequest);
}
