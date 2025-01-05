package com.linkelee.biz.archiver;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import org.apache.ibatis.mapping.MappedStatement;

public class CreateNewTableByTableName extends AbstractMethod {

    public static String methodName = "createNewTableByTableName";
    public static String methodSql = "<script>\nCREATE TABLE ${toTableName} LIKE ${fromTableName}\n</script>";

    @Override
    public MappedStatement injectMappedStatement(Class<?> mapperClass, Class<?> modelClass, TableInfo tableInfo) {
        return addUpdateMappedStatement(
            mapperClass,
            modelClass,
            methodName,
            languageDriver.createSqlSource(
                configuration,
                methodSql,
                modelClass)
        );
    }
}
