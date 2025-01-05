package com.linkelee.server.task;

import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.MapLonlat;
import com.linkelee.api.model.cvas.More;
import com.linkelee.api.model.cvas.ServerType;
import com.linkelee.api.response.cvas.GetCityLinLatResponse;
import com.linkelee.api.response.cvas.GetServerMapAllResponse;
import com.linkelee.api.response.cvas.ZttsCommResponse;
import com.linkelee.api.service.cvas.MapLonLatService;
import com.linkelee.api.service.cvas.ServerService;
import com.linkelee.api.service.cvas.ZttsService;
import com.linkelee.api.util.RedisUtils;
import com.linkelee.server.config.ApplicationContextUtil;
import com.linkelee.server.utils.ListUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZttsDataUtils {


    /**
     * 总体态势页面--ICMP柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsIcmp() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsIcmp = zttsService.getIcmpInfo();
        if (getZttsIcmp == null || getZttsIcmp.size() == 0) {
            getZttsIcmp.add(new ZttsCommResponse("美国", 0));
            getZttsIcmp.add(new ZttsCommResponse("英国", 0));
            getZttsIcmp.add(new ZttsCommResponse("加拿大", 0));
            getZttsIcmp.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsIcmp.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsIcmpNull", JsonResult.ok().put("icmpData", getZttsIcmp));
        } else {
            redisUtils.delete("getZttsIcmp");
            redisUtils.set("getZttsIcmp", JsonResult.ok().put("icmpData", getZttsIcmp));
        }
    }

    /**
     * 总体态势页面--FTP柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsFtp() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsFtp = zttsService.getFtpInfo();
        if (getZttsFtp == null || getZttsFtp.size() == 0) {
            getZttsFtp.add(new ZttsCommResponse("美国", 0));
            getZttsFtp.add(new ZttsCommResponse("英国", 0));
            getZttsFtp.add(new ZttsCommResponse("加拿大", 0));
            getZttsFtp.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsFtp.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsFtpNull", JsonResult.ok().put("ftpData", getZttsFtp));
        } else {
            redisUtils.delete("getZttsFtp");
            redisUtils.set("getZttsFtp", JsonResult.ok().put("ftpData", getZttsFtp));
        }
    }

    /**
     * 总体态势页面--SMTP柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsSmtp() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsSmtp = zttsService.getSmtpInfo();
        if (getZttsSmtp == null || getZttsSmtp.size() == 0) {
            getZttsSmtp.add(new ZttsCommResponse("美国", 0));
            getZttsSmtp.add(new ZttsCommResponse("英国", 0));
            getZttsSmtp.add(new ZttsCommResponse("加拿大", 0));
            getZttsSmtp.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsSmtp.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsSmtpNull", JsonResult.ok().put("smtpData", getZttsSmtp));
        } else {
            redisUtils.delete("getZttsSmtp");
            redisUtils.set("getZttsSmtp", JsonResult.ok().put("smtpData", getZttsSmtp));
        }
    }

    /**
     * 总体态势页面--HTTP柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsHttp() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsHttp = zttsService.getHttpInfo();
        if (getZttsHttp == null || getZttsHttp.size() == 0) {
            getZttsHttp.add(new ZttsCommResponse("美国", 0));
            getZttsHttp.add(new ZttsCommResponse("英国", 0));
            getZttsHttp.add(new ZttsCommResponse("加拿大", 0));
            getZttsHttp.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsHttp.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsHttpNull", JsonResult.ok().put("httpData", getZttsHttp));
        } else {
            redisUtils.delete("getZttsHttp");
            redisUtils.set("getZttsHttp", JsonResult.ok().put("httpData", getZttsHttp));
        }
    }

    /**
     * 总体态势页面--DNS柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsDns() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsDns = zttsService.getDnsInfo();
        if (getZttsDns == null || getZttsDns.size() == 0) {
            getZttsDns.add(new ZttsCommResponse("美国", 0));
            getZttsDns.add(new ZttsCommResponse("英国", 0));
            getZttsDns.add(new ZttsCommResponse("加拿大", 0));
            getZttsDns.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsDns.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsDnsNull", JsonResult.ok().put("dnsData", getZttsDns));
        } else {
            redisUtils.delete("getZttsDns");
            redisUtils.set("getZttsDns", JsonResult.ok().put("dnsData", getZttsDns));
        }
    }

    /**
     * 总体态势页面--威胁事件柱状图数据
     *
     * @return JsonResult
     */
    public void getZttsWxsj() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ZttsCommResponse> getZttsWxsj = zttsService.wxsjList();
        if (getZttsWxsj == null || getZttsWxsj.size() == 0) {
            getZttsWxsj.add(new ZttsCommResponse("美国", 0));
            getZttsWxsj.add(new ZttsCommResponse("英国", 0));
            getZttsWxsj.add(new ZttsCommResponse("加拿大", 0));
            getZttsWxsj.add(new ZttsCommResponse("澳大利亚", 0));
            getZttsWxsj.add(new ZttsCommResponse("新西兰", 0));
            redisUtils.set("getZttsWxsjNull", JsonResult.ok().put("data", getZttsWxsj));
        } else {
            redisUtils.delete("getZttsWxsj");
            redisUtils.set("getZttsWxsj", JsonResult.ok().put("data", getZttsWxsj));
        }
    }

    /**
     * 总体态势页面--攻击事件飞线图总数据格式（在线版地图接口）
     *
     * @return JsonResult
     */
    public void getALLFlyLatitudeLongitude() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        MapLonLatService mapLonLatService = (MapLonLatService) ApplicationContextUtil.getBean("MapLonLatService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);

        //获取系统设置服务器当前地址经纬度
        MapLonlat mapLonlat = mapLonLatService.getMapLonLatList().get(0);

        //威胁map
        List<GetServerMapAllResponse> threatMapList = zttsService.getThreatMap();

        //threat:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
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

        //ftpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> ftpMapList = zttsService.getFtpMap();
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

        //httpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> httpMapList = zttsService.getHttpMap();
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

        //dnsMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> dnsMapList = zttsService.getDnsMap();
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

        //icmpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> icmpMapList = zttsService.getIcmpMap();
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

        //smtpMap:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> smtpMapList = zttsService.getSmtpMap();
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

        //封装所有攻击协议飞行线路
        Map<String, List<GetServerMapAllResponse>> Map = new HashMap<>();
        Map.put("dnsList", dnsMapList);
        Map.put("ftpList", ftpMapList);
        Map.put("httpList", httpMapList);
        Map.put("icmpList", icmpMapList);
        Map.put("smtpList", smtpMapList);
        Map.put("威胁事件List", threatMapList);


        //封装最终数据map给前端
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("mapList", Map);
        dataMap.put("ftpLonLat", ftpLinLatList);
        dataMap.put("httpLonLat", httpLinLatList);
        dataMap.put("威胁事件LonLat", threatLinLatList);
        dataMap.put("dnsLonLat", dnsLinLatList);
        dataMap.put("smtpLonLat", smtpLinLatList);
        dataMap.put("icmpLonLat", imcpLinLatList);

        //存储到redis
        redisUtils.delete("getZttsALLFlyLatitudeLongitude");
        redisUtils.set("getZttsALLFlyLatitudeLongitude", dataMap);
    }

    /**
     * 总体态势页面--攻击事件飞线图总数据格式（离线版地图接口）
     *
     * @return JsonResult
     */
    public void getALLFlyLatitudeLongitudeLocal() {
        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        MapLonLatService mapLonLatService = (MapLonLatService) ApplicationContextUtil.getBean("MapLonLatService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        //获取系统设置服务器当前地址经纬度
        MapLonlat mapLonlat = mapLonLatService.getMapLonLatList().get(0);

        //威胁map:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> threatMapList = zttsService.getThreatMap();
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
                //对源地区以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                threatLinLatList.add(getCityLinLatResponse);
            }
        }
        //ftpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> ftpMapList = zttsService.getFtpMap();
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
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                ftpLinLatList.add(getCityLinLatResponse);
            }
        }
        //httpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> httpMapList = zttsService.getHttpMap();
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
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                httpLinLatList.add(getCityLinLatResponse);
            }
        }
        //dnsMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> dnsMapList = zttsService.getDnsMap();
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
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                dnsLinLatList.add(getCityLinLatResponse);
            }
        }
        //icmpMapList:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> icmpMapList = zttsService.getIcmpMap();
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
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
                imcpLinLatList.add(getCityLinLatResponse);
            }
        }
        //smtpMap:如果取到的数据源地址经纬度都为空，那么赋值系统设置的地区和经纬度
        List<GetServerMapAllResponse> smtpMapList = zttsService.getSmtpMap();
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
                //对源以及目标经度进行处理（若返回的经度大于-30，则-180返回，否则+180返回）
                getCityLinLatResponse.setValue(new String[]{ListUtil.longitude(getMapLaLoResponse.getDstLongitude()), getMapLaLoResponse.getDstLatitude()});
                getCityLinLatResponse.setName(getMapLaLoResponse.getDstCity().trim());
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

        //封装所有飞行线路map
        Map<String, List<GetServerMapAllResponse>> Map = new HashMap<>();
        Map.put("dnsList", dnsMapList);
        Map.put("ftpList", ftpMapList);
        Map.put("httpList", httpMapList);
        Map.put("icmpList", icmpMapList);
        Map.put("smtpList", smtpMapList);
        Map.put("威胁事件List", threatMapList);


        //封装最终map给前端
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("mapList", Map);
        dataMap.put("ftpLonLat", ftpLinLatList);
        dataMap.put("httpLonLat", httpLinLatList);
        dataMap.put("威胁事件LonLat", threatLinLatList);
        dataMap.put("dnsLonLat", dnsLinLatList);
        dataMap.put("smtpLonLat", smtpLinLatList);
        dataMap.put("icmpLonLat", imcpLinLatList);
        redisUtils.delete("getZttsALLFlyLatitudeLongitudeLocal");
        redisUtils.set("getZttsALLFlyLatitudeLongitudeLocal", dataMap);
    }

    /**
     * 获取所有协议类型
     *
     * @return JsonResult
     */
    public void getServer() {
        ServerService serverService = (ServerService) ApplicationContextUtil.getBean("ServerService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<ServerType> serverTypeList = serverService.getServer();
        redisUtils.delete("serverTypeList");
        redisUtils.set("serverTypeList", JsonResult.ok().put("data", serverTypeList));
    }

    /**
     * 总体态势页面--柱状图区域显示更多
     *
     * @return JsonResult
     */
    public void more() {

        ZttsService zttsService = (ZttsService) ApplicationContextUtil.getBean("ZttsService");
        RedisUtils redisUtils = ApplicationContextUtil.getBean(RedisUtils.class);
        List<More> getMore = zttsService.getMore();
        redisUtils.delete("getZttsMore");
        redisUtils.set("getZttsMore", JsonResult.ok().put("data", getMore));
    }


}
