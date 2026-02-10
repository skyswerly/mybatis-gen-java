package com.sky.constants;

import com.sky.utils.PropertiesUtils;

import java.util.Map;

/**
 * @ClassName Constants
 * @Description 常量类：读取配置信息中的常量
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 19:51
 */
public class Constants {

    public static Boolean IGNORE_TABLE_PREFIX;

    public static String SUFFIX_BEAN_QUERY;
    public static String SUFFIX_BEAN_QUERY_FUZZY;
    public static String SUFFIX_BEAN_QUERY_TIME_START;
    public static String SUFFIX_BEAN_QUERY_TIME_END;
    public static String SUFFIX_MAPPERS;

    //sql-java类型映射map
    public static final Map<String, String> SQL_TO_JAVA_TYPE_MAP;

    //sql特殊类型列表
    public static final String[] DATE_LIST = {"date"};
    public static final String[] DATE_TIME_LIST = {"datetime","timestamp"};
    public static final String[] DECIMAL_LIST = {"decimal","double","float"};
    public static final String[] STRING_LIST = {"char","varchar","text","mediumtext","longtext"};

    //package
    public static String PACKAGE_BASE;
    public static String PACKAGE_POJO;
    public static String PACKAGE_QUERY;
    public static String PACKAGE_UTILS;
    public static String PACKAGE_ENUMS;
    public static String PACKAGE_MAPPERS;

    //path
    public static String PATH_BASE;
    public static String PATH_JAVA = "java";
    public static String PATH_RESOURCES = "resources/";
    public static String PATH_POJO;
    public static String PATH_QUERY;
    public static String PATH_UTILS;
    public static String PATH_ENUMS;
    public static String PATH_MAPPERS;

    //作者名称
    public static String AUTHOR_NAME;

    //需要忽略的属性
    public static String IGNORE_BEAN_TO_JSON_FIELD;
    public static String IGNORE_BEAN_TO_JSON_EXPRESSION;
    public static String IGNORE_BEAN_TO_JSON_CLASS;

    //日期序列化与反序列化
    public static String BEAN_DATE_FORMAT_EXPRESSION;
    public static String BEAN_DATE_FORMAT_CLASS;
    public static String BEAN_DATE_UNFORMAT_EXPRESSION;
    public static String BEAN_DATE_UNFORMAT_CLASS;

    static {

        IGNORE_BEAN_TO_JSON_FIELD = PropertiesUtils.getProperty("ignore.bean.toJson.field");
        IGNORE_BEAN_TO_JSON_EXPRESSION = PropertiesUtils.getProperty("ignore.bean.toJson.expression");
        IGNORE_BEAN_TO_JSON_CLASS = PropertiesUtils.getProperty("ignore.bean.toJson.class");

        BEAN_DATE_FORMAT_EXPRESSION = PropertiesUtils.getProperty("bean.date.format.expression");
        BEAN_DATE_FORMAT_CLASS = PropertiesUtils.getProperty("bean.date.format.class");
        BEAN_DATE_UNFORMAT_EXPRESSION = PropertiesUtils.getProperty("bean.date.unformat.expression");
        BEAN_DATE_UNFORMAT_CLASS = PropertiesUtils.getProperty("bean.date.unformat.class");

        IGNORE_TABLE_PREFIX = Boolean.valueOf(PropertiesUtils.getProperty("ignore.table.prefix"));

        SUFFIX_BEAN_QUERY = PropertiesUtils.getProperty("suffix.bean.query");
        SUFFIX_BEAN_QUERY_FUZZY = PropertiesUtils.getProperty("suffix.bean.query.fuzzy");
        SUFFIX_BEAN_QUERY_TIME_START = PropertiesUtils.getProperty("suffix.bean.query.time.start");
        SUFFIX_BEAN_QUERY_TIME_END = PropertiesUtils.getProperty("suffix.bean.query.time.end");
        SUFFIX_MAPPERS = PropertiesUtils.getProperty("suffix.mappers");

        SQL_TO_JAVA_TYPE_MAP = Map.ofEntries(Map.entry("varchar", "String"),
                Map.entry("char", "String"), Map.entry("text", "String"),
                Map.entry("int", "Integer"), Map.entry("integer", "Integer"),
                Map.entry("bigint", "Long"), Map.entry("double", "Double"),
                Map.entry("float", "Float"), Map.entry("decimal", "BigDecimal"),
                Map.entry("date", "Date"), Map.entry("timestamp", "LocalDateTime"),
                Map.entry("bit", "Boolean"), Map.entry("tinyint", "Integer"),
                Map.entry("longtext","String"),Map.entry("datetime","Date"));

        //定义Package
        PACKAGE_BASE = PropertiesUtils.getProperty("package.base");
        PACKAGE_POJO = PACKAGE_BASE + "." + PropertiesUtils.getProperty("package.pojo");
        PACKAGE_QUERY = PACKAGE_BASE + "." + PropertiesUtils.getProperty("package.query");
        PACKAGE_UTILS = PACKAGE_BASE + "." + PropertiesUtils.getProperty("package.utils");
        PACKAGE_ENUMS = PACKAGE_BASE + "." + PropertiesUtils.getProperty("package.enums");
        PACKAGE_MAPPERS = PACKAGE_BASE + "." + PropertiesUtils.getProperty("package.mappers");

        //定义Path
        PATH_BASE = PropertiesUtils.getProperty("path.base") + PATH_JAVA;
        PATH_POJO = PATH_BASE + "/" + PACKAGE_POJO.replace(".","/");
        PATH_QUERY = PATH_BASE + "/" + PACKAGE_QUERY.replace(".","/");
        PATH_UTILS = PATH_BASE + "/" + PACKAGE_UTILS.replace(".","/");
        PATH_ENUMS = PATH_BASE + "/" + PACKAGE_ENUMS.replace(".","/");
        PATH_MAPPERS = PATH_BASE + "/" + PACKAGE_MAPPERS.replace(".","/");

        //定义作者名称(类注释生成使用)
        AUTHOR_NAME = PropertiesUtils.getProperty("author.name");
    }

    public static void main(String[] args) {
        System.out.println(PACKAGE_BASE);
        System.out.println(PACKAGE_POJO);
        System.out.println(PACKAGE_UTILS);

        System.out.println();

        System.out.println(PATH_BASE);
        System.out.println(PATH_POJO);
        System.out.println(PATH_UTILS);
    }
}
