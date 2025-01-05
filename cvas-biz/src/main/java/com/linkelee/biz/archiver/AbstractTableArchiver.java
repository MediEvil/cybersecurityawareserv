package com.linkelee.biz.archiver;

import cn.hutool.core.annotation.AnnotationUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.linkelee.api.annotation.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import sun.reflect.generics.reflectiveObjects.ParameterizedTypeImpl;

import java.lang.reflect.ParameterizedType;

import static cn.hutool.core.date.DatePattern.PURE_DATE_FORMAT;

@DataSource("slave2")
public abstract class AbstractTableArchiver<M extends ArchiverMapper<T>, T> implements TableArchiver {

    @Autowired
    protected M baseMapper;

    @Override
    public void renameTable() {
        String tableName = getTableName();
        String date = PURE_DATE_FORMAT.format(DateUtil.yesterday());

        this.baseMapper.renameTableByTableName(tableName + "_" + date);
    }

    @Override
    public void createNewTable() {
        String tableName = getTableName();
        String date = PURE_DATE_FORMAT.format(DateUtil.yesterday());

        this.baseMapper.createNewTableByTableName(tableName, tableName + "_" + date);
    }

    @Override
    public void moveExtraData() {

    }

    @Override
    public void archive() {
        renameTable();
        createNewTable();
    }

    private String getTableName() {
        ParameterizedType genericSuperclass = (ParameterizedTypeImpl) getClass().getGenericSuperclass();
        Class<?> TClass = (Class<?>) genericSuperclass.getActualTypeArguments()[1];
        return AnnotationUtil.getAnnotationValue(TClass, TableName.class);
    }

}
