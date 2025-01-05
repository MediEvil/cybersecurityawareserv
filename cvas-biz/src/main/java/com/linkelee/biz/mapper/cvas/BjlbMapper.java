package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.BjRequset;
import com.linkelee.api.response.cvas.BjResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface BjlbMapper extends BaseMapper<BjResponse> {
    List<BjResponse> getBjlb(Page<BjResponse> page, String hostName, String intranetIp, String networkIp);

    Integer checkUpdate(String id);

}
