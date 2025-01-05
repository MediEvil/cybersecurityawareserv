package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.archiver.Dnsinfonot;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.DnsinfonotMapper;
import org.springframework.stereotype.Component;

@Component
public class DnsinfonotArchiver extends AbstractTableArchiver<DnsinfonotMapper, Dnsinfonot> implements TableArchiver {
}
