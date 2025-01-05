package com.linkelee.server.controller.sys;



import com.linkelee.api.annotation.SysLogSave;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.sys.SysConfig;
import com.linkelee.api.service.sys.ISysConfigService;
import com.linkelee.api.util.PageUtils;
import com.linkelee.api.util.ValidatorUtils;
import com.linkelee.server.controller.base.AbstractController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 系统配置信息
 *
 * @author rjt
 */
@RestController
@RequestMapping("/sys/config")
public class SysConfigControler extends AbstractController {
	@Autowired
	private ISysConfigService sysConfigService;
	
	/**
	 * 所有配置列表
	 */
	@GetMapping("/list")
	@RequiresPermissions("sys:config:list")
	public JsonResult list(@RequestParam Map<String, Object> params){
		PageUtils page = sysConfigService.queryPage(params);
		return JsonResult.ok().put("page", page);
	}
	
	
	/**
	 * 配置信息
	 */
	@GetMapping("/info/{id}")
	@RequiresPermissions("sys:config:info")
	public JsonResult info(@PathVariable("id") Long id){
		SysConfig config = sysConfigService.getById(id);
		return JsonResult.ok().put("config", config);
	}
	
	/**
	 * 保存配置
	 */
	@SysLogSave("保存配置")
	@PostMapping("/save")
	@RequiresPermissions("sys:config:save")
	public JsonResult save(@RequestBody SysConfig config){
		ValidatorUtils.validateEntity(config);
		sysConfigService.saveConfig(config);
		
		return JsonResult.ok();
	}
	
	/**
	 * 修改配置
	 */
	@SysLogSave("修改配置")
	@PostMapping("/update")
	@RequiresPermissions("sys:config:update")
	public JsonResult update(@RequestBody SysConfig config){
		ValidatorUtils.validateEntity(config);
		sysConfigService.update(config);
		return JsonResult.ok();
	}
	
	/**
	 * 删除配置
	 */
	@SysLogSave("删除配置")
	@PostMapping("/delete")
	@RequiresPermissions("sys:config:delete")
	public JsonResult delete(@RequestBody Long[] ids){
		sysConfigService.deleteBatch(ids);
		return JsonResult.ok();
	}

}
