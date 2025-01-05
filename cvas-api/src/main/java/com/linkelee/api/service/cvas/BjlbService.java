package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.request.cvas.BjRequset;
import com.linkelee.api.response.cvas.BjResponse;

import java.util.List;

public interface BjlbService {
    Page<BjResponse> getBjlb(Page<BjResponse> page , BjRequset bjRequset);

    Integer checkUpdate(String id);

}
