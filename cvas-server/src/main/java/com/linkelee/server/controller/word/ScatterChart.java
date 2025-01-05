package com.linkelee.server.controller.word;

import com.linkelee.api.response.word.AqfxHttpResponse;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTblWidth;

import java.math.BigInteger;
import java.util.List;


public class ScatterChart {

    public static void CreateScatter(XWPFDocument document, List<AqfxHttpResponse> aqfxHttpResponses) throws Exception {

        //工作经历表格
        XWPFTable ComTable = document.createTable();

        //列宽自动分割
        CTTblWidth comTableWidth = ComTable.getCTTbl().addNewTblPr().addNewTblW();
        comTableWidth.setType(STTblWidth.DXA);
        comTableWidth.setW(BigInteger.valueOf(9072));

        //表格第一行
        XWPFTableRow comTableRowOne = ComTable.getRow(0);
        comTableRowOne.getCell(0).setText("时间");
        comTableRowOne.addNewTableCell().setText("外网IP");
        comTableRowOne.addNewTableCell().setText("内网IP");
        comTableRowOne.addNewTableCell().setText("威胁类型");


        for(int i=0 ;i<aqfxHttpResponses.size() ;i++){
            XWPFTableRow comTable = ComTable.createRow();
            comTable.getCell(0).setText(aqfxHttpResponses.get(i).getSniffTime());
            comTable.getCell(1).setText(aqfxHttpResponses.get(i).getDstIp());
            comTable.getCell(2).setText(aqfxHttpResponses.get(i).getSrcIp());
            comTable.getCell(3).setText(aqfxHttpResponses.get(i).getThreatType());
        }


//        //表格第二行
//        XWPFTableRow comTableRowTwo = ComTable.createRow();
//        comTableRowTwo.getCell(0).setText("2022/3/12 7:31");
//        comTableRowTwo.getCell(1).setText("222.186.19.207");
//        comTableRowTwo.getCell(2).setText("10.*.*.2");
//        comTableRowTwo.getCell(3).setText("僵尸网络");


//        //表格第三行
//        XWPFTableRow comTableRowThree = ComTable.createRow();
//        comTableRowThree.getCell(0).setText("2022/3/12 7:31");
//        comTableRowThree.getCell(1).setText("222.186.19.207");
//        comTableRowThree.getCell(2).setText("10.*.*.2");
//        comTableRowThree.getCell(3).setText("僵尸网络");
//
//        //表格第四行
//        XWPFTableRow comTableRowFour = ComTable.createRow();
//        comTableRowFour.getCell(0).setText("2022/3/12 7:31");
//        comTableRowFour.getCell(1).setText("222.186.19.207");
//        comTableRowFour.getCell(2).setText("10.*.*.2");
//        comTableRowFour.getCell(3).setText("僵尸网络");
//
//        //表格第五行
//        XWPFTableRow comTableRowFive = ComTable.createRow();
//        comTableRowFive.getCell(0).setText("2022/3/14 9:28");
//        comTableRowFive.getCell(1).setText("134.209.195.231");
//        comTableRowFive.getCell(2).setText("10.*.*.2");
//        comTableRowFive.getCell(3).setText("僵尸网络");
    }
}

