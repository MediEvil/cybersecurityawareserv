package com.linkelee.server.controller.cvas;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.service.cvas.ServerTypeService;
import com.linkelee.api.util.RedisUtils;
import com.linkelee.server.task.ZttsDataUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class MapFixController {

    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private ServerTypeService serverTypeService;

//    @GetMapping("/zttsSummary/getServer")
//    public Map getProtocolList() {
//        ZttsDataUtils zttsDataUtils = new ZttsDataUtils();
//
//        zttsDataUtils.getServer();
//
//        return (JSONObject) JSON.parse(redisUtils.get("serverTypeList"));
//    }
//
//    @GetMapping("/zttsSummary/icmp")
//    public JsonResult icmp() {
//
//        return null;
//    }
}
