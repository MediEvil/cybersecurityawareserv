package com.linkelee.server.task;

import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.*;
import com.linkelee.api.response.cvas.*;
import com.linkelee.api.service.cvas.MapLonLatService;
import com.linkelee.api.service.cvas.WxtsService;
import com.linkelee.api.service.cvas.ZttsService;
import com.linkelee.api.util.RedisUtils;
import com.linkelee.server.config.ApplicationContextUtil;
import com.linkelee.server.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WxtsDataUtils {


    /**
     * 威胁态势页面--ICMP柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsICMP() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<MoreResponse> getWxtsICMP = wxtsService.getICMPList();
        //存储到redis
        redisUtils.delete("getWxtsICMP");
        redisUtils.set("getWxtsICMP", JsonResult.ok().put("icmpData", getWxtsICMP));
    }

    /**
     * 威胁态势页面--HTTP柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsHTTP() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<MoreResponse> getWxtsHTTP = wxtsService.getHTTPList();
        redisUtils.delete("getWxtsHTTP");
        redisUtils.set("getWxtsHTTP", JsonResult.ok().put("httpData", getWxtsHTTP));
    }

    /**
     * 威胁态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsFTP() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<MoreResponse> getWxtsFTP = wxtsService.getFTPList();
        redisUtils.delete("getWxtsFTP");
        redisUtils.set("getWxtsFTP", JsonResult.ok().put("ftpData", getWxtsFTP));
    }

    /**
     * 威胁态势页面--SMTP柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsSMTP() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<MoreResponse> getWxtsSMTP = wxtsService.getSMTPList();
        redisUtils.delete("getWxtsSMTP");
        redisUtils.set("getWxtsSMTP", JsonResult.ok().put("smtpData", getWxtsSMTP));
    }

    /**
     * 威胁态势页面--DNS柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsDNS() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<MoreResponse> getWxtsDNS = wxtsService.getDNSList();
        redisUtils.delete("getWxtsDNS");
        redisUtils.set("getWxtsDNS", JsonResult.ok().put("dnsData", getWxtsDNS));
    }

    /**
     * 威胁态势页面--威胁事件柱状图数据
     *
     * @return JsonResult
     */
    public void getWxtsWXSJ() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<WXSJ> getWxtsWXSJ = wxtsService.getWXSJList();
        if (getWxtsWXSJ == null || getWxtsWXSJ.size() == 0) {
            getWxtsWXSJ.add(new WXSJ("低", 0));
            getWxtsWXSJ.add(new WXSJ("中", 0));
            getWxtsWXSJ.add(new WXSJ("高", 0));
            redisUtils.set("getWxtsWXSJNull", JsonResult.ok().put("wxsjData", getWxtsWXSJ));
        } else {
            redisUtils.delete("getWxtsWXSJ");
            redisUtils.set("getWxtsWXSJ", JsonResult.ok().put("wxsjData", getWxtsWXSJ));
        }
    }

    /**
     * 威胁态势页面--柱状图更多按钮方法
     *
     * @return JsonResult
     */
    public void getWxtsMore() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<WxtsMore> getWxtsMore = wxtsService.getMore();
        redisUtils.delete("getWxtsMore");
        redisUtils.set("getWxtsMore", JsonResult.ok().put("data", getWxtsMore));
    }


    /**
     * 威胁态势页面--icmp威胁事件
     *
     * @return JsonResult
     */
    public void wxsjIcmpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> wxsjIcmpDetail = wxtsService.wxsjIcmpDetail();
        redisUtils.delete("wxsjIcmpDetail");
        redisUtils.set("wxsjIcmpDetail", JsonResult.ok().put("data", wxsjIcmpDetail));
    }

    /**
     * 威胁态势页面--icmp主动跨境
     *
     * @return JsonResult
     */
    public void zdgjIcmpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> zdgjIcmpDetail = wxtsService.zdgjIcmpDetail();
        redisUtils.delete("zdgjIcmpDetail");
        redisUtils.set("zdgjIcmpDetail", JsonResult.ok().put("data", zdgjIcmpDetail));
    }


    /**
     * 威胁态势页面--icmp境外内连
     *
     * @return JsonResult
     */
    public void jwnlIcmpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> jwnlIcmpDetail = wxtsService.jwnlIcmpDetail();
        redisUtils.delete("jwnlIcmpDetail");
        redisUtils.set("jwnlIcmpDetail", JsonResult.ok().put("data", jwnlIcmpDetail));
    }


    /**
     * 威胁态势页面--ftp威胁事件
     *
     * @return JsonResult
     */
    public void wxsjFtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> wxsjFtpDetail = wxtsService.wxsjFtpDetail();
        redisUtils.delete("wxsjFtpDetail");
        redisUtils.set("wxsjFtpDetail", JsonResult.ok().put("data", wxsjFtpDetail));
    }

    /**
     * 威胁态势页面--ftp主动跨境
     *
     * @return JsonResult
     */
    public void zdgjFtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> zdgjFtpDetail = wxtsService.zdgjFtpDetail();
        redisUtils.delete("zdgjFtpDetail");
        redisUtils.set("zdgjFtpDetail", JsonResult.ok().put("data", zdgjFtpDetail));
    }


    /**
     * 威胁态势页面--ftp境外内连
     *
     * @return JsonResult
     */
    public void jwnlFtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> jwnlFtpDetail = wxtsService.jwnlFtpDetail();
        redisUtils.delete("jwnlFtpDetail");
        redisUtils.set("jwnlFtpDetail", JsonResult.ok().put("data", jwnlFtpDetail));
    }

    /**
     * 威胁态势页面--smtp威胁事件
     *
     * @return JsonResult
     */
    public void wxsjSmtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> wxsjSmtpDetail = wxtsService.wxsjSmtpDetail();
        redisUtils.delete("wxsjSmtpDetail");
        redisUtils.set("wxsjSmtpDetail", JsonResult.ok().put("data", wxsjSmtpDetail));
    }

    /**
     * 威胁态势页面--smtp主动跨境
     *
     * @return JsonResult
     */
    public void zdgjSmtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> zdgjSmtpDetail = wxtsService.zdgjSmtpDetail();
        redisUtils.delete("zdgjSmtpDetail");
        redisUtils.set("zdgjSmtpDetail", JsonResult.ok().put("data", zdgjSmtpDetail));
    }


    /**
     * 威胁态势页面--smtp境外内连
     *
     * @return JsonResult
     */
    public void jwnlSmtpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> jwnlSmtpDetail = wxtsService.jwnlSmtpDetail();
        redisUtils.delete("jwnlSmtpDetail");
        redisUtils.set("jwnlSmtpDetail", JsonResult.ok().put("data", jwnlSmtpDetail));
    }


    /**
     * 威胁态势页面--http威胁事件
     *
     * @return JsonResult
     */
    public void wxsjHttpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> wxsjHttpDetail = wxtsService.wxsjHttpDetail();
        redisUtils.delete("wxsjHttpDetail");
        redisUtils.set("wxsjHttpDetail", JsonResult.ok().put("data", wxsjHttpDetail));
    }

    /**
     * 威胁态势页面--http主动跨境
     *
     * @return JsonResult
     */
    public void zdgjHttpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> zdgjHttpDetail = wxtsService.zdgjHttpDetail();
        redisUtils.delete("zdgjHttpDetail");
        redisUtils.set("zdgjHttpDetail", JsonResult.ok().put("data", zdgjHttpDetail));
    }


    /**
     * 威胁态势页面--http境外内连
     *
     * @return JsonResult
     */
    public void jwnlHttpDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> jwnlHttpDetail = wxtsService.jwnlHttpDetail();
        redisUtils.delete("jwnlHttpDetail");
        redisUtils.set("jwnlHttpDetail", JsonResult.ok().put("data", jwnlHttpDetail));
    }


    /**
     * 威胁态势页面--dns威胁事件
     *
     * @return JsonResult
     */
    public void wxsjDnsDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> wxsjDnsDetail = wxtsService.wxsjDnsDetail();
        redisUtils.delete("wxsjDnsDetail");
        redisUtils.set("wxsjDnsDetail", JsonResult.ok().put("data", wxsjDnsDetail));
    }

    /**
     * 威胁态势页面--dns主动跨境
     *
     * @return JsonResult
     */
    public void zdgjDnsDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> zdgjDnsDetail = wxtsService.zdgjDnsDetail();
        redisUtils.delete("zdgjDnsDetail");
        redisUtils.set("zdgjDnsDetail", JsonResult.ok().put("data", zdgjDnsDetail));
    }


    /**
     * 威胁态势页面--dns境外内连
     *
     * @return JsonResult
     */
    public void jwnlDnsDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> jwnlDnsDetail = wxtsService.jwnlDnsDetail();
        redisUtils.delete("jwnlDnsDetail");
        redisUtils.set("jwnlDnsDetail", JsonResult.ok().put("data", jwnlDnsDetail));
    }

    /**
     * 威胁态势页面--dns非标协议
     *
     * @return JsonResult
     */
    public void fbxyDnsDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> fbxyDnsDetail = wxtsService.fbxyDnsDetail();
        redisUtils.delete("fbxyDnsDetail");
        redisUtils.set("fbxyDnsDetail", JsonResult.ok().put("data", fbxyDnsDetail));
    }


    /**
     * 威胁态势页面--dns跨境泄露
     *
     * @return JsonResult
     */
    public void kjxlDnsDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> kjxlDnsDetail = wxtsService.kjxlDnsDetail();
        redisUtils.delete("kjxlDnsDetail");
        redisUtils.set("kjxlDnsDetail", JsonResult.ok().put("data", kjxlDnsDetail));
    }


    /**
     * 威胁态势页面--威胁事件--低
     *
     * @return JsonResult
     */
    public void tharetDiDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> tharetDiDetail = wxtsService.tharetDiDetail();
        redisUtils.delete("tharetDiDetail");
        redisUtils.set("tharetDiDetail", JsonResult.ok().put("data", tharetDiDetail));
    }

    /**
     * 威胁态势页面--威胁事件--中
     *
     * @return JsonResult
     */
    public void tharetZhongDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> tharetZhongDetail = wxtsService.tharetZhongDetail();
        redisUtils.delete("tharetZhongDetail");
        redisUtils.set("tharetZhongDetail", JsonResult.ok().put("data", tharetZhongDetail));
    }

    /**
     * 威胁态势页面--威胁事件--高
     *
     * @return JsonResult
     */
    public void tharetGaoDetail() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<HistogramDetailResponse> tharetGaoDetail = wxtsService.tharetGaoDetail();
        redisUtils.delete("tharetGaoDetail");
        redisUtils.set("tharetGaoDetail", JsonResult.ok().put("data", tharetGaoDetail));
    }

    /**
     * 威胁态势页面--攻击事件飞线图总数据格式（在线版地图接口）
     *
     * @return JsonResult
     */
    public void getALLFlyLatitudeLongitude() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        MapLonLatService mapLonLatService = (MapLonLatService) ApplicationContextUtil.getBean("MapLonLatService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        MapLonlat mapLonlat = mapLonLatService.getMapLonLatList().get(0);
        //威胁时间map
        List<GetServerMapAllResponse> threatMapList = wxtsService.getThreatMap();
        //获取威胁事件经纬度坐标
        List<GetCityLinLatResponse> threatLinLatList = new ArrayList<>();
        if (threatMapList != null && threatMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : threatMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                threatLinLatList.add(getCityLinLatResponse);
            }
        }
        //ftpMapList
        List<GetServerMapAllResponse> ftpMapList = wxtsService.getFtpMap();
        //获取ftp经纬度坐标
        List<GetCityLinLatResponse> ftpLinLatList = new ArrayList<>();
        if (ftpMapList != null && ftpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : ftpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                ftpLinLatList.add(getCityLinLatResponse);
            }
        }
        //httpMapList
        List<GetServerMapAllResponse> httpMapList = wxtsService.getHttpMap();
        //获取http经纬度坐标
        List<GetCityLinLatResponse> httpLinLatList = new ArrayList<>();
        if (httpMapList != null && httpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : httpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                httpLinLatList.add(getCityLinLatResponse);
            }
        }
        //dnsMapList
        List<GetServerMapAllResponse> dnsMapList = wxtsService.getDnsMap();
        //获取dns经纬度坐标
        List<GetCityLinLatResponse> dnsLinLatList = new ArrayList<>();
        if (dnsMapList != null && dnsMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : dnsMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                dnsLinLatList.add(getCityLinLatResponse);
            }
        }
        //icmpMapList
        List<GetServerMapAllResponse> icmpMapList = wxtsService.getIcmpMap();
        //获取imcp经纬度坐标
        List<GetCityLinLatResponse> imcpLinLatList = new ArrayList<>();
        if (icmpMapList != null && icmpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : icmpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                imcpLinLatList.add(getCityLinLatResponse);
            }
        }
        //smtpMap
        List<GetServerMapAllResponse> smtpMapList = wxtsService.getSmtpMap();
        //获取smtp经纬度坐标
        List<GetCityLinLatResponse> smtpLinLatList = new ArrayList<>();
        if (smtpMapList != null && smtpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : smtpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                getCityLinLatResponse.setValue(new String[]{getMapLaLoResponse.getDstLongitude(), getMapLaLoResponse.getDstLatitude()});
                smtpLinLatList.add(getCityLinLatResponse);
            }
        }

        Map<String, List<GetServerMapAllResponse>> Map = new HashMap<>();
        Map.put("dnsList", dnsMapList);
        Map.put("ftpList", ftpMapList);
        Map.put("httpList", httpMapList);
        Map.put("icmpList", icmpMapList);
        Map.put("smtpList", smtpMapList);
        Map.put("威胁事件List", threatMapList);


        //获取所有信息
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("mapList", Map);
        dataMap.put("ftpLonLat", ftpLinLatList);
        dataMap.put("httpLonLat", httpLinLatList);
        dataMap.put("威胁事件LonLat", threatLinLatList);
        dataMap.put("dnsLonLat", dnsLinLatList);
        dataMap.put("smtpLonLat", smtpLinLatList);
        dataMap.put("icmpLonLat", imcpLinLatList);
        redisUtils.delete("getWxtsALLFlyLatitudeLongitude");
        redisUtils.set("getWxtsALLFlyLatitudeLongitude", dataMap);
    }


    /**
     * 威胁态势页面--攻击事件飞线图总数据格式（离线版地图接口）
     *
     * @return JsonResult
     */
    public void getALLFlyLatitudeLongitudeLocal() {
        WxtsService wxtsService = (WxtsService) ApplicationContextUtil.getBean("WxtsService");
        MapLonLatService mapLonLatService = (MapLonLatService) ApplicationContextUtil.getBean("MapLonLatService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);

        MapLonlat mapLonlat = mapLonLatService.getMapLonLatList().get(0);
        //威胁map:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> threatMapList = wxtsService.getThreatMap();
        List<GetCityLinLatResponse> threatLinLatList = new ArrayList<>();
        if (threatMapList != null && threatMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : threatMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                threatLinLatList.add(getCityLinLatResponse);
            }
        }

        //ftpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> ftpMapList = wxtsService.getFtpMap();
        List<GetCityLinLatResponse> ftpLinLatList = new ArrayList<>();
        if (ftpMapList != null && ftpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : ftpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                ftpLinLatList.add(getCityLinLatResponse);
            }
        }
        //httpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> httpMapList = wxtsService.getHttpMap();
        List<GetCityLinLatResponse> httpLinLatList = new ArrayList<>();
        if (httpMapList != null && httpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : httpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                httpLinLatList.add(getCityLinLatResponse);
            }
        }
        //dnsMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> dnsMapList = wxtsService.getDnsMap();
        List<GetCityLinLatResponse> dnsLinLatList = new ArrayList<>();
        if (dnsMapList != null && dnsMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : dnsMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                dnsLinLatList.add(getCityLinLatResponse);
            }
        }
        //icmpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> icmpMapList = wxtsService.getIcmpMap();
        List<GetCityLinLatResponse> imcpLinLatList = new ArrayList<>();
        if (icmpMapList != null && icmpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : icmpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                imcpLinLatList.add(getCityLinLatResponse);
            }
        }
        //smtpMap:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> smtpMapList = wxtsService.getSmtpMap();
        List<GetCityLinLatResponse> smtpLinLatList = new ArrayList<>();
        if (smtpMapList != null && smtpMapList.size() != 0) {
            for (GetServerMapAllResponse getMapLaLoResponse : smtpMapList) {
                GetCityLinLatResponse getCityLinLatResponse = new GetCityLinLatResponse();
                if (getMapLaLoResponse.getSrcCountry() == null || getMapLaLoResponse.getSrcCountry() == "") {
                    getMapLaLoResponse.setSrcCountry("中国");
                }
                if (getMapLaLoResponse.getSrcRegion() == null || getMapLaLoResponse.getSrcRegion() == "") {
                    getMapLaLoResponse.setSrcRegion(mapLonlat.getProvince());
                }
                if (getMapLaLoResponse.getSrcCity() == null || getMapLaLoResponse.getSrcCity() == "") {
                    getMapLaLoResponse.setSrcCity(mapLonlat.getCity());
                }
                if (getMapLaLoResponse.getSrcLatitude() == null || getMapLaLoResponse.getSrcLatitude() == "" || getMapLaLoResponse.getSrcLongitude() == null || getMapLaLoResponse.getSrcLongitude() == "") {
                    getMapLaLoResponse.setSrcLatitude(mapLonlat.getLatitude());
                    getMapLaLoResponse.setSrcLongitude(mapLonlat.getLongitude());
                }
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                smtpLinLatList.add(getCityLinLatResponse);
            }
        }

        //若返回的经度大于-30，则-180返回，否则+180返回(源目标全部处理)
        dnsMapList = ListUtil.longitudeSrcDstList(dnsMapList);
        ftpMapList = ListUtil.longitudeSrcDstList(ftpMapList);
        httpMapList = ListUtil.longitudeSrcDstList(httpMapList);
        icmpMapList = ListUtil.longitudeSrcDstList(icmpMapList);
        smtpMapList = ListUtil.longitudeSrcDstList(smtpMapList);
        threatMapList = ListUtil.longitudeSrcDstList(threatMapList);


        Map<String, List<GetServerMapAllResponse>> Map = new HashMap<>();
        Map.put("dnsList", dnsMapList);
        Map.put("ftpList", ftpMapList);
        Map.put("httpList", httpMapList);
        Map.put("icmpList", icmpMapList);
        Map.put("smtpList", smtpMapList);
        Map.put("威胁事件List", threatMapList);

        //获取所有信息
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("mapList", Map);
        dataMap.put("ftpLonLat", ftpLinLatList);
        dataMap.put("httpLonLat", httpLinLatList);
        dataMap.put("威胁事件LonLat", threatLinLatList);
        dataMap.put("dnsLonLat", dnsLinLatList);
        dataMap.put("smtpLonLat", smtpLinLatList);
        dataMap.put("icmpLonLat", imcpLinLatList);
        redisUtils.delete("getWxtsALLFlyLatitudeLongitudeLocal");
        redisUtils.set("getWxtsALLFlyLatitudeLongitudeLocal", dataMap);
    }


}
