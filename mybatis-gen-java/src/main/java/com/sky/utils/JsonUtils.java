package com.sky.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;

/**
 * @ClassName JsonUtils
 * @Description Json数据处理
 * @Author skyswerly
 * @Date 2026/2/1 22:10
 */
public class JsonUtils {

    public static String convertObj2Json(Object obj){
        if(obj == null){
            return null;
        }
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect);
    }
}
