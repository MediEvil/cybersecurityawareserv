package com.linkelee.biz.archiver.impl;

import com.linkelee.api.model.cvas.Dnsinfo;
import com.linkelee.biz.archiver.AbstractTableArchiver;
import com.linkelee.biz.archiver.TableArchiver;
import com.linkelee.biz.mapper.cvas.DnsInfoMapper;
import org.springframework.stereotype.Component;

@Component
public class DnsInfoArchiver extends AbstractTableArchiver<DnsInfoMapper, Dnsinfo> implements TableArchiver {
}
