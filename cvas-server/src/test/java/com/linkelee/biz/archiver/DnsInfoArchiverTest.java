package com.linkelee.biz.archiver;

import com.linkelee.biz.archiver.impl.DnsInfoArchiver;
import com.linkelee.server.BootSingleApplication;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = BootSingleApplication.class)
public class DnsInfoArchiverTest {

    @Autowired
    private DnsInfoArchiver dnsInfoArchiver;

    @Autowired
    private ArchiveExecutor archiveExecutor;

    @Test
    public void testRenameTable() {
        dnsInfoArchiver.renameTable();
    }

    @Test
    public void testCreateNewTable() {
        dnsInfoArchiver.createNewTable();
    }

    @Test
    public void test() {
        archiveExecutor.archive();
    }
}
