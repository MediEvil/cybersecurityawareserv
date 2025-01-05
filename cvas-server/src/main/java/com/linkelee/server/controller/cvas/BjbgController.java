package com.linkelee.server.controller.cvas;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.GetBjbgExcelRequest;
import com.linkelee.api.request.cvas.GetBjbgRequest;
import com.linkelee.api.response.cvas.GetBjbgExcelResponse;
import com.linkelee.api.response.cvas.GetBjbgResponse;
import com.linkelee.api.service.cvas.BjbgService;
import com.linkelee.api.util.DateUtils;
import com.linkelee.server.controller.base.AbstractController;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * @ClassName: BjbgController
 * @Description: TODO
 * @Author: LY
 * @Date: 2021/11/15 12:33
 * @Version: v1.0
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/bjbg")
public class BjbgController extends AbstractController {
    @Autowired
    private BjbgService bjbgService;

    /**
     * 展示警报
     *
     * @param getBjbgRequest
     * @return
     */
    @DataSource("slave2")
    @PostMapping("/getBjbgList")
    @ApiOperation("获取报警警报")
    public JsonResult getBjbgList(@RequestBody GetBjbgRequest getBjbgRequest) {
        Page<GetBjbgResponse> page = bjbgService.getBjbgList(new Page<>(getBjbgRequest.getPage(), getBjbgRequest.getLimit()), getBjbgRequest);
        return JsonResult.ok().put("page", page);
    }

    /**
     * Excel导出
     *
     * @param response
     * @param dstCountry
     * @throws IOException
     */
    @DataSource("slave2")
    @GetMapping("/export")
    @ApiOperation("导出Excel文件")
    public void export(HttpServletResponse response, @RequestParam(required = false) String sniffTimeBefore,
                       @RequestParam(required = false) String sniffTimeAfter,
                       @RequestParam(required = false) String protocol,
                       @RequestParam(required = false) String threat) throws IOException {
        GetBjbgExcelRequest getBjbgExcelRequest = new GetBjbgExcelRequest();
//        Date a=DateUtils.stringToDate(getBjbgExcelRequest.getSniffTimeAfter());
        getBjbgExcelRequest.setSniffTimeBefore(DateUtils.stringToDate(sniffTimeBefore, "yyyy-MM-dd HH:mm:ss.ssssss"));
        getBjbgExcelRequest.setSniffTimeAfter(DateUtils.stringToDate(sniffTimeAfter, "yyyy-MM-dd HH:mm:ss.ssssss"));
        getBjbgExcelRequest.setProtocol(protocol);
        getBjbgExcelRequest.setThreat(threat);
        List<GetBjbgExcelResponse> bjbgExcelList = bjbgService.getBjbgExcelList(getBjbgExcelRequest);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("报警信息", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
        EasyExcel.write(response.getOutputStream(), GetBjbgExcelResponse.class)
                .sheet("sheet1")
                .doWrite(bjbgExcelList);

    }

}
