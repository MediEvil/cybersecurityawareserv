package com.linkelee.biz.service.cvas;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.model.cvas.Warningnfo;
import com.linkelee.api.request.cvas.GetBjbgExcelRequest;
import com.linkelee.api.request.cvas.GetBjbgRequest;
import com.linkelee.api.response.cvas.GetBjbgExcelResponse;
import com.linkelee.api.response.cvas.GetBjbgResponse;
import com.linkelee.api.service.cvas.BjbgService;
import com.linkelee.api.service.cvas.ServerService;
import com.linkelee.biz.mapper.cvas.BjbgMapper;
import com.linkelee.biz.mapper.cvas.GetServerMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @ClassName: BjbgServiceImpl
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 14:12
 * @Version: v1.0
 */
@Deprecated
@DataSource("slave2")
@Service("ServerService")
public class GetServiceImpl extends ServiceImpl<GetServerMapper, ServerType> implements ServerService {


    @Override
    public List<ServerType> getServer() {
        return  baseMapper.getServer();
    }
}
