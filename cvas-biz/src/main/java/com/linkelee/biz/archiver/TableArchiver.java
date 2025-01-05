package com.linkelee.biz.archiver;

public interface TableArchiver {

    void renameTable();

    void createNewTable();

    //todo: 迁移表过程中损耗的数据量相比总数据量可以先忽略不计，未来有时间再补上
    void moveExtraData();

    void archive();
}
