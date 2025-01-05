package com.linkelee.server.controller.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.google.gson.JsonObject;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.LtRequest;
import com.linkelee.api.response.cvas.LtResponse;
import com.linkelee.api.response.cvas.lsListResponse;
import com.linkelee.api.service.cvas.WxltService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.terracotta.offheapstore.HashingMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/wxlt")
public class WxltController {

    @Autowired
    private WxltService wxltService;

    //链条
    @GetMapping("/lt")
    public JsonResult lt() {
        //链条数据
        List<LtResponse> getLTDataList = wxltService.getLTDataList();
        Map<String, Map<String, List<String>>> map = new HashMap<>();
        for (LtResponse ltResponse : getLTDataList) {
            LtRequest ltRequest = new LtRequest();
            ltRequest.setLocalIp(ltResponse.getLocalIp());
            ltRequest.setInternetIp(ltResponse.getInternetIp());
            List<LtResponse> responseList = wxltService.getServer(ltRequest);
            Map<String, List<LtResponse>> collect = responseList.stream().collect(Collectors.groupingBy(LtResponse::getServer));
//            Map<String, List<lsListResponse>> resultList = responseList.stream().collect(Collectors.groupingBy(LtResponse::getServer, Collectors.mapping(LtResponse::getSniffTime, Collectors.toList())));
            ltResponse.setMapList(collect);
        }
        return JsonResult.ok().put("data", getLTDataList);
    }

    @PostMapping("/ltNew")
    public JsonResult ltNew(@RequestBody LtRequest ltRequest) {
        Page<LtResponse> getLTList = wxltService.getLTList(new Page<>(ltRequest.getPage(),ltRequest.getLimit()),ltRequest);
        List<LtResponse> getLTList1= getLTList.getRecords();
        for (LtResponse ltResponse : getLTList1) {
            LtRequest ltRequestIP = new LtRequest();
            ltRequestIP.setLocalIp(ltResponse.getLocalIp());
            ltRequestIP.setInternetIp(ltResponse.getInternetIp());
            List<LtResponse> responseList = wxltService.getIPList(ltRequestIP);
//            Map<String, List<LtResponse>> collect = responseList.stream().collect(Collectors.groupingBy(LtResponse::getLocalIp));
//            Map<String, List<lsListResponse>> resultList = responseList.stream().collect(Collectors.groupingBy(LtResponse::getServer, Collectors.mapping(LtResponse::getSniffTime, Collectors.toList())));
            ltResponse.setIpList(responseList);
        }
        return JsonResult.ok().put("data", getLTList);
    }
}