package com.linkelee.biz.service.cvas;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.Warningnfo;
import com.linkelee.api.request.cvas.GetBjbgExcelRequest;
import com.linkelee.api.request.cvas.GetBjbgRequest;
import com.linkelee.api.response.cvas.GetBjbgExcelResponse;
import com.linkelee.api.response.cvas.GetBjbgResponse;
import com.linkelee.api.service.cvas.BjbgService;
import com.linkelee.biz.mapper.cvas.BjbgMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @ClassName: BjbgServiceImpl
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:12
 * @Version: v1.0
 */
@DataSource("slave2")
@Service("BjbgService")
public class BjbgServiceImpl extends ServiceImpl<BjbgMapper, Warningnfo> implements BjbgService {


    @Override
    public Page<GetBjbgResponse> getBjbgList(Page<GetBjbgResponse> page, GetBjbgRequest request) {
        List<GetBjbgResponse> appFoodList = baseMapper.getBjbgList(page, request.getSniffTimeBefore(), request.getSniffTimeAfter(), request.getProtocol(), request.getThreat());
        return page.setRecords(appFoodList);
    }


    @Override
    public List<GetBjbgExcelResponse> getBjbgExcelList(GetBjbgExcelRequest request) {
        List<GetBjbgExcelResponse> excelList = baseMapper.getBjbgExcelList(request.getSniffTimeBefore(), request.getSniffTimeAfter(), request.getProtocol(), request.getThreat());
        return excelList;
    }

}
