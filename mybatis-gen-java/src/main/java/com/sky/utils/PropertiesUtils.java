package com.sky.utils;

import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @ClassName PropertiesUtils
 * @Description 读取配置文件
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 0:37
 */
public class PropertiesUtils {

    private static final Properties properties = new Properties();
    private static final Map<String, String> propertyMap = new ConcurrentHashMap<>();

    static {
        InputStream inputStream = null;
        try {
            inputStream = PropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties");
            properties.load(inputStream);

            for (Object object : properties.keySet()) {
                String key = (String) object;
                propertyMap.put(key, properties.getProperty(key));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 按key获取属性值
     * @param key 属性键
     * @return 属性值
     */
    public static String getProperty(String key) {
        return propertyMap.get(key);
    }
}
