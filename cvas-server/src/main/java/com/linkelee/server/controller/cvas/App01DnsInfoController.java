package com.linkelee.server.controller.cvas;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.linkelee.api.annotation.DataSource;
import com.linkelee.api.model.App01DnsInfo;
import com.linkelee.api.service.IApp01DnsInfoService;
import com.linkelee.server.controller.base.AbstractController;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class App01DnsInfoController extends AbstractController {

    private final IApp01DnsInfoService app01DnsInfoService;

    @DataSource("slave2")
    @ApiOperation("export")
    @GetMapping("/export")
    public void export(HttpServletResponse response,
                       @RequestParam(required = false) String dstCountry) throws IOException {

        List<App01DnsInfo> app01DnsInfos =
            app01DnsInfoService.list(
                new QueryWrapper<App01DnsInfo>()
                    .eq(StringUtils.isNotBlank(dstCountry), "dst_country", dstCountry)
                    .last("limit 10")
            );

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("导出", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");


        EasyExcel.write(response.getOutputStream(), App01DnsInfo.class)
            .sheet("sheet1")
//            .registerWriteHandler(mergeStrategy)
            .doWrite(app01DnsInfos);
    }

}
