package com.linkelee.server.controller.cvas;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.BjRequset;
import com.linkelee.api.response.cvas.BjResponse;
import com.linkelee.api.service.cvas.BjlbService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/bjlb")
public class BjlbController {

    @Autowired
    private BjlbService bjlbService;

    //列表，查询
    @PostMapping("/bjlb")
    public JsonResult bjlb(@RequestBody BjRequset bjRequset) {
        Page<BjResponse> getBjlb = bjlbService.getBjlb(new Page<>(bjRequset.getPage(),bjRequset.getLimit()),bjRequset);
        return JsonResult.ok().put("data", getBjlb);
    }

    //确认按钮
    @PostMapping("/qran")
    public JsonResult qran(@RequestParam String id) {
        Integer checkUpdate = bjlbService.checkUpdate(id);
        return JsonResult.ok();
    }



}
