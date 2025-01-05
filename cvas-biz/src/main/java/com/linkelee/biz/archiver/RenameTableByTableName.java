package com.linkelee.biz.archiver;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import org.apache.ibatis.mapping.MappedStatement;

public class RenameTableByTableName extends AbstractMethod {

    public static String methodName = "renameTableByTableName";
    public static String methodSql = "<script>\nALTER TABLE %s RENAME TO ${tableName}\n</script>";

    @Override
    public MappedStatement injectMappedStatement(Class<?> mapperClass, Class<?> modelClass, TableInfo tableInfo) {
        return addUpdateMappedStatement(
            mapperClass,
            modelClass,
            methodName,
            languageDriver.createSqlSource(
                configuration,
                String.format(methodSql, tableInfo.getTableName()),
                modelClass)
        );
    }
}
