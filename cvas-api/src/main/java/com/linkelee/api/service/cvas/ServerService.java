package com.linkelee.api.service.cvas;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.response.cvas.ZttsCommResponse;

import java.util.List;

public interface ServerService extends IService<ServerType> {

    List<ServerType> getServer();
}
