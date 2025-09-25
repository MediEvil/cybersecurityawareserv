package com.linkelee.server.controller.cvas;

import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.service.cvas.ServerTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
//todo get from redis
public class MapController {

    @Autowired
    private ServerTypeService serverTypeService;

    @GetMapping("/map/protocolList")
    public JsonResult getProtocolList() {
        List<ServerType> list = serverTypeService.list();
        return JsonResult.ok().put("list", list);
    }

    @GetMapping("/map/generalFlowLine")
    public JsonResult getGeneral() {


        return null;
    }
}
