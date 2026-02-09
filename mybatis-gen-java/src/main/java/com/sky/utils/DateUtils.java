package com.sky.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @ClassName DateUtils
 * @Description 日期处理类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/2 23:16
 */
public class DateUtils {
    private static final Logger logger = LoggerFactory.getLogger(DateUtils.class);

    public static final String YYYY_MM_DD = "yyyy-MM-dd";
    public static final String YYYYMMDD = "yyyyMMdd";
    public static final String _YYYYMMDD = "yyyy/MM/dd";
    public static final String YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String YYYY_MM_DD_HH_MM = "yyyy/MM/dd HH:mm";

    public static String format(Date date,String patten){
        return new SimpleDateFormat(patten).format(date);
    }

    public static Date parse(String date,String patten) {
        try {
            return new SimpleDateFormat(patten).parse(date);
        } catch (ParseException e) {
            logger.error("日期转换异常：{}",e.getMessage());
        }
        return null;
    }
}
