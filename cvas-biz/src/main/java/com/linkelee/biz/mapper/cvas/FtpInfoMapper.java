package com.linkelee.biz.mapper.cvas;

import com.linkelee.api.model.cvas.Dnsinfo;
import com.linkelee.api.model.cvas.Ftpinfo;
import com.linkelee.biz.archiver.ArchiverMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FtpInfoMapper extends ArchiverMapper<Ftpinfo> {

}
