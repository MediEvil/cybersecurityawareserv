package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.cvas.ServerType;

import java.util.List;

public interface ServerTypeService extends IService<ServerType> {

    List<ServerType> getServer();

}
