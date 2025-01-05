package com.linkelee.biz.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.linkelee.api.model.sys.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户与角色对应关系
 *
 * @author rjt
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {
	
	/**
	 * 根据用户ID，获取角色ID列表
	 */
	List<Long> queryRoleIdList(Long userId);


	/**
	 * 根据角色ID数组，批量删除
	 */
	int deleteBatch(Long[] roleIds);

	/**
	 *根据user_id查询角色权限
	 */
	SysUserRole queryRoleByUserId(Long currUserId);
}
