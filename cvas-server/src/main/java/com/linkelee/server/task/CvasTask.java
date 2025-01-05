package com.linkelee.server.task;

import com.linkelee.biz.archiver.ArchiveExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class CvasTask {

    @Autowired
    private ArchiveExecutor archiveExecutor;
    /**
     * 每30分钟执行一次添加缓存中
     */
    @Scheduled(cron = "0 */30 * * * ?")
    private void zz_data() {
        ZttsDataUtils zttsDataUtils = new ZttsDataUtils();
        //总体态势页面--ICMP柱状图数据
        zttsDataUtils.getZttsIcmp();
        //总体态势页面--FTP柱状图数据
        zttsDataUtils.getZttsFtp();
        //总体态势页面--SMTP柱状图数据
        zttsDataUtils.getZttsSmtp();
        //总体态势页面--HTTP柱状图数据
        zttsDataUtils.getZttsHttp();
        //总体态势页面--DNS柱状图数据
        zttsDataUtils.getZttsDns();
        //总体态势页面--威胁事件柱状图数据
        zttsDataUtils.getZttsWxsj();
        //总体态势页面--攻击事件飞线图总数据格式（在线版地图接口）
        zttsDataUtils.getALLFlyLatitudeLongitude();
        //总体态势页面--攻击事件飞线图总数据格式（离线版地图接口）
        zttsDataUtils.getALLFlyLatitudeLongitudeLocal();
        //获取所有协议类型
        zttsDataUtils.getServer();
        //总体态势页面--柱状图区域显示更多
        zttsDataUtils.more();

        WxtsDataUtils wxtsDataUtils = new WxtsDataUtils();
        //威胁态势页面--ICMP柱状图数据
        wxtsDataUtils.getWxtsICMP();
        //威胁态势页面--HTTP柱状图数据
        wxtsDataUtils.getWxtsHTTP();
        //威胁态势页面--FTP柱状图数据
        wxtsDataUtils.getWxtsFTP();
        //威胁态势页面--SMTP柱状图数据
        wxtsDataUtils.getWxtsSMTP();
        //威胁态势页面--DNS柱状图数据
        wxtsDataUtils.getWxtsDNS();
        //威胁态势页面--威胁事件柱状图数据
        wxtsDataUtils.getWxtsWXSJ();
        //威胁态势页面--柱状图更多按钮方法
        wxtsDataUtils.getWxtsMore();

        //威胁态势页面--icmp柱状图详情
        wxtsDataUtils.wxsjIcmpDetail();
        wxtsDataUtils.zdgjIcmpDetail();
        wxtsDataUtils.jwnlIcmpDetail();

        //威胁态势页面--ftp柱状图详情
        wxtsDataUtils.wxsjFtpDetail();
        wxtsDataUtils.zdgjFtpDetail();
        wxtsDataUtils.jwnlFtpDetail();

        //威胁态势页面--smtp柱状图详情
        wxtsDataUtils.wxsjSmtpDetail();
        wxtsDataUtils.zdgjSmtpDetail();
        wxtsDataUtils.jwnlSmtpDetail();

        //威胁态势页面--http柱状图详情
        wxtsDataUtils.wxsjHttpDetail();
        wxtsDataUtils.zdgjHttpDetail();
        wxtsDataUtils.jwnlHttpDetail();

        //威胁态势页面--dns柱状图详情
        wxtsDataUtils.wxsjDnsDetail();
        wxtsDataUtils.zdgjDnsDetail();
        wxtsDataUtils.jwnlDnsDetail();
        wxtsDataUtils.fbxyDnsDetail();
        wxtsDataUtils.kjxlDnsDetail();


        //威胁态势页面-- 威胁事件详情
        wxtsDataUtils.tharetDiDetail();
        wxtsDataUtils.tharetZhongDetail();
        wxtsDataUtils.tharetGaoDetail();


        //威胁态势页面--攻击事件飞线图总数据格式（在线版地图接口）
        wxtsDataUtils.getALLFlyLatitudeLongitude();
        //威胁态势页面--攻击事件飞线图总数据格式（离线版地图接口）
        wxtsDataUtils.getALLFlyLatitudeLongitudeLocal();
    }

    /**
     * 每天零点自动备份+创建新表
     */
    @Scheduled(cron = "0 0 0 * * ?")
    private void createTableBck() {
        archiveExecutor.archive();
    }
}
