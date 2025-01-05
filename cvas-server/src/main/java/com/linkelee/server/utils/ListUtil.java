package com.linkelee.server.utils;

import com.linkelee.api.response.cvas.GetServerMapAllResponse;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static javax.swing.UIManager.get;

public class ListUtil {


    /**
     * 循环遍历list将Millisecond字段第一条赋值为1，
     * 其后赋值为当前SniffTime减掉前一个元素的SniffTime（抓包时间差）
     *
     * @return
     */
    public static List<GetServerMapAllResponse> timeList(List list) {

        List<GetServerMapAllResponse> smtpMapList = new ArrayList<>();
        smtpMapList = list;
        for (int i = 0; i <= smtpMapList.size() - 1; i++) {
            if (i == 0) {
                smtpMapList.get( i ).setMillisecond( 1 );
            } else {
                //String类型时间转时间戳
                SimpleDateFormat format = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss.ssssss" );
                int t1 = 0, t2 = 0;
                try {
                    Date dateStart = format.parse( smtpMapList.get( i ).getSniffTime() );
                    Date datEnd = format.parse( smtpMapList.get( i - 1 ).getSniffTime() );
                    t1 = (int) (dateStart.getTime() / 1000);
                    t2 = (int) (datEnd.getTime() / 1000);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (t1 == t2) {
                    smtpMapList.get( i ).setMillisecond( 1 );
                } else {
                    smtpMapList.get( i ).setMillisecond( t1 - t2 );
                }
            }
        }
        return smtpMapList;
    }

    /**
     * 若返回的经度大于-30，则-180返回，否则+180返回
     * src_longitude  源经度
     * dstLongitude  目标经度
     */
    public static List<GetServerMapAllResponse> longitudeSrcDstList(List list) {

        List<GetServerMapAllResponse> smtpMapList = new ArrayList<>();
        smtpMapList = list;
        int a = 180;

        for (int i = 0; i <= smtpMapList.size() - 1; i++) {
            //判定处理SrcLongitude
            if (-30 < Float.valueOf( smtpMapList.get( i ).getSrcLongitude() )) {
                Float b = Float.valueOf( smtpMapList.get( i ).getSrcLongitude() );
                smtpMapList.get( i ).setSrcLongitude( String.valueOf( b - a ) );
            } else {
                Float b = Float.valueOf( smtpMapList.get( i ).getSrcLongitude() );
                smtpMapList.get( i ).setSrcLongitude( String.valueOf( b + a ) );
            }
            //判定处理dstLongitude
            if (-30 < Float.valueOf( smtpMapList.get( i ).getDstLongitude() )) {
                Float b = Float.valueOf( smtpMapList.get( i ).getDstLongitude() );
                smtpMapList.get( i ).setDstLongitude( String.valueOf( b - a ) );
            } else {
                Float b = Float.valueOf( smtpMapList.get( i ).getDstLongitude() );
                smtpMapList.get( i ).setDstLongitude( String.valueOf( b + a ) );
            }

        }
        return smtpMapList;
    }

    //经度单独处理
    public static String longitude(String longitudeLy) {
        String longitude = longitudeLy;
        int a = 180;
        if (-30 < Float.valueOf( longitude )) {
            Float b = Float.valueOf( longitude );
            longitude = String.valueOf( b - a );
        } else {
            Float b = Float.valueOf( longitude );
            longitude = String.valueOf( b + a );
        }
        return longitude;
    }


}
