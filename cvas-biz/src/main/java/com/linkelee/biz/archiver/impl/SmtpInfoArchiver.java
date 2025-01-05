package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.cvas.Smtpinfo;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.SmtpInfoMapper;
import org.springframework.stereotype.Component;

@Component
public class SmtpInfoArchiver extends AbstractTableArchiver<SmtpInfoMapper, Smtpinfo> implements TableArchiver {
}
