package com.linkelee.biz.service.sys;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.linkelee.api.model.sys.SysUserRole;
import com.linkelee.api.service.sys.ISysUserRoleService;
import com.linkelee.api.util.MapUtils;
import com.linkelee.biz.mapper.sys.SysUserRoleMapper;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * 用户与角色对应关系
 *
 * @author rjt
 */
@Service("sysUserRoleService")
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements ISysUserRoleService {

	@Override
	public void saveOrUpdate(Long userId, List<Long> roleIdList) {
		//先删除用户与角色关系
		this.removeByMap(new MapUtils().put("user_id", userId));

		if(roleIdList == null || roleIdList.size() == 0){
			return ;
		}

		//保存用户与角色关系
		for(Long roleId : roleIdList){
			SysUserRole SysUserRole = new SysUserRole();
			SysUserRole.setUserId(userId);
			SysUserRole.setRoleId(roleId);

			this.save(SysUserRole);
		}
	}

	@Override
	public List<Long> queryRoleIdList(Long userId) {
		return baseMapper.queryRoleIdList(userId);
	}

	@Override
	public int deleteBatch(Long[] roleIds){
		return baseMapper.deleteBatch(roleIds);
	}

	@Override
	public SysUserRole queryRoleByUserId(Long currUserId){
		return baseMapper.queryRoleByUserId( currUserId);
	}
}
