package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.cvas.Ftpinfo;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.FtpInfoMapper;
import org.springframework.stereotype.Component;

@Component
public class FtpInfoArchiver extends AbstractTableArchiver<FtpInfoMapper, Ftpinfo> implements TableArchiver {
}
