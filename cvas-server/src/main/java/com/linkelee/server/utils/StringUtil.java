package com.linkelee.server.utils;

import java.math.BigDecimal;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

/**
 * 字符串处理工具类
 * @author zhaojian
 *
 */
public class StringUtil {

	/**
	 * 字符串模糊处理
	 * @param txt
	 * @return
	 */
	public static String blurred(String txt){
		StringBuffer returnvalue = new StringBuffer();
		if(!"".equals(txt) && txt!=null){
			//默认将字符1/3中间位置字符串变为*号
			for (int i = 0; i < txt.length(); i++) {
				if(i<txt.length()/3 || i>txt.length()/3*2){
					returnvalue.append(txt.substring(i, i+1));
				}else{
					returnvalue.append("*");
				}
			}
		}
		return returnvalue.toString();
	}
	
	/**
	 * 字符串舍位
	 * @param str 字符串 
	 * @param lenght 保存位数
	 * @return
	 */
	public static BigDecimal truncation(String str,int lenght){
		if(!"".equals(str) && str!=null){
			BigDecimal returnvalue = new BigDecimal(str).setScale(lenght,BigDecimal.ROUND_DOWN);
			return returnvalue;
		}else{
			return new BigDecimal("0");
		}
	}
	
	/**
	 * 首字母变大写
	 * @param str
	 * @return
	 */
	public static String firstLetterToUpper(String str){
		char[] array = str.toCharArray();
		array[0] -= 32;
		return String.valueOf(array);
	}
	
	public static JSONObject aLibabaJson(String str) {
		JSONObject object = JSON.parseObject(str);
		return object;
	}
}
