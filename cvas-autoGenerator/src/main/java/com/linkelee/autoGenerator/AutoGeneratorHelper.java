package com.linkelee.autoGenerator;




import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.converts.MySqlTypeConvert;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

import java.util.ResourceBundle;

public class AutoGeneratorHelper {

    public static final String GENERATOR_PROPERTIES_NAME = "autoGenerator";

    public static final String GENERATOR_DB_URL = "dbUrl";

    public static final String GENERATOR_DB_USER_NAME = "dbuserName";

    public static final String GENERATOR_DB_PASSWORD = "dbpassWord";

    public static final String GENERATOR_DB_TABLE_NAME = "dbtableName";

    public static final String GENERATOR_DB_CODE_DIR = "codedir";

    public static final String GENERATOR_DB_CODE_AUTOR = "codeautor";

    public static final String GENERATOR_DB_CODE_PACKAGE = "codepackage";

    public static final String GENERATOR_DB_CODE_MODEL = "codemodel";

    public static final String MYSQL_DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public static final String CONTROLER_PREFIX_CLASS = "server.controller.";


    public static final String ENTITY_PREFIX_CLASS = "api.model.";

    public static final String MAPPER_PREFIX_CLASS = "biz.mapper.";

    public static final String SERVICE_PREFIX_CLASS = "api.service.";

    public static final String SERVICE_IMPL_PREFIX_CLASS = "biz.service.";

    public static final String ENTITY_SUPER_CLASS = "com.baomidou.mybatisplus.extension.activerecord.Model";

    public static void main(String[] args) {

        // 初始化资源获取器
        ResourceBundle resourceBundle = ResourceBundle.getBundle(GENERATOR_PROPERTIES_NAME);

        // 初始化代码生成器
        AutoGenerator autoGenerator = new AutoGenerator();
        // 配置全局配置
        GlobalConfig globalConfig = new GlobalConfig();
        // 设置代码输出位置
        globalConfig.setOutputDir(resourceBundle.getString(GENERATOR_DB_CODE_DIR));
        // 设置是否可以重写文件
        globalConfig.setFileOverride(true);
        // 设置关闭xml 二级缓存
        globalConfig.setEnableCache(false);
        // XML ResultMap
        globalConfig.setBaseResultMap(true);
        // XML columList
        globalConfig.setBaseColumnList(false);
        // 设置代码创建人
        globalConfig.setAuthor(resourceBundle.getString(GENERATOR_DB_CODE_AUTOR));
        // 设置日期格式
        globalConfig.setDateType(DateType.ONLY_DATE);
        // 设置代码生成器
        autoGenerator.setGlobalConfig(globalConfig);

        // 数据源配置
        DataSourceConfig dataSourceConfig = new DataSourceConfig();
        dataSourceConfig.setDbType(DbType.MYSQL);
        dataSourceConfig.setTypeConvert(new MySqlTypeConvert());
        dataSourceConfig.setDriverName(MYSQL_DRIVER_CLASS);
        dataSourceConfig.setUsername(resourceBundle.getString(GENERATOR_DB_USER_NAME));
        dataSourceConfig.setPassword(resourceBundle.getString(GENERATOR_DB_PASSWORD));
        dataSourceConfig.setUrl(resourceBundle.getString(GENERATOR_DB_URL));
        autoGenerator.setDataSource(dataSourceConfig);

        // 生成策略配置
        // 策略配置
        StrategyConfig strategy = new StrategyConfig();
        strategy.setNaming(NamingStrategy.underline_to_camel);// 表名生成策略
        strategy.setInclude(new String[]{resourceBundle.getString(GENERATOR_DB_TABLE_NAME)}); // 需要生成的表
        strategy.setSuperEntityClass(ENTITY_SUPER_CLASS);
        strategy.setEntityLombokModel(true);
        autoGenerator.setStrategy(strategy);

        // 包配置
        PackageConfig packageConfig = new PackageConfig();
        packageConfig.setParent(resourceBundle.getString(GENERATOR_DB_CODE_PACKAGE));
        String model = resourceBundle.getString(GENERATOR_DB_CODE_MODEL);
        // 控制器包路径
        String controllerPackage = CONTROLER_PREFIX_CLASS + model ;
        // 实体类包路径
        String entityPackage = ENTITY_PREFIX_CLASS + model;
        // xml路径
        String xmlPackage = MAPPER_PREFIX_CLASS + model;
        // mapper路径
        String mapperPackage = MAPPER_PREFIX_CLASS + model;
        // service路径
        String servicePackage = SERVICE_PREFIX_CLASS + model;
        // serviceImpl路径
        String serviceImplPackage = SERVICE_IMPL_PREFIX_CLASS + model;

        packageConfig.setController(controllerPackage);
        packageConfig.setEntity(entityPackage);
        packageConfig.setMapper(mapperPackage);
        packageConfig.setXml(xmlPackage);
        packageConfig.setService(servicePackage);
        packageConfig.setServiceImpl(serviceImplPackage);

        autoGenerator.setPackageInfo(packageConfig);
        autoGenerator.execute();

    }
}
