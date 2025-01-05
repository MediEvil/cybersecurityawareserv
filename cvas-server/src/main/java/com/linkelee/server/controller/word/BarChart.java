package com.linkelee.server.controller.word;

import org.apache.poi.util.Units;
import org.apache.poi.xddf.usermodel.chart.*;
import org.apache.poi.xwpf.usermodel.XWPFChart;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

/**
 * @version 1.0.0
 * @Description: poi生成柱状图
 * @Date: 2022/04/20 19:20
 * @Copyright
 */
public class BarChart {
    public static void CreateBarChart(XWPFDocument document,String chartTitle,String xTile,String yTitle,String tlTitle,String[] xAxisData,Integer[] yAxisData)  throws Exception {

        // 2、创建chart图表对象,抛出异常
        XWPFChart chart = document.createChart(15 * Units.EMU_PER_CENTIMETER, 10 * Units.EMU_PER_CENTIMETER);

        // 3、图表相关设置
        chart.setTitleText(chartTitle); // 图表标题
        chart.setTitleOverlay(false); // 图例是否覆盖标题

        // 4、图例设置
        XDDFChartLegend legend = chart.getOrAddLegend();
        legend.setPosition(LegendPosition.TOP); // 图例位置:上下左右

        // 5、X轴(分类轴)相关设置
        XDDFCategoryAxis xAxis = chart.createCategoryAxis(AxisPosition.BOTTOM); // 创建X轴,并且指定位置
        xAxis.setTitle(xTile); // x轴标题
//        String[] xAxisData = new String[]{
//                "2021-01", "2021-02", "2021-03", "2021-04", "2021-05", "2021-06",
//                "2021-07", "2021-08", "2021-09", "2021-10", "2021-11", "2021-12",
//        };
        XDDFCategoryDataSource xAxisSource = XDDFDataSourcesFactory.fromArray(xAxisData); // 设置X轴数据

        // 6、Y轴(值轴)相关设置
        XDDFValueAxis yAxis = chart.createValueAxis(AxisPosition.LEFT); // 创建Y轴,指定位置
        yAxis.setTitle(yTitle); // Y轴标题
        yAxis.setCrossBetween(AxisCrossBetween.BETWEEN); // 设置图柱的位置:BETWEEN居中
//        Integer[] yAxisData = new Integer[]{
//                10, 35, 21, 46, 79, 88,
//                39, 102, 71, 28, 99, 57
//        };
        XDDFNumericalDataSource<Integer> yAxisSource = XDDFDataSourcesFactory.fromArray(yAxisData); // 设置Y轴数据

        // 7、创建柱状图对象
        XDDFBarChartData barChart = (XDDFBarChartData) chart.createData(ChartTypes.BAR, xAxis, yAxis);
        barChart.setBarDirection(BarDirection.COL); // 设置柱状图的方向:BAR横向,COL竖向,默认是BAR

        // 8、加载柱状图数据集
        XDDFBarChartData.Series barSeries = (XDDFBarChartData.Series) barChart.addSeries(xAxisSource, yAxisSource);
        barSeries.setTitle(tlTitle, null); // 图例标题

        // 9、绘制柱状图
        chart.plot(barChart);
    }
}
