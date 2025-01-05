package com.linkelee.server.controller.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.TZRequset;
import com.linkelee.api.response.cvas.ProbeResponse;
import com.linkelee.api.service.cvas.ProbeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/probe")
public class ProbeController {
    @Autowired
    private ProbeService probeService;

    //获取探针列表,查询探针
    @PostMapping("/getProbeList")
    public JsonResult getProbeList(@RequestBody TZRequset tzRequset) {
        Page<ProbeResponse> getProbeList = probeService.getProbeList(new Page<>(tzRequset.getPage(),tzRequset.getLimit()),tzRequset);
        return JsonResult.ok().put( "getMap", getProbeList );
    }
    //增加探针
    @PostMapping("/addProbe")
    public JsonResult addProbe(@RequestBody TZRequset tzRequset){
        Integer addProbe = probeService.addProbe(tzRequset);
        return JsonResult.ok();
    }
    //修改探针
    @PostMapping("/updateProbe")
    public JsonResult updateProbe(@RequestBody TZRequset tzRequset){
        Integer updateProbe = probeService.updateProbe(tzRequset);
        return JsonResult.ok();
    }
    //修改探针查询
    @PostMapping("/getProbe")
    public JsonResult getProbe(@RequestBody TZRequset tzRequset) {
        List<ProbeResponse> getProbe = probeService.getProbe(tzRequset);
        return JsonResult.ok().put( "getProbe", getProbe.get(0) );
    }
}
