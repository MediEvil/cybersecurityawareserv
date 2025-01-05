package com.linkelee.server.controller.cvas;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.cvas.HistogramDetailRequest;
import com.linkelee.api.util.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/wxtsNoToken")
public class WxtsNoTokenController {

    @Autowired
    private RedisUtils redisUtils;

    /**
     * 威胁态势页面--ICMP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/icmp")
    public Map ICMP() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsICMP"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--HTTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/http")
    public Map HTTP() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsHTTP"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/ftp")
    public Map FTP() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsFTP"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--SMTP柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/smtp")
    public Map SMTP() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsSMTP"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--DNS柱状图数据
     *
     * @return JsonResult
     */
    @PostMapping("/dns")
    public Map DNS() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsDNS"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--威胁事件柱状图数据
     *
     * @return JsonResultgetWxsjWXSJ
     */
    @PostMapping("/wxsj")
    public Map WXSJ() {
        if (redisUtils.get("getWxtsWXSJ") == null || redisUtils.get("getWxtsWXSJ") == "") {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsWXSJNull"));
            return jsonObject;
        } else {
            JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsWXSJ"));
            return jsonObject;
        }
    }


    /**
     * 威胁态势页面--柱状图更多按钮方法
     *
     * @return JsonResult
     */
    @PostMapping("/more")
    public Map more() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsMore"));

        return jsonObject;
    }

    /**
     * 威胁态势页面--攻击事件飞线图总数据格式（在线版地图接口）
     *
     * @return JsonResult
     */
    @PostMapping("/getAllFlyLatitudeLongitude")
    public Map getALLFlyLatitudeLongitude() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsALLFlyLatitudeLongitude"));

        return JsonResult.ok().put("data", jsonObject);
    }

    /**
     * 威胁态势页面--攻击事件飞线图总数据格式（离线版地图接口）
     *
     * @return JsonResult
     */
    @PostMapping("/getAllFlyLatitudeLongitudeLocal")
    public Map getALLFlyLatitudeLongitudeLocal() {
        JSONObject jsonObject = (JSONObject) JSON.parse(redisUtils.get("getWxtsALLFlyLatitudeLongitudeLocal"));

        return JsonResult.ok().put("data", jsonObject);
    }

    /**
     * 威胁态势页面--柱状图详情
     *
     * @return JsonResult
     */
    @PostMapping("/histogramDetail")
    public Map histogramDetail(@RequestBody HistogramDetailRequest histogramDetailRequest) {
        if (histogramDetailRequest == null) {
            return JsonResult.error("参数不能为空");
        }
        JSONObject jsonObject = new JSONObject();
        if ("ICMP".equals(histogramDetailRequest.getHistogram())) {
            if ("威胁事件".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("wxsjIcmpDetail"));
            }
            if ("主动跨境".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("zdgjIcmpDetail"));
            }
            if ("境外内连".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("jwnlIcmpDetail"));
            }
        }

        if ("FTP".equals(histogramDetailRequest.getHistogram())) {
            if ("威胁事件".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("wxsjFtpDetail"));
            }
            if ("主动跨境".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("zdgjFtpDetail"));
            }
            if ("境外内连".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("jwnlFtpDetail"));
            }
        }

        if ("SMTP".equals(histogramDetailRequest.getHistogram())) {
            if ("威胁事件".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("wxsjSmtpDetail"));
            }
            if ("主动跨境".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("zdgjSmtpDetail"));
            }
            if ("境外内连".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("jwnlSmtpDetail"));
            }
        }

        if ("HTTP".equals(histogramDetailRequest.getHistogram())) {
            if ("威胁事件".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("wxsjHttpDetail"));
            }
            if ("主动跨境".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("zdgjHttpDetail"));
            }
            if ("境外内连".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("jwnlHttpDetail"));
            }
        }

        if ("DNS".equals(histogramDetailRequest.getHistogram())) {
            if ("威胁事件".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("wxsjDnsDetail"));
            }
            if ("主动跨境".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("zdgjDnsDetail"));
            }
            if ("境外内连".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("jwnlDnsDetail"));
            }
            if ("非标协议".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("fbxyDnsDetail"));
            }
            if ("跨境泄露".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("kjxlDnsDetail"));
            }
        }


        if ("WXSJ".equals(histogramDetailRequest.getHistogram())) {
            if ("低".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("tharetDiDetail"));
            }
            if ("中".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("tharetZhongDetail"));
            }
            if ("高".equals(histogramDetailRequest.getHistogramType())) {
                jsonObject = (JSONObject) JSON.parse(redisUtils.get("tharetGaoDetail"));
            }
        }
        return jsonObject;
    }
}
