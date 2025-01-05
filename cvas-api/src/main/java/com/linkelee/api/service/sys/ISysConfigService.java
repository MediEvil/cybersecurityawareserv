package com.linkelee.api.service.sys;

import com.baomidou.mybatisplus.extension.service.IService;
import com.linkelee.api.model.sys.SysConfig;
import com.linkelee.api.util.PageUtils;


import java.util.Map;

/**
 * 系统配置信息
 *
 * @author rjt
 */
public interface ISysConfigService extends IService<SysConfig> {

	PageUtils queryPage(Map<String, Object> params);
	
	/**
	 * 保存配置信息
	 */
	public void saveConfig(SysConfig config);
	
	/**
	 * 更新配置信息
	 */
	public void update(SysConfig config);
	
	/**
	 * 根据key，更新value
	 */
	public void updateValueByKey(String key, String value);
	
	/**
	 * 删除配置信息
	 */
	public void deleteBatch(Long[] ids);
	
	/**
	 * 根据key，获取配置的value值
	 * 
	 * @param key           key
	 */
	public String getValue(String key);
	
	/**
	 * 根据key，获取value的Object对象
	 * @param key    key
	 * @param clazz  Object对象
	 */
	public <T> T getConfigObject(String key, Class<T> clazz);
	
}
