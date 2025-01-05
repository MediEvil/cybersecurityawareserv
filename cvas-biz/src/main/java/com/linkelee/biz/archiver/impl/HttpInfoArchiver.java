package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.cvas.Httpinfo;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.HttpInfoMapper;
import org.springframework.stereotype.Component;

@Component
public class HttpInfoArchiver extends AbstractTableArchiver<HttpInfoMapper, Httpinfo> implements TableArchiver {
}
