package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.archiver.DnsinfoKJ;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.DnsinfoKuajingMapper;
import org.springframework.stereotype.Component;

@Component
public class DnsinfoKuajingArchiver extends AbstractTableArchiver<DnsinfoKuajingMapper, DnsinfoKJ> implements TableArchiver {
}
