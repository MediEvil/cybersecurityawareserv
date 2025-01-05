package com.linkelee.server.controller.word;

import org.apache.poi.util.Units;
import org.apache.poi.xddf.usermodel.chart.*;
import org.apache.poi.xwpf.usermodel.XWPFChart;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

/**
 * @version 1.0.0
 * @Description: poi生成饼图
 * @Date: 2022/04/20 19:20
 * @Copyright
 */
public class PieChart  {

    public static void CreatePieChart(XWPFDocument document, String chartTitle, String dataTitle ,String[] xAxisData,Integer[] yAxisData) throws Exception {

        // 2、创建chart图表对象,抛出异常
        XWPFChart chart = document.createChart(15 * Units.EMU_PER_CENTIMETER, 10 * Units.EMU_PER_CENTIMETER);
        // 3、图表相关设置
        chart.setTitleText(chartTitle); // 图表标题
        chart.setTitleOverlay(false); // 图例是否覆盖标题

        // 4、图例设置
        XDDFChartLegend legend = chart.getOrAddLegend();
        legend.setPosition(LegendPosition.TOP); // 图例位置:上下左右

        // 5、X轴(分类轴)相关设置:饼图中的图例显示
//        String[] xAxisData = new String[]{
//                "2021-01", "2021-02", "2021-03", "2021-04", "2021-05", "2021-06",
//                "2021-07", "2021-08", "2021-09", "2021-10", "2021-11", "2021-12",
//        };
        XDDFCategoryDataSource xAxisSource = XDDFDataSourcesFactory.fromArray(xAxisData); // 设置分类数据
        // 6、Y轴(值轴)相关设置:饼图中的圆形显示
//        Integer[] yAxisData = new Integer[]{
//                10, 35, 21, 46, 79, 88,
//                39, 102, 71, 28, 99, 57
//        };
        XDDFNumericalDataSource<Integer> yAxisSource = XDDFDataSourcesFactory.fromArray(yAxisData); // 设置值数据

        // 7、创建饼图对象,饼状图不需要X,Y轴,只需要数据集即可
        XDDFPieChartData pieChart = (XDDFPieChartData) chart.createData(ChartTypes.PIE, null, null);

        // 8、加载饼图数据集
        XDDFPieChartData.Series pieSeries = (XDDFPieChartData.Series) pieChart.addSeries(xAxisSource, yAxisSource);
        pieSeries.setTitle(dataTitle, null); // 系列提示标题

        // 9、绘制饼图
        chart.plot(pieChart);

    }
}
