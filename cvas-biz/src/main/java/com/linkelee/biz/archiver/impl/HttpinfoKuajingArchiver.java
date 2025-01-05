package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.archiver.HttpinfoKJ;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.HttpinfoKuajingMapper;
import org.springframework.stereotype.Component;

@Component
public class HttpinfoKuajingArchiver extends AbstractTableArchiver<HttpinfoKuajingMapper, HttpinfoKJ> implements TableArchiver {
}
