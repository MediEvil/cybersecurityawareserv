package com.linkelee.api.model.oss;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 文件上传
 *
 * @author rjt
 */
@Data
@TableName("sys_oss")
public class SysOss implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@TableId
	private Long id;
	//URL地址
	private String url;
	//创建时间
	private Date createDate;
	/**
	 * APP固定值，方便计算
	 */
	@TableField(exist = false)
	private String fileName;

}
