package com.sky.utils;

/**
 * @ClassName StringUtils
 * @Description 字符串处理工具类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 20:22
 */
public class StringUtils {
    /**
     * 首字母大写转换
     * @param str 待处理字符串
     * @return 目标字符串
     */
    public static String upperCaseFirstLatter(String str){
        if(org.apache.commons.lang3.StringUtils.isEmpty(str)){
            return str;
        }

        return str.substring(0,1).toUpperCase() + str.substring(1);
    }

    /**
     * 首字母小写转换
     * @param str 待处理字符串
     * @return 目标字符串
     */
    public static String lowerCaseFirstLatter(String str){
        if(org.apache.commons.lang3.StringUtils.isEmpty(str)){
            return str;
        }

        return str.substring(0,1).toLowerCase() + str.substring(1);
    }
}
