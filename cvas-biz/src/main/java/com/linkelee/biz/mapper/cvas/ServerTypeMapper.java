package com.linkelee.biz.mapper.cvas;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.cvas.ServerType;

import java.util.List;

public interface ServerTypeMapper extends BaseMapper<ServerType> {

    List<ServerType> getServer();

}
