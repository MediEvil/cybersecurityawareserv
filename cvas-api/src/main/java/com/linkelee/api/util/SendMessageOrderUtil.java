package com.linkelee.api.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SendMessageOrderUtil {

    /**
     * 订单支付成功，发送送到时间短信
     * @return String
     */
    public static String  sendMessageOrderTime(){
        DateFormat format = new SimpleDateFormat("HH:mm:ss");
        String str = "";
        try {
            Date d1 = format.parse(DateUtils.format(new Date(),"HH:mm:ss"));
            Date d2 = format.parse("10:30:00");
            Date d3 = format.parse("16:00:00");
            if (d1.getTime() <= d2.getTime() ) {
                str = "今天12:00";
            } else if(d1.getTime() >d2.getTime() && d1.getTime() <= d3.getTime()){
                str = "今天18:30";
            } else if(d1.getTime()  > d3.getTime()){
                str = "明日12:00";
            } else {
                //go on
            }
        } catch (Exception e){
            //go on
        }
        return str;
    }
}
