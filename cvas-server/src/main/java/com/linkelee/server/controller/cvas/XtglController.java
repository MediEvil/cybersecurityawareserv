package com.linkelee.server.controller.cvas;

import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysLog;
import com.linkelee.api.service.cvas.XtglService;
import com.linkelee.server.controller.base.AbstractController;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName: XtglController
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 10:00
 * @Version: v1.0
 */
@RestController
@RequestMapping("/xtgl")
public class XtglController extends AbstractController {

    @Autowired
    private XtglService xtglService;

    /**
     * 获取系统信息
     *
     * @return
     */
    @PostMapping("/getXtglList")
    @ApiOperation("获取全部系统信息")
    public JsonResult getXtglList() {
        List<SysLog> xtglList = xtglService.getXtglList();
        return JsonResult.ok().put("data", xtglList);
    }

}
