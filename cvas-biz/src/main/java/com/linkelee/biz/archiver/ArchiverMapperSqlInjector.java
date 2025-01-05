package com.linkelee.biz.archiver;

import com.baomidou.mybatisplus.core.injector.AbstractMethod;
import com.baomidou.mybatisplus.core.injector.DefaultSqlInjector;

import java.util.List;

public class ArchiverMapperSqlInjector extends DefaultSqlInjector {
    @Override
    public List<AbstractMethod> getMethodList() {
        List<AbstractMethod> methodList = super.getMethodList();
        methodList.add(new RenameTableByTableName());
        methodList.add(new CreateNewTableByTableName());
        return methodList;
    }
}
