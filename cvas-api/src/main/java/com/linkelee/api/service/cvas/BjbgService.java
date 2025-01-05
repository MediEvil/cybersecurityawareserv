package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.cvas.Dnsinfo;
import com.linkelee.api.model.cvas.Warningnfo;
import com.linkelee.api.request.cvas.GetBjbgExcelRequest;
import com.linkelee.api.request.cvas.GetBjbgRequest;
import com.linkelee.api.response.cvas.GetBjbgExcelResponse;
import com.linkelee.api.response.cvas.GetBjbgResponse;

import java.util.List;

/**
 * @ClassName: BjbgService
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:07
 * @Version: v1.0
 */
public interface BjbgService extends IService<Warningnfo> {

    /**
     * 展示警报
     *
     * @param page
     * @param request
     * @return
     */
    Page<GetBjbgResponse> getBjbgList(Page<GetBjbgResponse> page, GetBjbgRequest request);


    List<GetBjbgExcelResponse> getBjbgExcelList(GetBjbgExcelRequest request);


}
