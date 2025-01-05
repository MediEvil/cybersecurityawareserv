package com.linkelee.server.controller.sys;


import com.linkelee.api.annotation.SysLogSave;
import com.linkelee.api.enums.MenuTypeEnum;
import com.linkelee.api.exception.OverAllException;
import com.linkelee.api.model.base.JsonResult;
import com.linkelee.api.model.cvas.MapType;
import com.linkelee.api.model.sys.SysMenu;
import com.linkelee.api.service.base.IShiroService;
import com.linkelee.api.service.cvas.MapTypeService;
import com.linkelee.api.service.sys.ISysMenuService;
import com.linkelee.server.controller.base.AbstractController;
import com.linkelee.server.utils.SystemSettings;
import org.apache.commons.lang.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

/**
 * 系统菜单
 *
 * @author rjt
 */
@RestController
@RequestMapping("/sys/menu")
public class SysMenuController extends AbstractController {
	@Autowired
	private MapTypeService  mapTypeService;
	@Autowired
	private SystemSettings systemSettings;
	@Autowired
	private ISysMenuService sysMenuService;
	@Autowired
	private IShiroService shiroService;

	/**
	 * 导航菜单
	 */
	@GetMapping("/nav")
	public JsonResult nav(){
		MapType mapType=mapTypeService.getMapType().get(0);
		String mapUrl="";
		//在线版本地图
		if("1".equals(mapType.getType())){
			mapUrl="common/offline-map/home";
		}
//		//离线版本地图
//		if("2".equals(mapType.getType())){
//			mapUrl="common/offline/index";
//		}
		//离线版本地图
		if("2".equals(mapType.getType())){
			mapUrl="common/offline-map/home";
		}
		List<SysMenu> menuList = sysMenuService.getUserMenuList(getUserId());
		Set<String> permissions = shiroService.getUserPermissions(getUserId());
		return JsonResult.ok().put("menuList", menuList).put("permissions", permissions).put("mapUrl",mapUrl);
	}

	/**
	 * 所有菜单列表
	 */
	@GetMapping("/list")
	@RequiresPermissions("sys:menu:list")
	public List<SysMenu> list(){
		List<SysMenu> menuList = sysMenuService.list();
		for(SysMenu SysMenu : menuList){
			SysMenu parentMenuEntity = sysMenuService.getById(SysMenu.getParentId());
			if(parentMenuEntity != null){
				SysMenu.setParentName(parentMenuEntity.getName());
			}
		}

		return menuList;
	}

	/**
	 * 选择菜单(添加、修改菜单)
	 */
	@GetMapping("/select")
	@RequiresPermissions("sys:menu:select")
	public JsonResult select(){
		//查询列表数据
		List<SysMenu> menuList = sysMenuService.queryNotButtonList();

		//添加顶级菜单
		SysMenu root = new SysMenu();
		root.setMenuId(0L);
		root.setName("一级菜单");
		root.setParentId(-1L);
		root.setOpen(true);
		menuList.add(root);

		return JsonResult.ok().put("menuList", menuList);
	}

	/**
	 * 菜单信息
	 */
	@GetMapping("/info/{menuId}")
	@RequiresPermissions("sys:menu:info")
	public JsonResult info(@PathVariable("menuId") Long menuId){
		SysMenu menu = sysMenuService.getById(menuId);
		return JsonResult.ok().put("menu", menu);
	}

	/**
	 * 保存
	 */
	@SysLogSave("保存菜单")
	@PostMapping("/save")
	@RequiresPermissions("sys:menu:save")
	public JsonResult save(@RequestBody SysMenu menu){
		//数据校验
		verifyForm(menu);

		sysMenuService.save(menu);

		return JsonResult.ok();
	}

	/**
	 * 修改
	 */
	@SysLogSave("修改菜单")
	@PostMapping("/update")
	@RequiresPermissions("sys:menu:update")
	public JsonResult update(@RequestBody SysMenu menu){
		//数据校验
		verifyForm(menu);

		sysMenuService.updateById(menu);

		return JsonResult.ok();
	}

	/**
	 * 删除
	 */
	@SysLogSave("删除菜单")
	@PostMapping("/delete/{menuId}")
	@RequiresPermissions("sys:menu:delete")
	public JsonResult delete(@PathVariable("menuId") long menuId){
		if(menuId <= 31){
			return JsonResult.error("系统菜单，不能删除");
		}

		//判断是否有子菜单或按钮
		List<SysMenu> menuList = sysMenuService.queryListParentId(menuId);
		if(menuList.size() > 0){
			return JsonResult.error("请先删除子菜单或按钮");
		}

		sysMenuService.delete(menuId);

		return JsonResult.ok();
	}

	/**
	 * 验证参数是否正确
	 */
	private void verifyForm(SysMenu menu){
		if(StringUtils.isBlank(menu.getName())){
			throw new OverAllException("菜单名称不能为空");
		}

		if(menu.getParentId() == null){
			throw new OverAllException("上级菜单不能为空");
		}

		//菜单
		if(menu.getType() == MenuTypeEnum.MENU.getValue()){
			if(StringUtils.isBlank(menu.getUrl())){
				throw new OverAllException("菜单URL不能为空");
			}
		}

		//上级菜单类型
		int parentType = MenuTypeEnum.CATALOG.getValue();
		if(menu.getParentId() != 0){
			SysMenu parentMenu = sysMenuService.getById(menu.getParentId());
			parentType = parentMenu.getType();
		}

		//目录、菜单
		if(menu.getType() == MenuTypeEnum.CATALOG.getValue() ||
				menu.getType() == MenuTypeEnum.MENU.getValue()){
			if(parentType != MenuTypeEnum.CATALOG.getValue()){
				throw new OverAllException("上级菜单只能为目录类型");
			}
			return ;
		}

		//按钮
		if(menu.getType() == MenuTypeEnum.BUTTON.getValue()){
			if(parentType != MenuTypeEnum.MENU.getValue()){
				throw new OverAllException("上级菜单只能为菜单类型");
			}
			return ;
		}
	}
}
