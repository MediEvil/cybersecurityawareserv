package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.request.cvas.ZcRequest;
import com.linkelee.api.response.cvas.ZcResponse;
import com.linkelee.api.service.cvas.ZcglService;
import com.linkelee.biz.mapper.cvas.ZcglMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("ZcglService")
@DataSource("slave2")
public class ZcglServiceImpl extends ServiceImpl<ZcglMapper, ZcResponse> implements ZcglService {
    @Override
    public Page<ZcResponse> getZclb(Page<ZcResponse> page,ZcRequest zcRequest) {
        List<ZcResponse> getZclb = baseMapper.getZclb(page, zcRequest.getHostName(), zcRequest.getIntranetIp(), zcRequest.getNetworkIp());
        return page.setRecords(getZclb);
    }

    @Override
    public Integer zcAdd(ZcRequest zcRequest) {
        return baseMapper.zcAdd(zcRequest);
    }

    @Override
    public Integer zcDel(String id) {
        return baseMapper.zcDel(id);
    }

    @Override
    public Integer zcUpdate(ZcRequest zcRequest) {
        return baseMapper.zcUpdate(zcRequest);
    }

    @Override
    public List<ZcResponse> getZc(ZcRequest zcRequest) {
        return baseMapper.getZc(zcRequest);
    }
}
