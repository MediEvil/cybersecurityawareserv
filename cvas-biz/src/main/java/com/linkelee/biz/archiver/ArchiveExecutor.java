package com.linkelee.biz.archiver;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ArchiveExecutor {

    private final List<TableArchiver> archivers;

    public void archive() {
        archivers.forEach(TableArchiver::archive);
    }
}
