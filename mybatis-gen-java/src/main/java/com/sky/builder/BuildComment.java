package com.sky.builder;

import com.sky.bean.FieldInfo;
import com.sky.bean.TableInfo;
import com.sky.constants.Constants;
import com.sky.utils.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Date;

/**
 * @ClassName BuildComment
 * @Description 注释生成类
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/2 22:50
 */
public class BuildComment {

    private static final Logger logger = LoggerFactory.getLogger(BuildComment.class);

    /**
     * 生成类的注释
     */
    public static void createClassComment(BufferedWriter bufferedWriter, TableInfo tableInfo) {
        try {
            bufferedWriter.write("/**\n" +
                    " * @ClassName " + tableInfo.getBeanName() + "\n" +
                    " * @Description " + tableInfo.getComment() + "\n" +
                    " * " + "\n" +
                    " * @Author " + Constants.AUTHOR_NAME + "\n" +
                    " * @Date " + DateUtils.format(new Date(), DateUtils.YYYY_MM_DD_HH_MM) + "\n" +
                    " */");
            bufferedWriter.newLine();
        } catch (IOException e) {
            logger.error("生成类注释失败！{}", e.getMessage());
        }
    }

    /**
     * 生成属性的注释
     */
    public static void createFieldComment(BufferedWriter bufferedWriter, FieldInfo field) {
        try {
            if (field.getComment() != null) {
                bufferedWriter.write("\t/**\n" +
                        "\t * " + field.getComment() + "\n" +
                        "\t */");
                bufferedWriter.newLine();
            }
        } catch (IOException e) {
            logger.error("生成属性注释失败！{}", e.getMessage());
        }
    }

    /**
     * 生成方法的注释
     */
    public static void createMethodComment(BufferedWriter bufferedWriter) {

    }
}
