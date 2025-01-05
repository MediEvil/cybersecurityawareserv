package com.linkelee.api.model.base;

import org.apache.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

/**
 * 返回数据
 *
 * @author rjt
 */
public class JsonResult extends HashMap<String, Object> {
	private static final long serialVersionUID = 1L;

	public JsonResult() {
		put("code", 0);
		put("msg", "success");
	}
	
	public static JsonResult error() {
		return error(HttpStatus.SC_INTERNAL_SERVER_ERROR, "未知异常，请联系管理员");
	}
	
	public static JsonResult error(String msg) {
		return error(HttpStatus.SC_INTERNAL_SERVER_ERROR, msg);
	}
	
	public static JsonResult error(int code, String msg) {
		JsonResult result = new JsonResult();
		result.put("code", code);
		result.put("msg", msg);
		return result;
	}

	public static JsonResult ok(String msg) {
		JsonResult result = new JsonResult();
		result.put("msg", msg);
		return result;
	}
	
	public static JsonResult ok(Map<String, Object> map) {
		JsonResult result = new JsonResult();
		result.putAll(map);
		return result;
	}
	
	public static JsonResult ok() {
		return new JsonResult();
	}

	public JsonResult put(String key, Object value) {
		super.put(key, value);
		return this;
	}
}
