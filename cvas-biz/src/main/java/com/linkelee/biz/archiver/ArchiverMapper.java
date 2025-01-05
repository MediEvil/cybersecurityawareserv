package com.linkelee.biz.archiver;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

public interface ArchiverMapper<T> extends BaseMapper<T> {

    void renameTableByTableName(@Param("tableName") String tableName);

    void createNewTableByTableName(@Param("toTableName") String toTableName, @Param("fromTableName")String fromTableName);
}
