package com.sky.bean;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName FieldInfo
 * @Description 字段信息类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 19:41
 */
@Data
public class FieldInfo  implements Serializable {
    /**
     * 字段名称
     */
    private String fieldName;

    /**
     * bean属性名称
     */
    private String propertyName;

    /**
     * 字段的数据库类型
     */
    private String sqlType;

    /**
     * 字段的javabean类型
     */
    private String javaType;

    /**
     * 字段注释
     */
    private String comment;

    /**
     * 字段是否自增长
     */
    private Boolean isAutoIncrement;
}
