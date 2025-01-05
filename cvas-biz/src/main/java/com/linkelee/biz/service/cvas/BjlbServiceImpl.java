package com.linkelee.biz.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.request.cvas.BjRequset;
import com.linkelee.api.response.cvas.BjResponse;
import com.linkelee.api.service.cvas.BjlbService;
import com.linkelee.biz.mapper.cvas.BjlbMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("BjlbService")
@DataSource("slave2")
public class BjlbServiceImpl extends ServiceImpl<BjlbMapper, BjResponse> implements BjlbService {
    @Override
    public Page<BjResponse> getBjlb(Page<BjResponse> page, BjRequset bjRequset) {
        List<BjResponse> getZclb = baseMapper.getBjlb(page, bjRequset.getHostName(), bjRequset.getIntranetIp(), bjRequset.getNetworkIp());
        return page.setRecords(getZclb);
    }
    @Override
    public Integer checkUpdate(String id) {
        return baseMapper.checkUpdate(id);
    }

}
