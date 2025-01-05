package com.linkelee.server.controller.cvasbackstage;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.TimeRequest;
import com.linkelee.api.request.cvasbackstage.GjRequest;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.ProbeResponse;
import com.linkelee.api.service.cvasbackstage.GjxwService;
import com.linkelee.api.util.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/gjxw")
public class GjxwController {

    @Autowired
    private GjxwService gjxwService;

    //查询探针编号
    @PostMapping("/getProbe")
    public JsonResult getProbe(){
        List<ProbeResponse> probeList = gjxwService.getProbe();
        return JsonResult.ok().put( "probe", probeList );
    }

    //总体态势
    @PostMapping("/ztts")
    public JsonResult getAttackList(@RequestBody GjRequest gjRequest){
        TimeRequest timeRequest = new TimeRequest();
        timeRequest.setStartTime(DateUtils.stringToDate(gjRequest.getStartTime(), "yyyy-MM-dd"));
        timeRequest.setEndTime(DateUtils.stringToDate(gjRequest.getEndTime(), "yyyy-MM-dd"));
//        //威胁List
//        Page<GetServerMapAllResponse> threatList = gjxwService.getThreatListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//        //ftpList
//        Page<GetServerMapAllResponse> ftpList = gjxwService.getFtpListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//        //httpList
//        Page<GetServerMapAllResponse> httpList = gjxwService.getHttpListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//        //dnsList
//        Page<GetServerMapAllResponse> dnsList = gjxwService.getDnsListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//        //icmpList
//        Page<GetServerMapAllResponse> icmpList = gjxwService.getIcmpListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//        //smtpList
//        Page<GetServerMapAllResponse> smtpList = gjxwService.getSmtpListTZ(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest, gjRequest);
//
//        List<Page<GetServerMapAllResponse>> arrayList = new ArrayList<>();
//        arrayList.add(threatList);
//        arrayList.add(ftpList);
//        arrayList.add(httpList);
//        arrayList.add(dnsList);
//        arrayList.add(icmpList);
//        arrayList.add(smtpList);
//        return JsonResult.ok().put("data" , arrayList);
        //获取攻击List
        Page<GetServerMapAllResponse> gjList = gjxwService.getGJList(new Page<>(gjRequest.getPage(),gjRequest.getLimit()),timeRequest,gjRequest);
        return JsonResult.ok().put("data",gjList);

//       List<GetServerMapAllResponse> fileList = Stream.of(threatList,ftpList,httpList,dnsList,icmpList,smtpList).flatMap(Collection::stream).collect(Collectors.toList());
    }
    //威胁态势
    @PostMapping("/wxts")
    public JsonResult getAttackWXList(@RequestBody GjRequest gjRequest) {
        TimeRequest timeRequest = new TimeRequest();
        timeRequest.setStartTime(DateUtils.stringToDate(gjRequest.getStartTime(), "yyyy-MM-dd"));
        timeRequest.setEndTime(DateUtils.stringToDate(gjRequest.getEndTime(), "yyyy-MM-dd"));

        Page<GetServerMapAllResponse> gjList = gjxwService.getWXGJList(new Page<>(gjRequest.getPage(), gjRequest.getLimit()), timeRequest, gjRequest);
        return JsonResult.ok().put("data", gjList);
    }
}