package com.linkelee.server.controller.cvas;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysUser;
import com.linkelee.api.request.cvas.ZcRequest;
import com.linkelee.api.response.cvas.ZcResponse;
import com.linkelee.api.service.cvas.ZcglService;
import com.linkelee.api.validator.AddValidate;
import com.linkelee.api.validator.UpdateValidate;
import com.linkelee.server.controller.base.AbstractController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/zcgl")
public class ZcglController extends AbstractController {

    @Autowired
    private ZcglService zcglService;

    //显示列表,查询
    @PostMapping("/zclb")
    public JsonResult Zclb(@RequestBody ZcRequest zcRequest) {
        Page<ZcResponse> getZclb = zcglService.getZclb(new Page<>(zcRequest.getPage(),zcRequest.getLimit()),zcRequest);
        return JsonResult.ok().put("data", getZclb);
    }

    //增加
    @PostMapping("/zcadd")
    public JsonResult zcAdd(@RequestBody ZcRequest zcRequest){
        Integer zcAdd = zcglService.zcAdd(zcRequest);
        return JsonResult.ok();
    }

    //删除
    @PostMapping("/zcdel")
    public JsonResult zcDel(@RequestParam String id){
        Integer zcDel = zcglService.zcDel(id);
        return JsonResult.ok();
    }

    //修改查询
    @PostMapping("/zcupdate")
    public JsonResult zcUpdate(@RequestBody ZcRequest zcRequest){
        List<ZcResponse> getZc = zcglService.getZc(zcRequest);
        return JsonResult.ok().put("data" ,getZc.get(0));
    }

    //修改提交
    @PostMapping("/zctijiao")
    public JsonResult zctijiao(@RequestBody ZcRequest zcRequest){
        Integer zcUpdate = zcglService.zcUpdate(zcRequest);
        return JsonResult.ok();
    }





}
