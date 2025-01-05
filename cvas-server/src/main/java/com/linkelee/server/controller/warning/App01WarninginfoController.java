package com.linkelee.server.controller.warning;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.other.App01Warninginfo;
import com.linkelee.api.request.cvas.GetBjbgRequest;
import com.linkelee.api.response.cvas.GetBjbgResponse;
import com.linkelee.api.service.other.IApp01WarninginfoService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.stereotype.Controller;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author rjt
 * @since 2023-12-04
 */
@RestController
@RequestMapping("/app01Warninginfo")
public class App01WarninginfoController {

    @Autowired
    private IApp01WarninginfoService warninginfoService;

    @DataSource("slave2")
    @GetMapping("/getWarninginfoList")
    public JsonResult getWarninginfoList(@RequestParam(defaultValue = "1") int pageNum,
                                         @RequestParam(defaultValue = "10") int pageSize,
                                         @RequestParam (required = false)  Integer threatLevel,
                                         @RequestParam Integer month) {
        IPage<App01Warninginfo> page = warninginfoService.getWarninginfoList(threatLevel, month, pageNum, pageSize);
        return JsonResult.ok().put("page", page);
    }


}

