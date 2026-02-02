package com.sky.builder;

import com.sky.bean.FieldInfo;
import com.sky.bean.TableInfo;
import com.sky.constants.Constants;
import com.sky.utils.JsonUtils;
import com.sky.utils.PropertiesUtils;
import com.sky.utils.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName BuildTable
 * @Description 读表
 * @Author skyswerly
 * @Date 2026/2/1 0:50
 */
public class BuildTable {

    private static final Logger logger = LoggerFactory.getLogger(BuildTable.class);
    private static Connection conn = null;
    private static final String SQL_GET_TABLE_INFO = "SHOW TABLE STATUS";
    private static final String SQL_GET_FIELDS_INFO = "SHOW FULL FIELDS FROM %s";
    private static final String SQL_GET_INDEX_INFO = "SHOW INDEX FROM %s";
    /*
      连接数据库
     */
    static {
        String driverName = PropertiesUtils.getProperty("db.driver.name");
        String url = PropertiesUtils.getProperty("db.url");
        String username = PropertiesUtils.getProperty("db.username");
        String password = PropertiesUtils.getProperty("db.password");
        try {
            Class.forName(driverName);
            conn = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            logger.error("数据库连接失败", e);
        }
    }

    public static List<TableInfo> getTables() {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        //创建表集合
        List<TableInfo> tableInfos = new ArrayList<>();

        try {
            pstmt = conn.prepareStatement(SQL_GET_TABLE_INFO);
            pstmt.execute();
            rs = pstmt.getResultSet();

            while (rs.next()) {
                String tableName = rs.getString("name");
                String comment = rs.getString("comment");
//                logger.info("tableName：{}，comment：{}", tableName, Comment);

                //表处理
                //1.表名前缀处理
                String tableBeanName = tableName;
                if (Constants.IGNORE_TABLE_PREFIX == true) {
                    tableBeanName = tableBeanName.substring(tableBeanName.indexOf("_") + 1);
                }
//                logger.info("{}.tableName:{}",tableName,tableInfo.getTableName());

                //2.表对应javabean名处理（驼峰映射）
                tableBeanName = camelCaseProcess(tableBeanName, true);
//                logger.info("表名{}驼峰映射后：{}",tableInfo.getTableName(),tableInfo.getBeanName());

                //3.表简单属性赋值
                TableInfo tableInfo = new TableInfo();
                tableInfo.setTableName(tableName);
                tableInfo.setBeanName(tableBeanName);
                tableInfo.setComment(comment);
                tableInfo.setBeanParamName(tableBeanName + Constants.SUFFIX_BEAN_PARAM);
//                logger.info("表信息：表名：{}，表beanName：{}，表注释：{}，表BeanParamName：{}",tableName,tableBeanName,comment,tableInfo.getBeanParamName());

                //4.表属性集合赋值与字段判断属性赋值
                List<FieldInfo> fieldInfos = readFieldInfos(tableInfo);
                tableInfo.setFieldList(fieldInfos);
//                logger.info("表：{}", JsonUtils.convertObj2Json(tableInfo));
//                logger.info("字段：{}", JsonUtils.convertObj2Json(fieldInfos));

                //5.表索引集合赋值
                Map<String,List<FieldInfo>> keyIndexMap = readKeyIndexInfo(tableInfo);
                tableInfo.setKeyIndexMap(keyIndexMap);
//                logger.info("表：{}",JsonUtils.convertObj2Json(tableInfo));
//                logger.info("索引：{}", JsonUtils.convertObj2Json(keyIndexMap));

                tableInfos.add(tableInfo);

            }
        } catch (Exception e) {
            logger.error("读取表失败", e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    logger.error("关闭结果集失败", e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    logger.error("关闭PreparedStatement失败", e);
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    logger.error("关闭数据库连接失败", e);
                }
            }
        }

        return tableInfos;
    }

    /**
     * 获取表索引集合
     * @param tableInfo 表信息
     * @return 表索引信息
     */
    private static Map<String, List<FieldInfo>> readKeyIndexInfo(TableInfo tableInfo) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        //创建索引集合
        Map<String, List<FieldInfo>> keyIndexMap = new HashMap<>();

        try {

            //缓存Map
            Map<String, FieldInfo> tempMap = new HashMap<>();
            for(FieldInfo fieldInfo: tableInfo.getFieldList()){
                tempMap.put(fieldInfo.getFieldName(),fieldInfo);
            }

            pstmt = conn.prepareStatement(String.format(SQL_GET_INDEX_INFO,tableInfo.getTableName()));
            pstmt.execute();
            rs = pstmt.getResultSet();

            while (rs.next()) {
                String keyName = rs.getString("key_name");
                String columnName = rs.getString("column_name");
                Integer nonUnique = rs.getInt("non_unique");

                //如果不是唯一索引，跳过该索引
                if(nonUnique.equals(1)){
                    continue;
                }

                //由当前索引名获取字段名集合
                List<FieldInfo> keyFieldList = keyIndexMap.get(keyName);
                //如果当前索引对应的字段集合为空，创建新集合，写入map中
                if(keyFieldList == null){
                    keyFieldList = new ArrayList<>();
                    keyIndexMap.put(keyName,keyFieldList);
                }

                //根据columnName找到对应的fieldInfo，写入集合keyFieldList
                keyFieldList.add(tempMap.get(columnName));
            }
        } catch (Exception e) {
            logger.error("读取索引失败", e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    logger.error("关闭结果集失败", e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    logger.error("关闭PreparedStatement失败", e);
                }
            }
        }
        return keyIndexMap;
    }

    /**
     * 驼峰映射处理
     *
     * @param field                待处理字段
     * @param upperCaseFirstLatter 是否要处理首个字符
     * @return 映射后字段
     */
    private static String camelCaseProcess(String field, Boolean upperCaseFirstLatter) {
        StringBuffer sb = new StringBuffer();
        String[] fs = field.split("_");

        sb.append(upperCaseFirstLatter ? StringUtils.upperCaseFirstLatter(fs[0]) : fs[0]);
        for (int i = 1; i < fs.length; ++i) {
            sb.append(StringUtils.upperCaseFirstLatter(fs[i]));
        }

        return sb.toString();
    }

    /**
     * 获取表字段信息集合，并判断表是否存在日期字段和浮点字段
     * @param tableInfo 表信息
     * @return 表字段信息
     */
    private static List<FieldInfo> readFieldInfos(TableInfo tableInfo){
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        //创建字段集合
        List<FieldInfo> fieldInfos = new ArrayList<>();

        try {
            pstmt = conn.prepareStatement(String.format(SQL_GET_FIELDS_INFO,tableInfo.getTableName()));
            pstmt.execute();
            rs = pstmt.getResultSet();
            while (rs.next()) {
                String field = rs.getString("field");
                String sqlType = rs.getString("type");
                String extra = rs.getString("extra");
                String comment = rs.getString("comment");

                if(sqlType.indexOf("(") > 0){
                    sqlType = sqlType.substring(0,sqlType.indexOf("("));
                }
                String propertyName = camelCaseProcess(field,false);

                FieldInfo fieldInfo = new FieldInfo();
                fieldInfos.add(fieldInfo);
                fieldInfo.setFieldName(field);
                fieldInfo.setSqlType(sqlType);
                fieldInfo.setComment(comment);
                fieldInfo.setIsAutoIncrement("auto_increment".equals(extra));
                fieldInfo.setPropertyName(propertyName);
                fieldInfo.setJavaType(javaTypeProcess(sqlType));

//                logger.info("表名：{}=字段名:{},sql类型：{},是否自增长：{},字段注释：{},java属性名：{},java属性类型：{}",
//                        tableInfo.getTableName(),field,sqlType,fieldInfo.getIsAutoIncrement(),
//                        comment,propertyName,fieldInfo.getJavaType());

                //判断表字段中是否存在日期类型和浮点类型(已经为true不要修改！)
                if(tableInfo.getHaveDate() == null || (!tableInfo.getHaveDate())){
                    tableInfo.setHaveDate(ArrayUtils.contains(Constants.DATE_LIST, sqlType));
                }
                if(tableInfo.getHaveDateTime() == null || (!tableInfo.getHaveDateTime())){
                    tableInfo.setHaveDateTime(ArrayUtils.contains(Constants.DATE_TIME_LIST, sqlType));
                }
                if(tableInfo.getHaveBigDecimal() == null || (!tableInfo.getHaveBigDecimal())){
                    tableInfo.setHaveBigDecimal(ArrayUtils.contains(Constants.DECIMAL_LIST, sqlType));
                }
            }
        } catch (Exception e) {
            logger.error("读取表字段失败", e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    logger.error("关闭结果集失败", e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    logger.error("关闭PreparedStatement失败", e);
                }
            }
        }
        return fieldInfos;
    }

    /**
     * 获取sqlType对应的javaType
     * @param sqlType sql类型
     * @return java类型
     */
    private static String javaTypeProcess(String sqlType){
        if(Constants.SQL_TO_JAVA_TYPE_MAP.containsKey(sqlType)){
            return Constants.SQL_TO_JAVA_TYPE_MAP.get(sqlType);
        }
        throw new RuntimeException("无法识别的sql类型：" + sqlType);
    }

}
