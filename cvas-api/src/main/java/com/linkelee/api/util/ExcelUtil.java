//package com.linkelee.api.util;
//
//import org.apache.poi.hssf.usermodel.HSSFCellStyle;
//import org.apache.poi.hssf.usermodel.HSSFRichTextString;
//import org.apache.poi.hssf.usermodel.HSSFWorkbook;
//import org.apache.poi.ss.usermodel.*;
//
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.List;
//
//public class ExcelUtil {
//
//    public static final String STORE_PATH = "./sms/";
//    /**
//     *Excel导出
//     */
//    public static String outPut(String title , List<String> list) {
//        Workbook wb = new HSSFWorkbook(); // 定义一个新的工作簿
//        Sheet sheet = wb.createSheet("第一个Sheet页");  // 创建第一个Sheet页
//        Row row = sheet.createRow(0); // 创建一个行
//        row.setHeightInPoints(30);//设置这一行的高度
//        String[] titleArray = title.split(",");
//        for(int i = 0 ; i<titleArray.length ; i ++){
//            createCellFirst(wb, row, (short) i, HSSFCellStyle.ALIGN_FILL, HSSFCellStyle.VERTICAL_CENTER, titleArray[i]);//既在中间又在下边
//        }
//        for (int i = 0; i <list.size(); i++) {
//            row = sheet.createRow(i+1); // 创建一个行
//            String[] contentArray =list.get(i).split(",");
//            for(int j = 0 ; j < contentArray.length ;j++){
//                createCellFirst(wb, row, (short) j, HSSFCellStyle.ALIGN_FILL, HSSFCellStyle.VERTICAL_CENTER, contentArray[j]);
//            }
//        }
//        SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");//设置日期格式
//        String fileName = df.format(new Date())+ (int) (1 + Math.random() * 10000) + ".xls";
//        String filePath = STORE_PATH + fileName;
//        FileOutputStream fileOut = null;
//        try {
//            fileOut = new FileOutputStream(filePath);
//            wb.write(fileOut);
//        } catch (IOException e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                fileOut.close();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//        return fileName;
//    }
//
//    private static void createCellFirst(Workbook wb, org.apache.poi.ss.usermodel.Row row, short column, short halign, short valign, String content) {
//        Cell cell = row.createCell(column);  // 创建单元格
//        cell.setCellValue(new HSSFRichTextString(content));  // 设置值
//        CellStyle cellStyle = wb.createCellStyle(); // 创建单元格样式
//        cellStyle.setAlignment(halign);  // 设置单元格水平方向对其方式
//        cellStyle.setVerticalAlignment(valign); // 设置单元格垂直方向对其方式
//        cell.setCellStyle(cellStyle); // 设置单元格样式
//    }
//}
