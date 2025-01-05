package com.linkelee.server.controller.word;

import com.linkelee.api.util.DateUtils;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Date;


/**
 * @version 1.0.0
 * @Description: 生成word模板
 * @Date: 2022/04/20 19:20
 * @Copyright
 */

public class WordUtil {

    public static void main(String[] args) throws Exception {
        // 1、创建word文档对象
        XWPFDocument document = new XWPFDocument();
        //----------------------------标题文字部分 start---------------------------------------------------------
        //添加标题(开头)
        XWPFParagraph titleParagraph = document.createParagraph();
        //设置段落居中
        titleParagraph.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun titleParagraphRun = titleParagraph.createRun();
        //标题

        titleParagraphRun.setText("渤海大学互联网区ICVMP分析报告");
        titleParagraphRun.setBold(true);
        titleParagraphRun.setFontFamily("宋体");
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.setText("编号：BHU-001");
        titleParagraphRun.setFontSize(15);
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.setText("日期：" + DateUtils.format(new Date(), "yyyy-MM-dd"));
        titleParagraphRun.addCarriageReturn();//回车键
        titleParagraphRun.addPicture(new FileInputStream("D://hx.png"), XWPFDocument.PICTURE_TYPE_PNG, "1.png", Units.toEMU(450), Units.toEMU(2));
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
        titleBswz.setText("   CVMP包括硬件探针与中心平台两部分组成。该报告中的ICVMP系统部署运行于渤海大学互联网区，通过互联网区核心交换机将互联网数据镜像至ICVMP。");
        titleBswz.addCarriageReturn();//回车键
        //监测范围
        XWPFRun titleJcfw = title1Paragraph.createRun();
        titleJcfw.setFontSize(13);
        titleJcfw.setText("3  监测范围");
        titleJcfw.addCarriageReturn();//回车键
        titleJcfw.setText("   本次监测分析的数据量，包括10.10.0.0/16、10.11.0.0/16、10.12.0.0/16、10.13.0.0/16、10.14.0.0/16、10.15.0.0/16、10.16.0.0/16、10.17.0.0/16、10.18.0.0/16网段的内网主机以及210.47.176.0/20网段的服务器区的内外网数据，所监测的协议数据以HTTP协议、ICMP协议、DNS协议为主。");
        titleJcfw.addCarriageReturn();//回车键
        titleJcfw.setText("   本次报告的数据报文监测周期为2022/03/09-2022/03/27。");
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
        titleFbts.setText("    自2022年3月9日至2022年3月27日，ICVMP所接入的渤海大学网络流量中的主要协议server分布详细情况如下：");
        titleFbts.addCarriageReturn();//回车键
        //Http
        titleFbts.setText("     HTTP行为涉及IP地址102329个，其中涉及敏感地区IP地址7995个，具体分布情况见下图：");
        //HTTP饼形图
        PieChart.CreatePieChart(document,"HTTP","2222", new String[]{"中国","美国","英国","加拿大","澳大利亚","新西兰","中国香港","日本","德国","爱尔兰","其他"},new Integer[]{86173,7676,148,115,53,3,2522,1171,1067,782,2619});
        titleFbts.addCarriageReturn();//回车键
        //DNS
        XWPFParagraph title3Paragraph = document.createParagraph();
        XWPFRun title3ParagraphRun = title3Paragraph.createRun();
        title3ParagraphRun.setFontSize(13);
        title3ParagraphRun.setText("     DNS行为涉及IP地址3482个，其中涉及敏感地区IP地址251个，具体分布情况见下图：");
        //DNS饼形图
        PieChart.CreatePieChart(document,"DNS","2222",new String[]{"中国","美国","澳大利亚","加拿大","英国","葡萄牙","荷兰","俄罗斯联邦","中国香港","其他"},new Integer[]{2847,214,14,12,11,81,52,28,28,195});
        title3ParagraphRun.addCarriageReturn();//回车键
        //ICMP
        XWPFParagraph title4Paragraph = document.createParagraph();
        XWPFRun title4ParagraphRun = title4Paragraph.createRun();
        title4ParagraphRun.setFontSize(13);
        title4ParagraphRun.setText("     ICMP行为涉及IP地址3482个，其中涉及敏感地区IP地址251个，具体分布情况见下图：");
        //ICMP饼图
        PieChart.CreatePieChart(document,"ICMP","2222",new String[]{"中国","美国","英国","加拿大","澳大利亚","新西兰","日本","俄罗斯联邦","印度","其他"},new Integer[]{1544733,97836,6807,4083,3073,403,14245,11567,10194,89581});
        title4ParagraphRun.addCarriageReturn();//回车键
        //FTP
        XWPFParagraph title5Paragraph = document.createParagraph();
        XWPFRun title5ParagraphRun = title5Paragraph.createRun();
        title5ParagraphRun.setFontSize(13);
        title5ParagraphRun.setText("     FTP行为涉及IP地址3482个，其中涉及敏感地区IP地址251个，具体分布情况见下图：");
        //FTP饼图
        PieChart.CreatePieChart(document,"FTP","2222",new String[]{"中国","美国","英国","加拿大","澳大利亚","新西兰","日本","俄罗斯联邦","印度","其他"},new Integer[]{1544733,97836,6807,4083,3073,403,14245,11567,10194,89581});
        title5ParagraphRun.addCarriageReturn();//回车键
        //SMTP
        XWPFParagraph title6Paragraph = document.createParagraph();
        XWPFRun title6ParagraphRun = title6Paragraph.createRun();
        title6ParagraphRun.setFontSize(13);
        title6ParagraphRun.setText("     SMTP行为涉及IP地址3482个，其中涉及敏感地区IP地址251个，具体分布情况见下图：");
        //SMTP饼图
        PieChart.CreatePieChart(document,"SMTP","2222",new String[]{"中国","美国","英国","加拿大","澳大利亚","新西兰","日本","俄罗斯联邦","印度","其他"},new Integer[]{1544733,97836,6807,4083,3073,403,14245,11567,10194,89581});
        title6ParagraphRun.addCarriageReturn();//回车键
        //跨境行为态势
        XWPFParagraph title7Paragraph = document.createParagraph();
        XWPFRun title7ParagraphRun = title7Paragraph.createRun();
        title7ParagraphRun.setFontSize(13);
        title7ParagraphRun.setText("1.2  跨境行为态势");
        title7ParagraphRun.addCarriageReturn();//回车键
        //HTTP主动跨境
        title7ParagraphRun.setText("    1.2.1 主动跨境态势");
        title7ParagraphRun.addCarriageReturn();//回车键
        title7ParagraphRun.setText("     自2022年3月9日至2022年3月27日，ICVMP所接入的渤海大学网络流量中的主要协议的跨境行为具体情况如下：");
        title7ParagraphRun.addCarriageReturn();//回车键
        title7ParagraphRun.setText("     HTTP协议的主动跨境行为共计3663439次，其中涉及敏感地区共计1322605次，具体分布情况见下图：");
        //HTTP主动跨境饼图
        PieChart.CreatePieChart(document,"HTTP主动跨境","2222",new String[]{"美国","澳大利亚","加拿大","英国","新西兰","中国香港","中国台湾","德国","日本","其他"},new Integer[]{1226663,69743,13109,13074,16,801773,438007,228859,177412,2340834});
        title7ParagraphRun.addCarriageReturn();//回车键
        //ICMP主动跨境
        XWPFParagraph title8Paragraph = document.createParagraph();
        XWPFRun title8ParagraphRun = title8Paragraph.createRun();
        title8ParagraphRun.setFontSize(13);
        title8ParagraphRun.setText("     ICMP协议的主动跨境行为共计2233035次，其中涉及敏感地区共计1017462次，具体分布情况见下图：");
        //ICMP主动跨境饼图
        PieChart.CreatePieChart(document,"ICMP主动跨境","2222",new String[]{"美国","英国","澳大利亚","加拿大","新西兰","中国台湾","中国香港","日本","德国","其他"},new Integer[]{953432,39097,14243,9819,871,337890,301423,294880,55660,225720});
        title8ParagraphRun.addCarriageReturn();//回车键
        //DNS主动跨境
        XWPFParagraph title9Paragraph = document.createParagraph();
        XWPFRun title9ParagraphRun = title9Paragraph.createRun();
        title9ParagraphRun.setFontSize(13);
        title9ParagraphRun.setText("     DNS协议的主动跨境行为共计1235264次，其中涉及敏感地区共计1140600次，具体分布情况见下图：");
        //DNS主动跨境饼图
        PieChart.CreatePieChart(document,"DNS主动跨境","2222",new String[]{"美国","澳大利亚","英国","加拿大","中国香港","日本","越南","卢森堡","法国","其他"},new Integer[]{1041951,97642,936,71,88916,1807,728,722,593,1898});
        title9ParagraphRun.addCarriageReturn();//回车键
        //FTP主动跨境
        XWPFParagraph title10Paragraph = document.createParagraph();
        XWPFRun title10ParagraphRun = title10Paragraph.createRun();
        title10ParagraphRun.setFontSize(13);
        title10ParagraphRun.setText("     FTP协议的主动跨境行为共计1235264次，其中涉及敏感地区共计1140600次，具体分布情况见下图：");
        //FTP主动跨境饼图
        PieChart.CreatePieChart(document,"FTP主动跨境","2222",new String[]{"美国","澳大利亚","英国","加拿大","中国香港","日本","越南","卢森堡","法国","其他"},new Integer[]{1041951,97642,936,71,88916,1807,728,722,593,1898});
        title10ParagraphRun.addCarriageReturn();//回车键
        //SMTP主动跨境
        XWPFParagraph title11Paragraph = document.createParagraph();
        XWPFRun title11ParagraphRun = title11Paragraph.createRun();
        title11ParagraphRun.setFontSize(13);
        title11ParagraphRun.setText("     SMTP协议的主动跨境行为共计1235264次，其中涉及敏感地区共计1140600次，具体分布情况见下图：");
        //SMTP主动跨境饼图
        PieChart.CreatePieChart(document,"SMTP主动跨境","2222",new String[]{"美国","澳大利亚","英国","加拿大","中国香港","日本","越南","卢森堡","法国","其他"},new Integer[]{1041951,97642,936,71,88916,1807,728,722,593,1898});
        title11ParagraphRun.addCarriageReturn();//回车键
        //境外内连态势
        XWPFParagraph title12Paragraph = document.createParagraph();
        XWPFRun title12ParagraphRun = title12Paragraph.createRun();
        title12ParagraphRun.setFontSize(13);
        title12ParagraphRun.setText("    1.2.1境外内连态势");
        title12ParagraphRun.addCarriageReturn();//回车键
        title12ParagraphRun.setText("    自2022年3月9日至2022年3月27日，所接入的渤海大学网络流量中的主要协议的境外主动内连行为具体情况如下：");
        title12ParagraphRun.addCarriageReturn();//回车键
        //HTTP境外内连
        title12ParagraphRun.setText("    HTTP境外主动内连行为共计133次，其中涉及敏感地区共计64次，具体分布情况见下图：");
        //HTTP境外内连饼图
        PieChart.CreatePieChart(document,"HTTP境外内连","2222",new String[]{"美国","英国","加拿大","中国香港","荷兰","新加坡","德国","阿联酋","印度","其他"},new Integer[]{58,5,1,20,16,8,8,7,3,7});
        title12ParagraphRun.addCarriageReturn();//回车键
        //ICMP境外内连
        XWPFParagraph title13Paragraph = document.createParagraph();
        XWPFRun title13ParagraphRun = title13Paragraph.createRun();
        title13ParagraphRun.setFontSize(13);
        title13ParagraphRun.setText("     FTP协议的主动跨境行为共计1235264次，其中涉及敏感地区共计1140600次，具体分布情况见下图：");
        //ICMP境外内连饼图
        PieChart.CreatePieChart(document,"ICMP境外内连","2222",new String[]{"美国","英国","加拿大","澳大利亚","新西兰","中国台湾","俄罗斯联邦","印度","韩国","其他"},new Integer[]{185045,42558,19412,7778,1101,101923,85603,71487,62471,644605});
        title13ParagraphRun.addCarriageReturn();//回车键
        //DNS境外内连
        XWPFParagraph title14Paragraph = document.createParagraph();
        XWPFRun title14ParagraphRun = title14Paragraph.createRun();
        title14ParagraphRun.setFontSize(13);
        title14ParagraphRun.setText("     DNS境外内连行为共计9903次，其中涉及敏感地区共计3112次，具体分布情况见下图：");
        //DNS境外内连饼图
        PieChart.CreatePieChart(document,"DNS境外内连","2222",new String[]{"美国","英国","葡萄牙","俄罗斯联邦","荷兰","德国","立陶宛","中国香港","保加利亚","其他"},new Integer[]{2543,569,1512,1474,1245,961,284,256,256,803});
        title14ParagraphRun.addCarriageReturn();//回车键
        //FTP境外内连
        XWPFParagraph title15Paragraph = document.createParagraph();
        XWPFRun title15ParagraphRun = title15Paragraph.createRun();
        title15ParagraphRun.setFontSize(13);
        title15ParagraphRun.setText("     FTP境外内连行为共计9903次，其中涉及敏感地区共计3112次，具体分布情况见下图：");
        //FTP境外内连饼图
        PieChart.CreatePieChart(document,"FTP境外内连","2222",new String[]{"美国","英国","葡萄牙","俄罗斯联邦","荷兰","德国","立陶宛","中国香港","保加利亚","其他"},new Integer[]{2543,569,1512,1474,1245,961,284,256,256,803});
        title15ParagraphRun.addCarriageReturn();//回车键
        //SMTP境外内连
        XWPFParagraph title16Paragraph = document.createParagraph();
        XWPFRun title16ParagraphRun = title16Paragraph.createRun();
        title16ParagraphRun.setFontSize(13);
        title16ParagraphRun.setText("     SMTP境外内连行为共计9903次，其中涉及敏感地区共计3112次，具体分布情况见下图：");
        //SMTP境外内连饼图
        PieChart.CreatePieChart(document,"SMTP境外内连","2222",new String[]{"美国","英国","葡萄牙","俄罗斯联邦","荷兰","德国","立陶宛","中国香港","保加利亚","其他"},new Integer[]{2543,569,1512,1474,1245,961,284,256,256,803});
        title16ParagraphRun.addCarriageReturn();//回车键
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
        title18ParagraphRun.setText("     外网可疑IP发起的访问有4次，具体情况如下：");
        //表格
//        ScatterChart.CreateScatter(document, ComTable);
        title18ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title19Paragraph = document.createParagraph();
        XWPFRun title19ParagraphRun = title19Paragraph.createRun();
        title19ParagraphRun.setFontSize(13);
        title19ParagraphRun.setText("     以上可疑的外网发起的HTTP链接均为“僵尸网络”类别的威胁链接，并且均指向IP地址为10.*.*.2的内网主机。");
        title19ParagraphRun.addCarriageReturn();//回车键
        title19ParagraphRun.setText("     该四次链接均未成功建立链接。");
        //内网访问安全分析
        XWPFParagraph title20Paragraph = document.createParagraph();
        XWPFRun title20ParagraphRun = title20Paragraph.createRun();
        title20ParagraphRun.setFontSize(13);
        title20ParagraphRun.setText("2) 内网访问安全分析");
        title20ParagraphRun.addCarriageReturn();//回车键
        title20ParagraphRun.setText("      HTTP行为存在多种异常的访问行为，包括色情、赌博、远程控制节点（C&C节点）、钓鱼网址等类别，具体排行如下图：");
        //HTTP安全事件排行柱状图
        BarChart.CreateBarChart(document,"HTTP安全事件排行","","","数量",new String[]{"色情","赌博","C&C节点","钓鱼网站","proxy代理","僵尸网络","扫描器节点"},new Integer[]{3540,336,163,27,5,4,3});
        title20ParagraphRun.addCarriageReturn();//回车键
        //内网主机访问色情HTTP的行为次数排名：
        XWPFParagraph title21Paragraph = document.createParagraph();
        XWPFRun title21ParagraphRun = title21Paragraph.createRun();
        title21ParagraphRun.setFontSize(13);
        title21ParagraphRun.setText("      HTTP行为存在多种异常的访问行为，包括色情、赌博、远程控制节点（C&C节点）、钓鱼网址等类别，具体排行如下图：");
        title21ParagraphRun.addCarriageReturn();//回车键
        title21ParagraphRun.setText("      内网主机访问色情HTTP的行为次数排名：");
        //色情访问次数TOP10柱状图
        BarChart.CreateBarChart(document,"色情访问次数TOP10","","","数量",new String[]{"10.*.*.102","10.*.8.215","10.*.*.89","10.*.*.198","10.*.*.28","10.*.*.174","10.*.*.102","10.*.*.252","10.*.*.178","10.*.*.153"},new Integer[]{3250,143,44,23,15,13,10,9,7,5});
        title21ParagraphRun.addCarriageReturn();//回车键
        //内网主机访问C&C节点HTTP的行为次数排名：
        XWPFParagraph title22Paragraph = document.createParagraph();
        XWPFRun title22ParagraphRun = title22Paragraph.createRun();
        title22ParagraphRun.setFontSize(13);
        title22ParagraphRun.setText("      如上图，在内网访问色情排名中，IP地址为10.*.*.102的主机访问量非常突出。");
        title22ParagraphRun.addCarriageReturn();//回车键
        title22ParagraphRun.setText("      内网主机访问C&C节点HTTP的行为次数排名：");
        //内网主机访问C&C节点次数TOP10柱状图
        BarChart.CreateBarChart(document,"内网主机访问C&C节点次数TOP10","","","数量",new String[]{"10.*.*.89","10.*.*.242","10.*.*.75","10.*.*.28","10.*.*.82","10.*.*.64","10.*.*.163","10.*.*.27","10.*.*.121","10.*.*.166"},new Integer[]{68,30,12,12,7,6,4,4,3,3});
        title22ParagraphRun.addCarriageReturn();//回车键
        //内网主机访问钓鱼类HTTP的行为次数排名：
        XWPFParagraph title23Paragraph = document.createParagraph();
        XWPFRun title23ParagraphRun = title23Paragraph.createRun();
        title23ParagraphRun.setFontSize(13);
        title23ParagraphRun.setText("      如上图，在内网访问色情排名中，IP地址为10.*.*.102的主机访问量非常突出。");
        title23ParagraphRun.addCarriageReturn();//回车键
        title23ParagraphRun.setText("      内网主机访问C&C节点HTTP的行为次数排名：");
        //内网访问钓鱼网址次数排行柱状图
        BarChart.CreateBarChart(document,"内网访问钓鱼网址次数排行","","","数量",new String[]{"10.*.*.164","10.*.*.117","10.*.*.112"},new Integer[]{21,5,1});
        title23ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title24Paragraph = document.createParagraph();
        XWPFRun title24ParagraphRun = title24Paragraph.createRun();
        title24ParagraphRun.setFontSize(13);
        title24ParagraphRun.setText("      如上图，在内网主机访问钓鱼网站行为的排名中，IP地址为10.*.*.164的主机访问量较为突出。");
        title24ParagraphRun.addCarriageReturn();//回车键
        //ICPM内网安全分析
        XWPFParagraph title25Paragraph = document.createParagraph();
        XWPFRun title25ParagraphRun = title25Paragraph.createRun();
        title25ParagraphRun.setFontSize(13);
        title25ParagraphRun.setText("2.2 ICMP内网安全分析");
        title25ParagraphRun.addCarriageReturn();//回车键
        title25ParagraphRun.setText("      本次监测期间，ICVMP系统发现内网中存在ICMP行为异常的主机，内网主机ICMP发起次数top10如下：");
        //ICMP发起次数TOP10柱状图
        BarChart.CreateBarChart(document,"ICMP发起次数TOP10","","","数量",new String[]{"10.*.*.17","10.*.*.6","10.*.*.26","10.*.*.123","10.*.*.79","10.*.*.22","10.*.*.1","10.*.*.32","10.*.*.177","10.*.*.161"},new Integer[]{61771883,6583143,5330223,2257324,945570,912507,783054,732291,727139,709617});
        title25ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title26Paragraph = document.createParagraph();
        XWPFRun title26ParagraphRun = title26Paragraph.createRun();
        title26ParagraphRun.setFontSize(13);
        title26ParagraphRun.setText("      如上图所示，IP地址为10.*.*.17的主机在本次监测周期内总共发起61771883次ICMP行为，远远超过其他主机，深度分析发现该主机发送ICMP的目标IP排行如下图：");
        //10.*.17目标次数TOP10
        BarChart.CreateBarChart(document,"10.*.17目标次数TOP10","","","数量",new String[]{"10.*.*.57","10.*.*.58","10.*.*.18","10.*.*.84","10.*.*.85","10.*.*.186","10.*.*.28","10.*.*.83","10.*.*.141","10.*.*.6"},new Integer[]{17079087,15698513,3233505,2778457,2313257,1795413,1350223,1307839,1304089,588153});
        title26ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title27Paragraph = document.createParagraph();
        XWPFRun title27ParagraphRun = title27Paragraph.createRun();
        title27ParagraphRun.setFontSize(13);
        title27ParagraphRun.setText("      如上图所示，IP地址为10.*.*.17的主机所产生的绝大部分ICMP数据包发送至10. *.*.57和10. *.*.58这两台主机。");
        title27ParagraphRun.addCarriageReturn();//回车键
        //ICMP外网安全分析
        XWPFParagraph title28Paragraph = document.createParagraph();
        XWPFRun title28ParagraphRun = title28Paragraph.createRun();
        title28ParagraphRun.setFontSize(13);
        title28ParagraphRun.setText("2.3 ICMP外网安全分析");
        title28ParagraphRun.addCarriageReturn();//回车键
        title28ParagraphRun.setText("      本次监测期间， ICMP协议所触发安全事件行为共5166次，所涉及威胁类型排名如下：");
        //ICPM异常类型排序柱状图
        BarChart.CreateBarChart(document,"ICPM异常类型排序","","","数量",new String[]{"web攻击","扫描器节点","C&C节点","赌博","僵尸网络","垃圾邮件","tor节点","钓鱼网址","恶意软件"},new Integer[]{3337,1319,447,26,21,8,6,1,1});
        title28ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title29Paragraph = document.createParagraph();
        XWPFRun title29ParagraphRun = title29Paragraph.createRun();
        title29ParagraphRun.setFontSize(13);
        title29ParagraphRun.setText("      如上图所示，ICMP协议所触发的安全行为包括，web攻击类、扫描类、C&C节点类、僵尸网络类等，但均未成功建立连接。");
        title29ParagraphRun.addCarriageReturn();//回车键
        title29ParagraphRun.setText("      其中，外网发起ICMP协议行为共计5097次，内网响应0次，分布排名如下：");
        //内连次数柱状图
        BarChart.CreateBarChart(document,"内连次数","","","数量", new String[]{"中国","芬兰","哈萨克斯坦","中国香港","加拿大","美国","巴西","新加坡","日本","荷兰","印度","瑞士"},new Integer[]{4098,543,235,119,80,72,21,10,10,9,8,3});
        title29ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title30Paragraph = document.createParagraph();
        XWPFRun title30ParagraphRun = title30Paragraph.createRun();
        title30ParagraphRun.setFontSize(13);
        title30ParagraphRun.setText("      同时，本次监测期间，由内网发起ICMP行为次数为69次，分布排名如下图：");
        //外连次数柱状图
        BarChart.CreateBarChart(document,"外连次数","","","数量",new String[]{"中国","比利时","美国"},new Integer[]{65,3,1});
        title30ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title31Paragraph = document.createParagraph();
        XWPFRun title31ParagraphRun = title31Paragraph.createRun();
        title31ParagraphRun.setFontSize(13);
        title31ParagraphRun.setText("      其中，外网响应1次，响应行为为2022年3月10日19时44分59秒由内网10. *.*.111发往美国的149.112.112.112（该境外主机为DNS服务器）。");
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
        title32ParagraphRun.setText("      本次报告的DNS安全分析目标以冒用DNS协议端口号（即借用DNS协议传输非标准DNS协议报文）的行为为主要目标。通过系统分析发现冒用DNS协议端口行为涉及IP 合计1755个，其中敏感地区IP 共计72个，具体分布情况见下图：");
        //DNS安全分析目标饼图
        PieChart.CreatePieChart(document,"DNS安全分析目标饼图","2222",new String[]{"中国","美国","澳大利亚","英国","法国","中国香港","爱尔兰","新加坡","日本","其他"},new Integer[]{1657,65,6,1,3,3,3,3,2,12});
        title32ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title33Paragraph = document.createParagraph();
        XWPFRun title33ParagraphRun = title33Paragraph.createRun();
        title33ParagraphRun.setFontSize(13);
        title33ParagraphRun.setText("      涉及的内网主机产生冒用DNS行为的次数排名如下：");
        //冒用DNS内网行为次数排行柱状图
        BarChart.CreateBarChart(document,"冒用DNS内网行为次数排行","","","数量",new String[]{"10.*.*.131","10.*.*.245","10.*.*.23","10.*.*.208","10.*.*.244","10.*.*.174","10.*.*.26","10.*.*.92","10.*.*.59","10.*.*.42"},new Integer[]{43593,35226,30634,21860,21403,18168,17989,16123,15636,15233});
        title33ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title34Paragraph = document.createParagraph();
        XWPFRun title34ParagraphRun = title34Paragraph.createRun();
        title34ParagraphRun.setFontSize(13);
        title34ParagraphRun.setText("      所涉及的内网主机产生冒用DNS行为的字节数排行如下：");
        //冒用DNS内网字节数排行柱状图
        BarChart.CreateBarChart(document,"冒用DNS内网字节数排行","","","数量",new String[]{"10.*.*.115","10.*.*.188","10.*.*.30","10.*.*.1","10.*.*.6","10.*.*.131","10.*.*.114","10.*.*.245","10.*.*.174","10.*.*.62"},new Integer[]{49910931,28321123,25509151,23650062,23205660,20416040,15445973,12964848,10871712,10508168});
        title34ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title35Paragraph = document.createParagraph();
        XWPFRun title35ParagraphRun = title35Paragraph.createRun();
        title35ParagraphRun.setFontSize(13);
        title35ParagraphRun.setText("      基于以上所描述的冒用DNS行为，其中涉及内外网通过冒用DNS协议产生信息交互的行为共计4571次，内网主机排名如下：");
        //冒用DNS有交互内网主机次数排行柱状图
        BarChart.CreateBarChart(document,"冒用DNS有交互内网主机次数排行","","","数量",new String[]{"10.*.*.5","10.*.*.115","10.*.*.111","10.*.*.249","10.*.*.28","10.*.*.185","10.*.*.154","10.*.*.111","10.*.*.101","10.*.*.254"},new Integer[]{609,573,518,515,324,296,208,161,112,104});
        title35ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title38Paragraph = document.createParagraph();
        XWPFRun title38ParagraphRun = title38Paragraph.createRun();
        title38ParagraphRun.setFontSize(13);
        title38ParagraphRun.setText("      如上图所示，IP地址分别为10.*.*.5、10.*.*.115、10.*.*.111、10.*.*.249的主机，在监测期间与外网产生冒用DNS交互行为均超过500次。");
        title38ParagraphRun.addCarriageReturn();//回车键
        title38ParagraphRun.setText("      整个冒用DNS行为的数据中，涉及内外网通过冒用DNS协议所产生字节数的内网主机排名如下：");
        //冒用DNS有交互内网主收发字节数排行柱状图
        BarChart.CreateBarChart(document,"冒用DNS有交互内网主收发字节数排行","","","数量",new String[]{"10.*.*.115","10.*.*.188","10.*.*.30","10.*.*.1","10.*.*.6","10.*.*.114","10.*.*.6","10.*.*.0","10.*.*.104","10.*.*.90"},new Integer[]{49371080,28321129,15509151,23650062,20394838,15445973,4772351,4349698,3526040,1748416});
        title38ParagraphRun.addCarriageReturn();//回车键
        XWPFParagraph title39Paragraph = document.createParagraph();
        XWPFRun title39ParagraphRun = title39Paragraph.createRun();
        title39ParagraphRun.setFontSize(13);
        title39ParagraphRun.setText("      如上图所示，IP地址分别为10.*.*.115、10.*.*.188、10.*.*.30、10.*.*.1、10.*.*.6、10.*.*.14的主机，在监测期间与外网产生冒用DNS交互所产生的数据量均超过10MB，其中10.*.*.115所产生的字节数接近50MB。");
        title39ParagraphRun.addCarriageReturn();//回车键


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
        title37ParagraphRun.setText("      目前通过本报告的监测周期发现，渤海大学防护由外网主机主动建立链接的威胁防护非常有效，针对来自外网尤其是境外的威胁节点的相关网络链接均能实时阻断。");
        title37ParagraphRun.addCarriageReturn();//回车键
        title37ParagraphRun.setText("      同时如前文所述，ICVMP系统发现内网主机主动发起的链接所造成的威胁和隐患仍不容忽视。比如");
        title37ParagraphRun.addCarriageReturn();//回车键
        title37ParagraphRun.setText("      1) 10.*.*.17在网内产生六千万次的ping包，其中与10.*.*.57以和10.*.*.58两台主机分别产生一千多万的ping包。");
        title37ParagraphRun.addCarriageReturn();//回车键
        title37ParagraphRun.setText("      2) 网内存在不少数量的主机与外网甚至境外主机采用冒用DNS协议的行为进行信息交互的现象。");
        title37ParagraphRun.addCarriageReturn();//回车键
        title37ParagraphRun.setText("      因此基于当前非常盛行的供应链攻击手法及安全防护形势，建议对以上主机进行排查的同时加大网内关键主机/服务器所安装软件/应用的审查力度并加强针对内网主机发起的网络链接的安全防护。");
        title37ParagraphRun.addCarriageReturn();//回车键


        //-----------------------------------------总结建议end-------------------------------------------------------



        // 10、输出到word文档
        FileOutputStream fos = new FileOutputStream("D:\\cvas.docx");
        document.write(fos); // 导出word

        // 11、关闭流
        fos.close();
        document.close();
    }
}
