package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.archiver.IcmpinfoKJ;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.IcmpinfoKuajingMapper;
import org.springframework.stereotype.Component;

@Component
public class IcmpinfoKuajingArchiver extends AbstractTableArchiver<IcmpinfoKuajingMapper, IcmpinfoKJ> implements TableArchiver {
}
