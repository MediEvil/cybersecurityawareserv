package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.cvas.Icmpinfo;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.IcmpInfoMapper;
import org.springframework.stereotype.Component;

@Component
public class IcmpInfoArchiver extends AbstractTableArchiver<IcmpInfoMapper, Icmpinfo> implements TableArchiver {
}
