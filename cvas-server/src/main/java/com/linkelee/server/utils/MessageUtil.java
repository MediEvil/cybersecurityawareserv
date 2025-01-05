package com.linkelee.server.utils;


import com.alibaba.fastjson.JSONObject;
import com.linkelee.api.model.base.JsonResult;

import java.util.HashMap;
import java.util.Map;

public class MessageUtil {
    final static String  accountSid="7991c8ab4789c598dc96dd79e3e8fe3e";
    final static String  authToken="4b57a60467abef8620436785865e2afe";
    final static String  appId="6825013fe7ca4ca49122a742d445e195";
    //final static String  templateId="462953";
    final static String  apiUrl="https://open.ucpaas.com/ol/sms/sendsms";
    public static Map<String, Object> sendSms(String mobile,String templateId,String msg) {
        Map<String, Object> paramsMap = new HashMap<String, Object>();
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("sid",accountSid);
            jsonObject.put("token", authToken);
            jsonObject.put("appid",appId);
            jsonObject.put("templateid", templateId);
            jsonObject.put("param",msg );
            jsonObject.put("mobile", mobile);
            jsonObject.put("uid", "");
            String body = jsonObject.toJSONString();
            System.out.println("body = " + body);
            //发送短信
            String result = HttpClientUtil.postJson(apiUrl, body, null);
            //保存到手机验证码表
            paramsMap=StringUtil.aLibabaJson(result);
        } catch (Exception e) {
            return JsonResult.error("调用短信接口出现问题");
        }
        paramsMap.put("telNum",msg.split(",")[0]);
        return paramsMap;
    }

    public static void main(String[] args) {
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		String url = apiUrl;
		int random=(int)((Math.random()*9+1)*100000);
		String tel="15041145483";
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("sid", "7991c8ab4789c598dc96dd79e3e8fe3e");
		jsonObject.put("token", "4b57a60467abef8620436785865e2afe");
		jsonObject.put("appid", "6825013fe7ca4ca49122a742d445e195");
		jsonObject.put("templateid", "462953");
		jsonObject.put("param",random+",60");
		jsonObject.put("mobile",tel );
		String body = jsonObject.toJSONString();
		System.out.println("body = " + body);
		String result = HttpClientUtil.postJson(url, body, null);
		paramsMap=StringUtil.aLibabaJson(result);
		if("000000".equals(paramsMap.get("code"))){

		}
    }
}
