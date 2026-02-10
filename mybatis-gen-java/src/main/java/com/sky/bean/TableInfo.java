package com.sky.bean;

import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @ClassName TableInfo
 * @Description 表信息类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 19:30
 */
@Data
public class TableInfo implements Serializable {
    /**
     * 表名
     */
    private String tableName;

    /**
     * bean名称
     */
    private String beanName;

    /**
     * 参数名称
     */
    private String beanParamName;

    /**
     * 表注释
     */
    private String comment;

    /**
     * 字段信息
     */
    private List<FieldInfo> fieldList;

    /**
     * 唯一索引集合
     */
    private Map<String,List<FieldInfo>> keyIndexMap;

    /**
     * 是否存在date类型
     */
    private Boolean haveDate;

    /**
     * 是否存在时间类型
     */
    private Boolean haveDateTime;

    /**
     *是否存在BigDecimal类型
     */
    private Boolean haveBigDecimal;
}
