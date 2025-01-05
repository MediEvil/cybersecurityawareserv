package com.linkelee.server.controller.word;


import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.SCPClient;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.request.word.WordRequest;
import com.linkelee.api.request.word.WordTimeRequset;
import com.linkelee.api.response.word.*;
import com.linkelee.api.service.word.*;
import com.linkelee.api.util.DateUtils;
import com.linkelee.server.controller.base.AbstractController;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/word")
public class WordController extends AbstractController {
    @Autowired
    private JcfwService jcfwService;
    @Autowired
    private TsbgService tsbgService;
    @Autowired
    private WxtsKjService wxtsKjService;
    @Autowired
    private WxtsNlService wxtsNlService;
    @Autowired
    private AqfxHttpService aqfxHttpService;
    @Autowired
    private AqfxIcmpService aqfxIcmpService;
    @Autowired
    private AqfxDnsService aqfxDnsService;

    @PostMapping("/title")
    public JsonResult word(@RequestBody WordRequest wordRequest) throws Exception  {
        WordTimeRequset wordTimeRequest = new WordTimeRequset();
        wordTimeRequest.setStartTime(DateUtils.stringToDate(wordRequest.getStartTime(), "yyyy-MM-dd"));
        wordTimeRequest.setEndTime(DateUtils.stringToDate(wordRequest.getEndTime(), "yyyy-MM-dd"));
        // 1、创建word文档对象
        XWPFDocument document = new XWPFDocument();
        //----------------------------标题文字部分 start---------------------------------------------------------
        //添加标题(开头)
        XWPFParagraph titleParagraph = document.createParagraph();
        //设置段落居中
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleParagraphRun = titleParagraph.createRun();
        //jcfwList
        List<JcfwResponse> jcfwResponseList = jcfwService.getTitile();
        String Title = jcfwResponseList.get(0).getProjectName();
        titleParagraphRun.setText(Title + "渤海大学互联网区ICVMP分析报告");
        titleParagraphRun.setBold(true);
        titleParagraphRun.setFontFamily("宋体");
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.setText("编号：BHU-001");
        titleParagraphRun.setFontSize(15);
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.setText("日期：" + DateUtils.format(new Date(), "yyyy-MM-dd"));
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.addPicture(new FileInputStream("/usr/local/cvas/file/hx.png"), XWPFDocument.PICTURE_TYPE_PNG, "1.png", Units.toEMU(450), Units.toEMU(2));
        titleParagraphRun.addCarriageReturn();//回车键
        //----------------------------标题文字部分 end---------------------------------------------------------

        //-----------------------------------------综述start-------------------------------------------------------
        XWPFParagraph title1Paragraph = document.createParagraph();
        XWPFRun title1ParagraphRun = title1Paragraph.createRun();
        title1ParagraphRun.setText("一、  综述");
        title1ParagraphRun.setBold(true);
        title1ParagraphRun.setFontSize(15);
        title1ParagraphRun.addCarriageReturn();//回车键
        //概述-
        XWPFRun titleGs = title1Paragraph.createRun();
        titleGs.setFontSize(13);
        titleGs.setText("1  概述");
        titleGs.addCarriageReturn();//回车键
        titleGs.setText("   智能网络安全矢量监测平台（ICVMP）是面向对抗的网络安全防御分析系统，基于网络攻击矢量递进的安全防御，可对目前主流的安全防御体系实现强有力的补充，最终保护用户的信息资产。");
        titleGs.addCarriageReturn();//回车键
        //部署位置
        XWPFRun titleBswz = title1Paragraph.createRun();
        titleBswz.setFontSize(13);
        titleBswz.setText("2  部署位置");
        titleBswz.addCarriageReturn();//回车键
        titleBswz.setText("   CVMP包括硬件探针与中心平台两部分组成。该报告中的ICVMP系统部署运行于" + Title + "互联网区，通过互联网区核心交换机将互联网数据镜像至ICVMP。");
        titleBswz.addCarriageReturn();//回车键
        //监测范围
        XWPFRun titleJcfw = title1Paragraph.createRun();
        titleJcfw.setFontSize(13);
        titleJcfw.setText("3  监测范围");
        titleJcfw.addCarriageReturn();//回车键
        String Content = jcfwResponseList.get(0).getContent();
        String agreeContent = jcfwResponseList.get(0).getContent();
        titleJcfw.setText("   本次监测分析的数据量，包括" + Content + "，所监测的协议数据以" + agreeContent + "为主。");
        titleJcfw.addCarriageReturn();//回车键
        titleJcfw.setText("   本次报告的数据报文监测周期为" + wordRequest.getStartTime() + "至" + wordRequest.getEndTime() + "。");
        titleJcfw.addCarriageReturn();//回车键
        //-----------------------------------------综述end-------------------------------------------------------

        //-----------------------------------------报告分析start-------------------------------------------------------
        XWPFParagraph title2Paragraph = document.createParagraph();
        XWPFRun title2ParagraphRun = title2Paragraph.createRun();
        title2ParagraphRun.setText("二、  报告分析");
        title2ParagraphRun.setBold(true);
        title2ParagraphRun.setFontSize(15);
        title2ParagraphRun.addCarriageReturn();//回车键
        //态势报告
        XWPFRun titleTsbg = title2Paragraph.createRun();
        titleTsbg.setFontSize(15);
        titleTsbg.setText("1  态势报告");
        titleTsbg.addCarriageReturn();//回车键
        //IP分布态势
        XWPFRun titleFbts = title2Paragraph.createRun();
        titleFbts.setFontSize(13);
        titleFbts.setText("1.1  IP分布态势");
        titleFbts.addCarriageReturn();//回车键
        titleFbts.setText("    自" + wordRequest.getStartTime() + "至" + wordRequest.getEndTime() + "，ICVMP所接入的" + Title + "网络流量中的主要协议server分布详细情况如下：");
        titleFbts.addCarriageReturn();//回车键
        String countIpHttp = tsbgService.getCountIpHttp(wordTimeRequest);
        String FVEYIpHttp = tsbgService.getFVEYIpHttp(wordTimeRequest);
        List<TsbgResponse> countryHttp = tsbgService.getCountryHttp(wordTimeRequest);
        if (countryHttp == null || countryHttp.size() <= 0) {
            titleFbts.addCarriageReturn();//回车键
        } else {
            //Http
            titleFbts.setText("     HTTP行为 涉及IP地址" + countIpHttp + "个，其中涉及敏感地区IP地址" + FVEYIpHttp + "个，具体分布情况见下图：");
            //HTTP饼形图
            String[] country = new String[countryHttp.size()];
            Integer[] countryValue = new Integer[countryHttp.size()];
            for (int i = 0; i < countryHttp.size(); i++) {
                country[i] = countryHttp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countryHttp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "HTTP", "国家", country, countryValue);
            titleFbts.addCarriageReturn();//回车键
        }
        //DNS
        XWPFParagraph title3Paragraph = document.createParagraph();
        XWPFRun title3ParagraphRun = title3Paragraph.createRun();
        title3ParagraphRun.setFontSize(13);
        String countIpDns = tsbgService.getCountIpDns(wordTimeRequest);
        String FVEYIpDns = tsbgService.getFVEYIpDns(wordTimeRequest);
        List<TsbgResponse> countryDns = tsbgService.getCountryDns(wordTimeRequest);
        if (countryDns == null || countryDns.size() <= 0) {
            title3ParagraphRun.addCarriageReturn();//回车键
        } else {
            title3ParagraphRun.setText("     DNS行为涉及IP地址" + countIpDns + "个，其中涉及敏感地区IP地址" + FVEYIpDns + "个，具体分布情况见下图：");
            //DNS饼形图
            String[] country = new String[countryDns.size()];
            Integer[] countryValue = new Integer[countryDns.size()];
            for (int i = 0; i < countryDns.size(); i++) {
                country[i] = countryDns.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countryDns.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "DNS", "国家", country, countryValue);
            title3ParagraphRun.addCarriageReturn();//回车键
        }
        //ICMP
        XWPFParagraph title4Paragraph = document.createParagraph();
        XWPFRun title4ParagraphRun = title4Paragraph.createRun();
        title4ParagraphRun.setFontSize(13);
        String countIpIcmp = tsbgService.getCountIpIcmp(wordTimeRequest);
        String FVEYIpIcmp = tsbgService.getFVEYIpIcmp(wordTimeRequest);
        List<TsbgResponse> countryIcmp = tsbgService.getCountryIcmp(wordTimeRequest);
        if (countryIcmp == null || countryIcmp.size() <= 0) {
            title4ParagraphRun.addCarriageReturn();//回车键
        } else {
            title4ParagraphRun.setText("     ICMP行为涉及IP地址" + countIpIcmp + "个，其中涉及敏感地区IP地址" + FVEYIpIcmp + "个，具体分布情况见下图：");
            //ICMP饼图
            String[] country = new String[countryIcmp.size()];
            Integer[] countryValue = new Integer[countryIcmp.size()];
            for (int i = 0; i < countryIcmp.size(); i++) {
                country[i] = countryIcmp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countryIcmp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "ICMP", "国家", country, countryValue);
            title4ParagraphRun.addCarriageReturn();//回车键
        }
        //FTP
        XWPFParagraph title5Paragraph = document.createParagraph();
        XWPFRun title5ParagraphRun = title5Paragraph.createRun();
        title5ParagraphRun.setFontSize(13);
        String countIpFtp = tsbgService.getCountIpFtp(wordTimeRequest);
        String FVEYIpFtp = tsbgService.getFVEYIpFtp(wordTimeRequest);
        List<TsbgResponse> countryFtp = tsbgService.getCountryFtp(wordTimeRequest);
        if (countryFtp == null || countryFtp.size() <= 0) {
            title5ParagraphRun.addCarriageReturn();//回车键
        } else {
            title5ParagraphRun.setText("     FTP行为涉及IP地址" + countIpFtp + "个，其中涉及敏感地区IP地址" + FVEYIpFtp + "个，具体分布情况见下图：");
            //FTP饼图
            String[] country = new String[countryFtp.size()];
            Integer[] countryValue = new Integer[countryFtp.size()];
            for (int i = 0; i < countryFtp.size(); i++) {
                country[i] = countryFtp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countryFtp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "FTP", "国家", country, countryValue);
            title5ParagraphRun.addCarriageReturn();//回车键
        }
        //SMTP
        XWPFParagraph title6Paragraph = document.createParagraph();
        XWPFRun title6ParagraphRun = title6Paragraph.createRun();
        title6ParagraphRun.setFontSize(13);
        String countIpSmtp = tsbgService.getCountIpSmtp(wordTimeRequest);
        String FVEYIpSmtp = tsbgService.getFVEYIpSmtp(wordTimeRequest);
        List<TsbgResponse> countrySmtp = tsbgService.getCountrySmtp(wordTimeRequest);
        if (countrySmtp == null || countrySmtp.size() <= 0) {
            title6ParagraphRun.addCarriageReturn();//回车键
        } else {
            title6ParagraphRun.setText("     SMTP行为涉及IP地址" + countIpSmtp + "个，其中涉及敏感地区IP地址" + FVEYIpSmtp + "个，具体分布情况见下图：");
            //SMTP饼图
            String[] country = new String[countrySmtp.size()];
            Integer[] countryValue = new Integer[countrySmtp.size()];
            for (int i = 0; i < countrySmtp.size(); i++) {
                country[i] = countrySmtp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrySmtp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "SMTP", "国家", country, countryValue);
            title6ParagraphRun.addCarriageReturn();//回车键
        }
        //跨境行为态势
        XWPFParagraph title7Paragraph = document.createParagraph();
        XWPFRun title7ParagraphRun = title7Paragraph.createRun();
        title7ParagraphRun.setFontSize(13);
        title7ParagraphRun.setText("1.2  跨境行为态势");
        title7ParagraphRun.addCarriageReturn();//回车键
        //HTTP主动跨境
        title7ParagraphRun.setText("    1.2.1 主动跨境态势");
        title7ParagraphRun.addCarriageReturn();//回车键
        title7ParagraphRun.setText("     自" + wordRequest.getStartTime() + "至" + wordRequest.getEndTime() + "，ICVMP所接入的" + Title + "网络流量中的主要协议的跨境行为具体情况如下：");
        title7ParagraphRun.addCarriageReturn();//回车键
        String countIpkjHttp = wxtsKjService.getcountIpkjHttp(wordTimeRequest);
        String FVEYIpkjHttp = wxtsKjService.getFVEYIpkjHttp(wordTimeRequest);
        List<WxtskjResponse> countrykjHttp = wxtsKjService.getcountrykjHttp(wordTimeRequest);
        if (countrykjHttp == null || countrykjHttp.size() <= 0) {
            title7ParagraphRun.addCarriageReturn();//回车键
        } else {
            title7ParagraphRun.setText("     HTTP协议的主动跨境行为共计" + countIpkjHttp + "次，其中涉及敏感地区共计" + FVEYIpkjHttp + "次，具体分布情况见下图：");
            //HTTP主动跨境饼图
            String[] country = new String[countrykjHttp.size()];
            Integer[] countryValue = new Integer[countrykjHttp.size()];
            for (int i = 0; i < countrykjHttp.size(); i++) {
                country[i] = countrykjHttp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrykjHttp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "HTTP主动跨境", "国家", country, countryValue);
            title7ParagraphRun.addCarriageReturn();//回车键
        }
        //ICMP主动跨境
        XWPFParagraph title8Paragraph = document.createParagraph();
        XWPFRun title8ParagraphRun = title8Paragraph.createRun();
        title8ParagraphRun.setFontSize(13);
        String countIpkjIcmp = wxtsKjService.getcountIpkjIcmp(wordTimeRequest);
        String FVEYIpkjIcmp = wxtsKjService.getFVEYIpkjIcmp(wordTimeRequest);
        List<WxtskjResponse> countrykjIcmp = wxtsKjService.getcountrykjIcmp(wordTimeRequest);
        if (countrykjIcmp == null || countrykjIcmp.size() <= 0) {
            title8ParagraphRun.addCarriageReturn();//回车键
        } else {
            title8ParagraphRun.setText("     ICMP协议的主动跨境行为共计" + countIpkjIcmp + "次，其中涉及敏感地区共计" + FVEYIpkjIcmp + "次，具体分布情况见下图：");
            //ICMP主动跨境饼图
            String[] country = new String[countrykjIcmp.size()];
            Integer[] countryValue = new Integer[countrykjIcmp.size()];
            for (int i = 0; i < countrykjIcmp.size(); i++) {
                country[i] = countrykjIcmp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrykjIcmp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "ICMP主动跨境", "国家", country, countryValue);
            title8ParagraphRun.addCarriageReturn();//回车键
        }
        //DNS主动跨境
        XWPFParagraph title9Paragraph = document.createParagraph();
        XWPFRun title9ParagraphRun = title9Paragraph.createRun();
        title9ParagraphRun.setFontSize(13);
        String countIpkjDns = wxtsKjService.getcountIpkjDns(wordTimeRequest);
        String FVEYIpkjDns = wxtsKjService.getFVEYIpkjDns(wordTimeRequest);
        List<WxtskjResponse> countrykjDns = wxtsKjService.getcountrykjDns(wordTimeRequest);
        if (countrykjDns == null || countrykjDns.size() <= 0) {
            title9ParagraphRun.addCarriageReturn();//回车键
        } else {
            title9ParagraphRun.setText("     DNS协议的主动跨境行为共计" + countIpkjDns + "次，其中涉及敏感地区共计" + FVEYIpkjDns + "次，具体分布情况见下图：");
            //DNS主动跨境饼图
            String[] country = new String[countrykjDns.size()];
            Integer[] countryValue = new Integer[countrykjDns.size()];
            for (int i = 0; i < countrykjDns.size(); i++) {
                country[i] = countrykjDns.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrykjDns.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "DNS主动跨境", "国家", country, countryValue);
            title9ParagraphRun.addCarriageReturn();//回车键
        }
        //FTP主动跨境
        XWPFParagraph title10Paragraph = document.createParagraph();
        XWPFRun title10ParagraphRun = title10Paragraph.createRun();
        title10ParagraphRun.setFontSize(13);
        String countIpkjFtp = wxtsKjService.getcountIpkjFtp(wordTimeRequest);
        String FVEYIpkjFtp = wxtsKjService.getFVEYIpkjFtp(wordTimeRequest);
        List<WxtskjResponse> countrykjFtp = wxtsKjService.getcountrykjFtp(wordTimeRequest);
        if (countrykjFtp == null || countrykjFtp.size() <= 0) {
            title10ParagraphRun.addCarriageReturn();//回车键
        } else {
            title10ParagraphRun.setText("     FTP协议的主动跨境行为共计" + countIpkjFtp + "次，其中涉及敏感地区共计" + FVEYIpkjFtp + "次，具体分布情况见下图：");
            //FTP主动跨境饼图
            String[] country = new String[countrykjFtp.size()];
            Integer[] countryValue = new Integer[countrykjFtp.size()];
            for (int i = 0; i < countrykjFtp.size(); i++) {
                country[i] = countrykjFtp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrykjFtp.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "FTP主动跨境", "国家", country, countryValue);
            title10ParagraphRun.addCarriageReturn();//回车键
        }
        //SMTP主动跨境
        XWPFParagraph title11Paragraph = document.createParagraph();
        XWPFRun title11ParagraphRun = title11Paragraph.createRun();
        title11ParagraphRun.setFontSize(13);
        String countIpkjSmpt = wxtsKjService.getcountIpkjSmpt(wordTimeRequest);
        String FVEYIpkjSmpt = wxtsKjService.getFVEYIpkjSmpt(wordTimeRequest);
        List<WxtskjResponse> countrykjSmpt = wxtsKjService.getcountrykjSmpt(wordTimeRequest);
        if (countrykjSmpt == null || countrykjSmpt.size() <= 0) {
            title11ParagraphRun.addCarriageReturn();//回车键
        } else {
            title11ParagraphRun.setText("     SMTP协议的主动跨境行为共计" + countIpkjSmpt + "次，其中涉及敏感地区共计" + FVEYIpkjSmpt + "次，具体分布情况见下图：");
            //SMTP主动跨境饼图
            String[] country = new String[countrykjSmpt.size()];
            Integer[] countryValue = new Integer[countrykjSmpt.size()];
            for (int i = 0; i < countrykjSmpt.size(); i++) {
                country[i] = countrykjSmpt.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrykjSmpt.get(i).getCountryIp());
            }
            PieChart.CreatePieChart(document, "SMTP主动跨境", "国家", country, countryValue);
            title11ParagraphRun.addCarriageReturn();//回车键
        }
        //境外内连态势
        XWPFParagraph title12Paragraph = document.createParagraph();
        XWPFRun title12ParagraphRun = title12Paragraph.createRun();
        title12ParagraphRun.setFontSize(13);
        title12ParagraphRun.setText("    1.2.1境外内连态势");
        title12ParagraphRun.addCarriageReturn();//回车键
        title12ParagraphRun.setText("    自" + wordRequest.getStartTime() + "至" + wordRequest.getEndTime() + "，所接入的" + Title + "网络流量中的主要协议的境外主动内连行为具体情况如下：");
        title12ParagraphRun.addCarriageReturn();//回车键
        String countIpnlHttp = wxtsNlService.getcountIpnlHttp(wordTimeRequest);
        String FVEYIpnlHttp = wxtsNlService.getFVEYIpnlHttp(wordTimeRequest);
        List<WxtskjResponse> countrynlHttp = wxtsNlService.getcountrynlHttp(wordTimeRequest);
        if (countrynlHttp == null || countrynlHttp.size() <= 0) {
            title12ParagraphRun.addCarriageReturn();//回车键
        } else {
            //HTTP境外内连
            title12ParagraphRun.setText("    HTTP境外主动内连行为共计" + countIpnlHttp + "次，其中涉及敏感地区共计" + FVEYIpnlHttp + "次，具体分布情况见下图：");
            String[] country = new String[countrynlHttp.size()];
            Integer[] countryValue = new Integer[countrynlHttp.size()];
            for (int i = 0; i < countrynlHttp.size(); i++) {
                country[i] = countrynlHttp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrynlHttp.get(i).getCountryIp());
            }
            //HTTP境外内连饼图
            PieChart.CreatePieChart(document, "HTTP境外内连", "国家", country, countryValue);
            title12ParagraphRun.addCarriageReturn();//回车键
        }
        //ICMP境外内连
        XWPFParagraph title13Paragraph = document.createParagraph();
        XWPFRun title13ParagraphRun = title13Paragraph.createRun();
        title13ParagraphRun.setFontSize(13);
        String countIpnlIcmp = wxtsNlService.getcountIpnlIcmp(wordTimeRequest);
        String FVEYIpnlIcmp = wxtsNlService.getFVEYIpnlIcmp(wordTimeRequest);
        List<WxtskjResponse> countrynlIcmp = wxtsNlService.getcountrynlIcmp(wordTimeRequest);
        if (countrynlIcmp == null || countrynlIcmp.size() <= 0) {
            title13ParagraphRun.addCarriageReturn();//回车键
        } else {
            title13ParagraphRun.setText("     FTP协议的主动跨境行为共计" + countIpnlIcmp + "次，其中涉及敏感地区共计" + FVEYIpnlIcmp + "次，具体分布情况见下图：");
            String[] country = new String[countrynlIcmp.size()];
            Integer[] countryValue = new Integer[countrynlIcmp.size()];
            for (int i = 0; i < countrynlIcmp.size(); i++) {
                country[i] = countrynlIcmp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrynlIcmp.get(i).getCountryIp());
            }
            //ICMP境外内连饼图
            PieChart.CreatePieChart(document, "ICMP境外内连", "国家", country, countryValue);
            title13ParagraphRun.addCarriageReturn();//回车键
        }
        //DNS境外内连
        XWPFParagraph title14Paragraph = document.createParagraph();
        XWPFRun title14ParagraphRun = title14Paragraph.createRun();
        title14ParagraphRun.setFontSize(13);
        String countIpnlDns = wxtsNlService.getcountIpnlDns(wordTimeRequest);
        String FVEYIpnlDns = wxtsNlService.getFVEYIpnlDns(wordTimeRequest);
        List<WxtskjResponse> countrynlDns = wxtsNlService.getcountrynlDns(wordTimeRequest);
        if (countrynlDns == null || countrynlDns.size() <= 0) {
            title14ParagraphRun.addCarriageReturn();//回车键
        } else {
            title14ParagraphRun.setText("     DNS境外内连行为共计" + countIpnlDns + "次，其中涉及敏感地区共计" + FVEYIpnlDns + "次，具体分布情况见下图：");
            String[] country = new String[countrynlDns.size()];
            Integer[] countryValue = new Integer[countrynlDns.size()];
            for (int i = 0; i < countrynlDns.size(); i++) {
                country[i] = countrynlDns.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrynlDns.get(i).getCountryIp());
            }
            //DNS境外内连饼图
            PieChart.CreatePieChart(document, "DNS境外内连", "国家", country, countryValue);
            title14ParagraphRun.addCarriageReturn();//回车键
        }
        //FTP境外内连
        XWPFParagraph title15Paragraph = document.createParagraph();
        XWPFRun title15ParagraphRun = title15Paragraph.createRun();
        title15ParagraphRun.setFontSize(13);
        String countIpnlFtp = wxtsNlService.getcountIpnlFtp(wordTimeRequest);
        String FVEYIpnlFtp = wxtsNlService.getFVEYIpnlFtp(wordTimeRequest);
        List<WxtskjResponse> countrynlFtp = wxtsNlService.getcountrynlFtp(wordTimeRequest);
        if (countrynlFtp == null || countrynlFtp.size() <= 0) {
            title15ParagraphRun.addCarriageReturn();//回车键
        } else {
            title15ParagraphRun.setText("     FTP境外内连行为共计" + countIpnlFtp + "次，其中涉及敏感地区共计" + FVEYIpnlFtp + "次，具体分布情况见下图：");
            String[] country = new String[countrynlFtp.size()];
            Integer[] countryValue = new Integer[countrynlFtp.size()];
            for (int i = 0; i < countrynlFtp.size(); i++) {
                country[i] = countrynlFtp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrynlFtp.get(i).getCountryIp());
            }
            //FTP境外内连饼图
            PieChart.CreatePieChart(document, "FTP境外内连", "国家", country, countryValue);
            title15ParagraphRun.addCarriageReturn();//回车键
        }
        //SMTP境外内连
        XWPFParagraph title16Paragraph = document.createParagraph();
        XWPFRun title16ParagraphRun = title16Paragraph.createRun();
        title16ParagraphRun.setFontSize(13);
        String countIpnlSmtp = wxtsNlService.getcountIpnlSmtp(wordTimeRequest);
        String FVEYIpnlSmtp = wxtsNlService.getFVEYIpnlSmtp(wordTimeRequest);
        List<WxtskjResponse> countrynlSmtp = wxtsNlService.getcountrynlSmtp(wordTimeRequest);
        if (countrynlSmtp == null || countrynlSmtp.size() <= 0) {
            title16ParagraphRun.addCarriageReturn();//回车键
        } else {
            title16ParagraphRun.setText("     SMTP境外内连行为共计" + countIpnlSmtp + "次，其中涉及敏感地区共计" + FVEYIpnlSmtp + "次，具体分布情况见下图：");
            String[] country = new String[countrynlSmtp.size()];
            Integer[] countryValue = new Integer[countrynlSmtp.size()];
            for (int i = 0; i < countrynlSmtp.size(); i++) {
                country[i] = countrynlSmtp.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countrynlSmtp.get(i).getCountryIp());
            }
            //SMTP境外内连饼图
            PieChart.CreatePieChart(document, "SMTP境外内连", "国家", country, countryValue);
            title16ParagraphRun.addCarriageReturn();//回车键
        }
        //安全分析
        XWPFParagraph title17Paragraph = document.createParagraph();
        XWPFRun title17ParagraphRun = title17Paragraph.createRun();
        title17ParagraphRun.setFontSize(15);
        title17ParagraphRun.setText("2  安全分析");
        title17ParagraphRun.addCarriageReturn();//回车键
        //HTTP安全分析
        XWPFRun title18ParagraphRun = title17Paragraph.createRun();
        title18ParagraphRun.setFontSize(13);
        title18ParagraphRun.setText("2.1  HTTP安全分析");
        title18ParagraphRun.addCarriageReturn();//回车键
        title18ParagraphRun.setText("1) 外部主动内连安全分析");
        title18ParagraphRun.addCarriageReturn();//回车键
        String countIpAqfxHttp = aqfxHttpService.getcountIpAqfxHttp(wordTimeRequest);
        List<AqfxHttpResponse> countryAqfxHttp = aqfxHttpService.getcountryAqfxHttp(wordTimeRequest);
        if (countryAqfxHttp == null || countryAqfxHttp.size() <= 0) {
            title18ParagraphRun.addCarriageReturn();//回车键
        } else {
            title18ParagraphRun.setText("     外网可疑IP发起的访问有" + countIpAqfxHttp + "次，具体情况如下：");
            ScatterChart.CreateScatter(document,countryAqfxHttp);

            title18ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title19Paragraph = document.createParagraph();
            XWPFRun title19ParagraphRun = title19Paragraph.createRun();
            title19ParagraphRun.setFontSize(13);
            title19ParagraphRun.setText("     以上可疑的外网发起的HTTP链接均为“" + countryAqfxHttp.get(0).getThreatType() + "”类别的威胁链接，并且均指向IP地址为10.*.*.2的内网主机。");
            title19ParagraphRun.addCarriageReturn();//回车键
            title19ParagraphRun.setText("     该" + countIpAqfxHttp + "次链接均未成功建立链接。");
        }
        //内网访问安全分析
        XWPFParagraph title20Paragraph = document.createParagraph();
        XWPFRun title20ParagraphRun = title20Paragraph.createRun();
        title20ParagraphRun.setFontSize(13);
        title20ParagraphRun.setText("2) 内网访问安全分析");
        title20ParagraphRun.addCarriageReturn();//回车键
        if (countryAqfxHttp == null || countryAqfxHttp.size() <= 0) {
            title20ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] threat = new String[countryAqfxHttp.size()];
            Integer[] threatValue = new Integer[countryAqfxHttp.size()];
            for (int i = 0; i < countryAqfxHttp.size(); i++) {
                threat[i] = countryAqfxHttp.get(i).getThreatType();
                threatValue[i] = Integer.parseInt(countryAqfxHttp.get(i).getCount());
            }
            Map<String, List<AqfxHttpResponse>> threatType =  countryAqfxHttp.stream().collect(Collectors.groupingBy(AqfxHttpResponse::getThreatType));
            List<String> threatTypeString = threatType.keySet().stream().map(O->O.toString()).collect(Collectors.toList());
            title20ParagraphRun.setText("      HTTP行为存在多种异常的访问行为，包括" + threatTypeString + "等类别，具体排行如下图：");
            //HTTP安全事件排行柱状图
            BarChart.CreateBarChart(document, "HTTP安全事件排行", "", "", "数量", threat, threatValue);
            title20ParagraphRun.addCarriageReturn();//回车键
        }
        //内网主机访问色情HTTP的行为次数排名：
        XWPFParagraph title21Paragraph = document.createParagraph();
        XWPFRun title21ParagraphRun = title21Paragraph.createRun();
        title21ParagraphRun.setFontSize(13);
        String topThreatHttp = aqfxHttpService.gettopThreatHttp(wordTimeRequest);
        wordTimeRequest.setThreatType(topThreatHttp);
        List<AqfxHttpResponse> countryAqfxHttpTopOne = aqfxHttpService.getcountryAqfxHttpTopOne(wordTimeRequest);
        if (countryAqfxHttpTopOne == null || countryAqfxHttpTopOne.size() <= 0) {
            title21ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] threat = new String[countryAqfxHttpTopOne.size()];
            Integer[] threatValue = new Integer[countryAqfxHttpTopOne.size()];
            for (int i = 0; i < countryAqfxHttpTopOne.size(); i++) {
                threat[i] = countryAqfxHttpTopOne.get(i).getSrcIp();
                threatValue[i] = Integer.parseInt(countryAqfxHttpTopOne.get(i).getCount());
            }
            title21ParagraphRun.setText("      如上图所示，HTTP异常访问事件排行中，" + topThreatHttp + "类的异常访问排名首位；涉及安全威胁的行为中C&C节点与钓鱼网站排名比较靠前。详情如下：");
            title21ParagraphRun.addCarriageReturn();//回车键
            title21ParagraphRun.setText("      内网主机访问" + topThreatHttp + "HTTP的行为次数排名：");
            //色情访问次数TOP10柱状图
            BarChart.CreateBarChart(document, "访问次数TOP10", "", "", "数量", threat, threatValue);
            title21ParagraphRun.addCarriageReturn();//回车键
        }
        //内网主机访问C&C节点HTTP的行为次数排名：
        XWPFParagraph title22Paragraph = document.createParagraph();
        XWPFRun title22ParagraphRun = title22Paragraph.createRun();
        title22ParagraphRun.setFontSize(13);
        if (countryAqfxHttpTopOne == null || countryAqfxHttpTopOne.size() <= 0) {
            title22ParagraphRun.addCarriageReturn();//回车键
        } else {
            title22ParagraphRun.setText("      如上图，在内网访问色情排名中，IP地址为" + countryAqfxHttpTopOne.get(0).getSrcIp() + "的主机访问量非常突出。");
        }
        title22ParagraphRun.addCarriageReturn();//回车键
        title22ParagraphRun.setText("      内网主机访问C&C节点HTTP的行为次数排名：");
        //内网主机访问C&C节点次数TOP10柱状图
        List<AqfxHttpResponse> countryAqfxHttpCCTop = aqfxHttpService.getcountryAqfxHttpCCTop(wordTimeRequest);
        if (countryAqfxHttpCCTop == null || countryAqfxHttpCCTop.size() <= 0) {
            title21ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] threat = new String[countryAqfxHttpCCTop.size()];
            Integer[] threatValue = new Integer[countryAqfxHttpCCTop.size()];
            for (int i = 0; i < countryAqfxHttpCCTop.size(); i++) {
                threat[i] = countryAqfxHttpCCTop.get(i).getSrcIp();
                threatValue[i] = Integer.parseInt(countryAqfxHttpCCTop.get(i).getCount());
            }
            BarChart.CreateBarChart(document, "内网主机访问C&C节点次数TOP10", "", "", "数量", threat, threatValue);
            title22ParagraphRun.addCarriageReturn();//回车键
        }
        //内网主机访问钓鱼类HTTP的行为次数排名：
        XWPFParagraph title23Paragraph = document.createParagraph();
        XWPFRun title23ParagraphRun = title23Paragraph.createRun();
        title23ParagraphRun.setFontSize(13);
        if (countryAqfxHttpCCTop == null || countryAqfxHttpCCTop.size() <= 0) {
            title21ParagraphRun.addCarriageReturn();//回车键
        } else {
            title23ParagraphRun.setText("      如上图，在内网访问色情排名中，IP地址为" + countryAqfxHttpCCTop.get(0).getSrcIp() + "的主机访问量非常突出。");
            title23ParagraphRun.addCarriageReturn();//回车键
        }
        title23ParagraphRun.setText("      内网主机访问钓鱼类HTTP的行为次数排名：");
        List<AqfxHttpResponse> countryAqfxHttpDYTop = aqfxHttpService.getcountryAqfxHttpDYTop(wordTimeRequest);
        if (countryAqfxHttpDYTop == null || countryAqfxHttpDYTop.size() <= 0) {
            title23ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] threat = new String[countryAqfxHttpDYTop.size()];
            Integer[] threatValue = new Integer[countryAqfxHttpDYTop.size()];
            for (int i = 0; i < countryAqfxHttpDYTop.size(); i++) {
                threat[i] = countryAqfxHttpDYTop.get(i).getSrcIp();
                threatValue[i] = Integer.parseInt(countryAqfxHttpDYTop.get(i).getCount());
            }
            //内网访问钓鱼网址次数排行柱状图
            BarChart.CreateBarChart(document, "内网访问钓鱼网址次数排行", "", "", "数量", threat, threatValue);
            title23ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title24Paragraph = document.createParagraph();
            XWPFRun title24ParagraphRun = title24Paragraph.createRun();
            title24ParagraphRun.setFontSize(13);
            title24ParagraphRun.setText("      如上图，在内网主机访问钓鱼网站行为的排名中，IP地址为" + countryAqfxHttpDYTop.get(0).getSrcIp() + "的主机访问量较为突出。");
            title24ParagraphRun.addCarriageReturn();//回车键
        }
        //ICPM内网安全分析
        XWPFParagraph title25Paragraph = document.createParagraph();
        XWPFRun title25ParagraphRun = title25Paragraph.createRun();
        title25ParagraphRun.setFontSize(13);
        title25ParagraphRun.setText("2.2 ICMP内网安全分析");
        title25ParagraphRun.addCarriageReturn();//回车键
        List<AqfxIcmpNWResponse> countIcmp = aqfxIcmpService.getCountIcmp(wordTimeRequest);
        if (countIcmp == null || countIcmp.size() <= 0) {
            title25ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[countIcmp.size()];
            Integer[] ipValue = new Integer[countIcmp.size()];
            for (int i = 0; i < countIcmp.size(); i++) {
                ip[i] = countIcmp.get(i).getDstIp();
                ipValue[i] = Integer.parseInt(countIcmp.get(i).getPktsQty());
            }
            title25ParagraphRun.setText("      本次监测期间，ICVMP系统发现内网中存在ICMP行为异常的主机，内网主机ICMP发起次数top10如下：");
            //ICMP发起次数TOP10柱状图
            BarChart.CreateBarChart(document, "ICMP发起次数TOP10", "", "", "数量", ip, ipValue);
            title25ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title26Paragraph = document.createParagraph();
        XWPFRun title26ParagraphRun = title26Paragraph.createRun();
        if (countIcmp == null || countIcmp.size() <= 0) {
            title26ParagraphRun.addCarriageReturn();//回车键
        } else {
            title26ParagraphRun.setFontSize(13);
            title26ParagraphRun.setText("      如上图所示，IP地址为" + countIcmp.get(0).getDstIp() + "的主机在本次监测周期内总共发起" + countIcmp.get(0).getPktsQty() + "次ICMP行为，远远超过其他主机，深度分析发现该主机发送ICMP的目标IP排行如下图：");
        }
        List<AqfxIcmpNWResponse> countIcmpTopONe = aqfxIcmpService.getCountIcmpTopOne(wordTimeRequest);
        if (countIcmpTopONe == null || countIcmpTopONe.size() <= 0) {
            title26ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[countIcmpTopONe.size()];
            Integer[] ipValue = new Integer[countIcmpTopONe.size()];
            for (int i = 0; i < countIcmpTopONe.size(); i++) {
                ip[i] = countIcmpTopONe.get(i).getDstIp();
                ipValue[i] = Integer.parseInt(countIcmpTopONe.get(i).getQty());
            }
            //10.*.17目标次数TOP10
            BarChart.CreateBarChart(document, "目标次数TOP10", "", "", "数量", ip, ipValue);
            title26ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title27Paragraph = document.createParagraph();
            XWPFRun title27ParagraphRun = title27Paragraph.createRun();
            title27ParagraphRun.setFontSize(13);
            title27ParagraphRun.setText("      如上图所示，IP地址为" + countIcmp.get(0).getDstIp() + "的主机所产生的绝大部分ICMP数据包发送至" + countIcmpTopONe.get(0).getDstIp() + "和" + countIcmpTopONe.get(1).getDstIp() + "这两台主机。");
            title27ParagraphRun.addCarriageReturn();//回车键
        }
        //ICMP外网安全分析
        XWPFParagraph title28Paragraph = document.createParagraph();
        XWPFRun title28ParagraphRun = title28Paragraph.createRun();
        title28ParagraphRun.setFontSize(13);
        title28ParagraphRun.setText("2.3 ICMP外网安全分析");
        title28ParagraphRun.addCarriageReturn();//回车键
        String IcmpWWCount = aqfxIcmpService.getIcmpWWCount(wordTimeRequest);
        title28ParagraphRun.setText("      本次监测期间， ICMP协议所触发安全事件行为共" + IcmpWWCount + "次，所涉及威胁类型排名如下：");
        //ICPM异常类型排序柱状图
        List<AqfxIcmpThreatResponse> threatType = aqfxIcmpService.getThreatType(wordTimeRequest);
        if (threatType == null || threatType.size() <= 0) {
            title28ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] type = new String[threatType.size()];
            Integer[] typeValue = new Integer[threatType.size()];
            for (int i = 0; i < threatType.size(); i++) {
                type[i] = threatType.get(i).getThreatType();
                typeValue[i] = Integer.valueOf(threatType.get(i).getCount());
            }
            BarChart.CreateBarChart(document, "ICPM异常类型排序", "", "", "数量", type, typeValue);
            title28ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title29Paragraph = document.createParagraph();
            XWPFRun title29ParagraphRun = title29Paragraph.createRun();
            title29ParagraphRun.setFontSize(13);
            title29ParagraphRun.setText("      如上图所示，ICMP协议所触发的安全行为包括，" + Arrays.toString(type) + "等，但均未成功建立连接。");
            title29ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title40Paragraph = document.createParagraph();
        XWPFRun title40ParagraphRun = title40Paragraph.createRun();
        title40ParagraphRun.setFontSize(13);
        String icmpNWCcount = aqfxIcmpService.getIcmpNWCcount(wordTimeRequest);
        List<AqfxIcmpNWCResponse> threatTypeTop = aqfxIcmpService.getThreatTypeTop(wordTimeRequest);
        if (threatTypeTop == null || threatTypeTop.size() <= 0) {
            title40ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] country = new String[threatTypeTop.size()];
            Integer[] countryValue = new Integer[threatTypeTop.size()];
            for (int i = 0; i < threatTypeTop.size(); i++) {
                country[i] = threatTypeTop.get(i).getCountry();
                countryValue[i] = Integer.parseInt(threatTypeTop.get(i).getCount());
            }
            title40ParagraphRun.setText("      其中，外网发起ICMP协议行为共计" + icmpNWCcount + "次，内网响应0次，分布排名如下：");
            //内连次数柱状图
            BarChart.CreateBarChart(document, "内连次数", "", "", "数量", country,countryValue);
            title40ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title30Paragraph = document.createParagraph();
        XWPFRun title30ParagraphRun = title30Paragraph.createRun();
        title30ParagraphRun.setFontSize(13);
        String icmpWWCcount = aqfxIcmpService.getIcmpWWCcount(wordTimeRequest);
        List<AqfxIcmpWWCResponse> WWCountryTop = aqfxIcmpService.getWWCountryTop(wordTimeRequest);
        if (WWCountryTop == null || WWCountryTop.size() <= 0) {
            title30ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] country = new String[WWCountryTop.size()];
            Integer[] countryValue = new Integer[WWCountryTop.size()];
            for (int i = 0; i < WWCountryTop.size(); i++) {
                country[i] = WWCountryTop.get(i).getCountry();
                countryValue[i] = Integer.parseInt(WWCountryTop.get(i).getCount());
            }
            title30ParagraphRun.setText("      同时，本次监测期间，由内网发起ICMP行为次数为" + icmpWWCcount + "次，分布排名如下图：");
            //外连次数柱状图
            BarChart.CreateBarChart(document, "外连次数", "", "", "数量", country,countryValue);
            title30ParagraphRun.addCarriageReturn();//回车键
        }
//        XWPFParagraph title31Paragraph = document.createParagraph();
//        XWPFRun title31ParagraphRun = title31Paragraph.createRun();
//        title31ParagraphRun.setFontSize(13);
//        title31ParagraphRun.setText("      其中，外网响应1次，响应行为为2022年3月10日19时44分59秒由内网10. *.*.111发往美国的149.112.112.112（该境外主机为DNS服务器）。");
        //DNS安全分析
        XWPFParagraph title32Paragraph = document.createParagraph();
        XWPFRun title32ParagraphRun = title32Paragraph.createRun();
        title32ParagraphRun.setFontSize(13);
        title32ParagraphRun.setText("2.4 DNS安全分析");
        title32ParagraphRun.addCarriageReturn();//回车键
        title32ParagraphRun.setText("      DNS协议是互联网的“神经系统”，数据非常有价值。DNS协议的数据报文不受限制地传输，使得DNS通讯作为隐蔽通道在整个攻击链多个环节被黑客们广泛应用。");
        title32ParagraphRun.addCarriageReturn();//回车键
        title32ParagraphRun.setText("      据思科的某年度安全报告中所述，“91.3%的恶意软件都使用域名服务（DNS）来执行：获得命令和控制、窃取数据及重定向流量”但“68%的安全专业人员都报告他们的组织不监控来自递归DNS的威胁”，思科非常形象地把这称作“DNS盲点”。");
        title32ParagraphRun.addCarriageReturn();//回车键
        String dnsIpCount = aqfxDnsService.getDnsIpCount(wordTimeRequest);
        String dnsIpFVEYCount = aqfxDnsService.getDnsIpFVEYCount(wordTimeRequest);
        List<AqfxDnsResponse> countryTop = aqfxDnsService.getCountryTop(wordTimeRequest);
        if (countryTop == null || countryTop.size() <= 0) {
            title32ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] country = new String[countryTop.size()];
            Integer[] countryValue = new Integer[countryTop.size()];
            for (int i = 0; i < countryTop.size(); i++) {
                country[i] = countryTop.get(i).getCountry();
                countryValue[i] = Integer.parseInt(countryTop.get(i).getDstIp());
            }
            title32ParagraphRun.setText("      本次报告的DNS安全分析目标以冒用DNS协议端口号（即借用DNS协议传输非标准DNS协议报文）的行为为主要目标。通过系统分析发现冒用DNS协议端口行为涉及IP 合计" + dnsIpCount + "个，其中敏感地区IP 共计" + dnsIpFVEYCount + "个，具体分布情况见下图：");
            //DNS安全分析目标饼图
            PieChart.CreatePieChart(document, "DNS安全分析目标饼图", "国家", country, countryValue);
            title32ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title33Paragraph = document.createParagraph();
        XWPFRun title33ParagraphRun = title33Paragraph.createRun();
        title33ParagraphRun.setFontSize(13);
        title33ParagraphRun.setText("      涉及的内网主机产生冒用DNS行为的次数排名如下：");
        List<AqfxDnsNWResponse> dnsIpTop = aqfxDnsService.getDnsIpTop(wordTimeRequest);
        if (dnsIpTop == null || dnsIpTop.size() <= 0) {
            title33ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[dnsIpTop.size()];
            Integer[] ipValue = new Integer[dnsIpTop.size()];
            for (int i = 0; i < dnsIpTop.size(); i++) {
                ip[i] = dnsIpTop.get(i).getSrcIp();
                ipValue[i] = Integer.parseInt(dnsIpTop.get(i).getQty());
            }
            //冒用DNS内网行为次数排行柱状图
            BarChart.CreateBarChart(document, "冒用DNS内网行为次数排行", "", "", "数量", ip, ipValue);
            title33ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title34Paragraph = document.createParagraph();
        XWPFRun title34ParagraphRun = title34Paragraph.createRun();
        title34ParagraphRun.setFontSize(13);
        title34ParagraphRun.setText("      所涉及的内网主机产生冒用DNS行为的字节数排行如下：");
        List<AqfxDnsNWResponse> dnsbytesTop = aqfxDnsService.getDnsbytesTop(wordTimeRequest);
        if (dnsbytesTop == null || dnsbytesTop.size() <= 0) {
            title34ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[dnsbytesTop.size()];
            Integer[] ipValue = new Integer[dnsbytesTop.size()];
            for (int i = 0; i < dnsbytesTop.size(); i++) {
                ip[i] = dnsbytesTop.get(i).getSrcIp();
                ipValue[i] = Integer.parseInt(dnsbytesTop.get(i).getQty());
            }
            //冒用DNS内网字节数排行柱状图
            BarChart.CreateBarChart(document, "冒用DNS内网字节数排行", "", "", "数量", ip, ipValue);
            title34ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title35Paragraph = document.createParagraph();
        XWPFRun title35ParagraphRun = title35Paragraph.createRun();
        title35ParagraphRun.setFontSize(13);
        String dnsWNIpCount = aqfxDnsService.getDnsWNIpCount(wordTimeRequest);
        List<AqfxDnsWWResponse> dnsWWIpTop = aqfxDnsService.getDnsWWIpTop(wordTimeRequest);
        if (dnsWWIpTop == null || dnsWWIpTop.size() <= 0) {
            title35ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[dnsWWIpTop.size()];
            Integer[] ipValue = new Integer[dnsWWIpTop.size()];
            for (int i = 0; i < dnsWWIpTop.size(); i++) {
                ip[i] = dnsWWIpTop.get(i).getDstIp();
                ipValue[i] = Integer.parseInt(dnsWWIpTop.get(i).getQty());
            }
            title35ParagraphRun.setText("      基于以上所描述的冒用DNS行为，其中涉及内外网通过冒用DNS协议产生信息交互的行为共计" + dnsWNIpCount + "次，内网主机排名如下：");
            //冒用DNS有交互内网主机次数排行柱状图
            BarChart.CreateBarChart(document, "冒用DNS有交互内网主机次数排行", "", "", "数量", ip, ipValue);
            title35ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title38Paragraph = document.createParagraph();
            XWPFRun title38ParagraphRun = title38Paragraph.createRun();
            title38ParagraphRun.setFontSize(13);
            title38ParagraphRun.setText("      如上图所示，IP地址分别为" + Arrays.toString(ip) + "的主机，在监测期间与外网产生冒用DNS交互行为均超过"+dnsWWIpTop.get(9).getQty()+"次。");
            title38ParagraphRun.addCarriageReturn();//回车键
        }
        XWPFParagraph title41Paragraph = document.createParagraph();
        XWPFRun title41ParagraphRun = title41Paragraph.createRun();
        title41ParagraphRun.setFontSize(13);
        title41ParagraphRun.setText("      整个冒用DNS行为的数据中，涉及内外网通过冒用DNS协议所产生字节数的内网主机排名如下：");
        //冒用DNS有交互内网主收发字节数排行柱状图
        List<AqfxDnsWWResponse> dnsWWIBytespTop = aqfxDnsService.getDnsWWIBytespTop(wordTimeRequest);
        if (dnsWWIBytespTop == null || dnsWWIBytespTop.size() <= 0) {
            title41ParagraphRun.addCarriageReturn();//回车键
        } else {
            String[] ip = new String[dnsWWIBytespTop.size()];
            Integer[] ipValue = new Integer[dnsWWIBytespTop.size()];
            for (int i = 0; i < dnsWWIBytespTop.size(); i++) {
                ip[i] = dnsWWIBytespTop.get(i).getDstIp();
                ipValue[i] = Integer.parseInt(dnsWWIBytespTop.get(i).getBytes());
            }
            BarChart.CreateBarChart(document, "冒用DNS有交互内网主收发字节数排行", "", "", "数量", ip, ipValue);
            title41ParagraphRun.addCarriageReturn();//回车键
            XWPFParagraph title39Paragraph = document.createParagraph();
            XWPFRun title39ParagraphRun = title39Paragraph.createRun();
            title39ParagraphRun.setFontSize(13);
            title39ParagraphRun.setText("      如上图所示，IP地址分别为" + Arrays.toString(ip) + "的主机，在监测期间与外网产生冒用DNS交互所产生的数据量均超过" + Integer.valueOf(dnsWWIBytespTop.get(9).getBytes()) / (1024 * 1024) + "MB，其中" + dnsWWIBytespTop.get(0).getDstIp() + "所产生的字节数接近" + Integer.valueOf(dnsWWIBytespTop.get(0).getBytes()) / (1024 * 1024) + "MB。");
            title39ParagraphRun.addCarriageReturn();//回车键
        }

        //-----------------------------------------报告分析end-------------------------------------------------------

        //-----------------------------------------总结建议start-------------------------------------------------------
        //总结建议
        XWPFParagraph title36Paragraph = document.createParagraph();
        XWPFRun title36ParagraphRun = title36Paragraph.createRun();
        title36ParagraphRun.setText("二、  总结建议");
        title36ParagraphRun.setBold(true);
        title36ParagraphRun.setFontSize(15);
        title36ParagraphRun.addCarriageReturn();//回车键
        XWPFRun title37ParagraphRun = title36Paragraph.createRun();
        title37ParagraphRun.setFontSize(13);
        title37ParagraphRun.setText("       "+jcfwResponseList.get(0).getSummary());

        //-----------------------------------------总结建议end-------------------------------------------------------
        // 10、输出到word文档
        FileOutputStream fos = new FileOutputStream("/usr/local/cvas/file/"+getUser().getUsername()+"cvas.docx");
        document.write(fos); // 导出word

        // 11、关闭流
        fos.close();
        document.close();

        return JsonResult.ok().put("111", "");
    }

    @PostMapping("/wordDownload")
    public void jsonDownload(String ip, HttpServletResponse response, String path) {

        //服务器发送给浏览器的数据类型 （不写setHeadder直接打开）
        response.setContentType("application/json");
        //设置以下载方式打开文件
        response.setHeader("content-disposition", "attachment;filename="+getUser().getUsername()+"cvas.docx");
        //连接linux服务器
        Connection conn = new Connection("192.168.3.243", 22);
        try {
            conn.connect();
            //输入连接密码
            boolean isAuthenticated = conn.authenticateWithPassword("root", "LzuiwD6MLjf4e2Z2");
            //校验密码是否正确
            if (isAuthenticated == false) {
                System.err.println("authentication failed");
            }
            //scp执行代码
            SCPClient client = new SCPClient(conn);
            client.get("/usr/local/cvas/file/"+getUser().getUsername()+"cvas.docx", response.getOutputStream());


            conn.close();
        } catch (IOException ex) {
            System.out.println("连接服务器失败");
        }
    }
}
