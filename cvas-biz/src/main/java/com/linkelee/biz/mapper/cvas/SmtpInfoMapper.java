package com.linkelee.biz.mapper.cvas;

import com.linkelee.api.model.cvas.Icmpinfo;
import com.linkelee.api.model.cvas.Smtpinfo;
import com.linkelee.biz.archiver.ArchiverMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SmtpInfoMapper extends ArchiverMapper<Smtpinfo> {

}
