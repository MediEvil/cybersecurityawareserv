package com.linkelee.server.controller.cvas;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.dns.App01Dnsinfo;
import com.linkelee.api.model.ftp.App01Ftpinfo;
import com.linkelee.api.model.http.App01Httpinfo;
import com.linkelee.api.model.icmp.App01Icmpinfo;
import com.linkelee.api.model.smtp.App01Smtpinfo;
import com.linkelee.api.response.ztts.GetBarChartDataResponse;
import com.linkelee.api.service.dns.IApp01DnsinfoService;
import com.linkelee.api.service.ftp.IApp01FtpinfoService;
import com.linkelee.api.service.http.IApp01HttpinfoService;
import com.linkelee.api.service.icmp.IApp01IcmpinfoService;
import com.linkelee.api.service.smtp.IApp01SmtpinfoService;
import com.linkelee.api.util.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.*;

@RestController
@RequestMapping("/ztts")
public class ZttsController {


    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private IApp01DnsinfoService dnsinfoService;

    @Autowired
    private IApp01FtpinfoService ftpinfoService;

    @Autowired
    private IApp01SmtpinfoService smtpinfoService;

    @Autowired
    private IApp01HttpinfoService httpinfoService;

    @Autowired
    private IApp01IcmpinfoService icmpinfoService;


    /**
     * 总体态势页面--ICMP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/icmp")
    public Map icmp() {
        if (redisUtils.get("getZttsIcmp") == "" || redisUtils.get("getZttsIcmp") == null) {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsIcmpNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsIcmp"));
            return jsonObject;
        }
    }

    /**
     * 总体态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/ftp")
    public Map ftp() {
        if (redisUtils.get("getZttsFtp") == "" || redisUtils.get("getZttsFtp") == null) {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsFtpNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsFtp"));
            return jsonObject;
        }
    }

    /**
     * 总体态势页面--SMTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/smtp")
    public Map smtp() {
        if (redisUtils.get("getZttsSmtp") == null || redisUtils.get("getZttsSmtp") == "") {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsSmtpNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsSmtp"));
            return jsonObject;
        }
    }

    /**
     * 总体态势页面--HTTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/http")
    public Map http() {
        if (redisUtils.get("getZttsHttp") == null || redisUtils.get("getZttsHttp") == "") {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsHttpNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsHttp"));
            return jsonObject;
        }

    }

    /**
     * 总体态势页面--DNS柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/dns")
    public Map dns() {
        if (redisUtils.get("getZttsDns") == null || redisUtils.get("getZttsDns") == "") {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsDnsNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsDns"));
            return jsonObject;
        }
    }

    /**
     * 总体态势页面--威胁事件柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/wxsj")
    public Map wxsj() {
        if (redisUtils.get("getZttsWxsj") == null || redisUtils.get("getZttsWxsj") == "") {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsWxsjNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsWxsj"));
            return jsonObject;
        }
    }


    /**
     * 总体态势页面--柱状图更多按钮方法
     *
     * @return JsonResult
     */
    @PostMapping("/more")
    public Map more() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsMore"));

        return jsonObject;
    }

    /**
     * 总体态势页面--攻击事件飞线图总数据格式（在线版地图接口）
     *
     * @return JsonResult
     */
    @PostMapping("/getAllFlyLatitudeLongitude")
    public JsonResult getALLFlyLatitudeLongitude() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsALLFlyLatitudeLongitude"));
        return JsonResult.ok().put("data", jsonObject);
    }


    /**
     * 总体态势页面--攻击事件飞线图总数据格式（离线版地图接口）
     *
     * @return JsonResult
     */
    @PostMapping("/getAllFlyLatitudeLongitudeLocal")
    public JsonResult getALLFlyLatitudeLongitudeLocal() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getZttsALLFlyLatitudeLongitudeLocal"));
        return JsonResult.ok().put("data", jsonObject);
    }

    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/getServer")
    public Map getServer() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("serverTypeList"));

        return jsonObject;
    }
//-------------------------------------------------------新接口---------------------------------------------------------
    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/dnsChart")
    public JsonResult dnsChart() {
        List<GetBarChartDataResponse> response = dnsinfoService.getDnsBarChartData();
        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
    }

    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/smtpChart")
    public JsonResult smtpChart() {
        List<GetBarChartDataResponse> response = smtpinfoService.getSmtpBarChartData();
        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
    }

    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/httpChart")
    public JsonResult httpChart() {
        List<GetBarChartDataResponse> response = httpinfoService.getHttpBarChartData();
        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
    }


    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/ftpChart")
    public JsonResult ftpChart() {
        List<GetBarChartDataResponse> response = ftpinfoService.getFtpBarChartData();
        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
    }

    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    @PostMapping("/icmpChart")
    public JsonResult icmpChart() {
        List<GetBarChartDataResponse> response = icmpinfoService.getICMPBarChartData();
        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
    }

//    /**
//     * 获取所有协议类型
//     *
//     * @return JsonResult
//     */
//    @PostMapping("/threatChart")
//    public JsonResult threatChart() {
//
//        List<App01Dnsinfo> dnsList = dnsinfoService.getDnsList();
//        List<App01Httpinfo> httpList = httpinfoService.getHttpList();
//        List<App01Icmpinfo> icmpList = icmpinfoService.getIcmpList();
//        List<App01Ftpinfo> ftpList = ftpinfoService.getFtpList();
//        List<App01Smtpinfo> smtpList = smtpinfoService.getSmtpList();
//
//       // 合并后的总列表
//        List<App01Dnsinfo> mergedList = new ArrayList<>();
//        mergedList.addAll(dnsList);
//        mergedList.addAll(httpList);
//        mergedList.addAll(icmpList);
//        mergedList.addAll(ftpList);
//        mergedList.addAll(smtpList);
//        return response == null ? JsonResult.error() : JsonResult.ok().put("data", response);
//    }




}
