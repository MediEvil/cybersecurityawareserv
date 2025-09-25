package com.linkelee.biz.service.cvas;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.service.cvas.ServerTypeService;
import com.linkelee.biz.mapper.cvas.ServerTypeMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@DS("slave_2")
@Service("serverTypeService")
public class ServerTypeServiceImpl extends ServiceImpl<ServerTypeMapper, ServerType> implements ServerTypeService {

    @Override
    public List<ServerType> getServer() {
        return baseMapper.getServer();
    }
}
