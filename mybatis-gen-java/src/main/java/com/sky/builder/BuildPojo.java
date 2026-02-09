package com.sky.builder;

import com.sky.bean.FieldInfo;
import com.sky.bean.TableInfo;
import com.sky.constants.Constants;
import com.sky.utils.DateUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * @ClassName BuildPojo
 * @Description 生成pojo
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 23:12
 */
public class BuildPojo {

    private static final Logger logger = LoggerFactory.getLogger(BuildPojo.class);

    public static void execute(TableInfo tableInfo) {
        File folder = new File(Constants.PATH_POJO);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File pojoFile = new File(folder, tableInfo.getBeanName() + ".java");

        OutputStream outputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedWriter bufferedWriter = null;
        try {
            outputStream = new FileOutputStream(pojoFile);
            outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            //所属包名
            bufferedWriter.write("package " + Constants.PACKAGE_POJO + ";");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //导包
            bufferedWriter.write("import java.io.Serializable;");
            bufferedWriter.newLine();
            bufferedWriter.write("import lombok.AllArgsConstructor;");
            bufferedWriter.newLine();
            bufferedWriter.write("import lombok.Data;");
            bufferedWriter.newLine();
            bufferedWriter.write("import lombok.NoArgsConstructor;");
            bufferedWriter.newLine();
            if (tableInfo.getHaveDate() || tableInfo.getHaveDateTime()) {
                bufferedWriter.write("import java.util.Date;");
                bufferedWriter.newLine();
                bufferedWriter.write(Constants.BEAN_DATE_FORMAT_CLASS);
                bufferedWriter.newLine();
                bufferedWriter.write(Constants.BEAN_DATE_UNFORMAT_CLASS);
                bufferedWriter.newLine();
            }
//            logger.info("是否存在日期：{}",tableInfo.getHaveDate());
//            logger.info("是否存在日期：{}",tableInfo.getHaveDateTime());
//            logger.info("是否存在浮点数：{}",tableInfo.getHaveDateTime());
            if (tableInfo.getHaveBigDecimal()) {
                bufferedWriter.write("import java.math.BigDecimal;");
                bufferedWriter.newLine();
            }
            for (FieldInfo field : tableInfo.getFieldList()) {
                if (ArrayUtils.contains(Constants.IGNORE_BEAN_TO_JSON_FIELD.split(","), field.getPropertyName())) {
                    bufferedWriter.write(Constants.IGNORE_BEAN_TO_JSON_CLASS);
                    bufferedWriter.newLine();
                    break;
                }
            }
            for (FieldInfo field : tableInfo.getFieldList()) {
                if(ArrayUtils.contains(Constants.DATE_LIST,field.getSqlType()) || ArrayUtils.contains(Constants.DATE_TIME_LIST,field.getSqlType())){
                    bufferedWriter.write("import " + Constants.PACKAGE_ENUMS + ".DateTimePatternEnum;");
                    bufferedWriter.newLine();
                    bufferedWriter.write("import " + Constants.PACKAGE_UTILS + ".DateUtils;");
                    bufferedWriter.newLine();
                    break;
                }
            }
            bufferedWriter.newLine();

            //类注释
            BuildComment.createClassComment(bufferedWriter, tableInfo);

            //类注解
            bufferedWriter.write("@Data");
            bufferedWriter.newLine();
            bufferedWriter.write("@AllArgsConstructor");
            bufferedWriter.newLine();
            bufferedWriter.write("@NoArgsConstructor");
            bufferedWriter.newLine();

            //类定义语句
            bufferedWriter.write("public class " + tableInfo.getBeanName() + " implements Serializable {");
            bufferedWriter.newLine();

            //类属性定义
            for (FieldInfo field : tableInfo.getFieldList()) {
                bufferedWriter.newLine();
                //类属性注释
                BuildComment.createFieldComment(bufferedWriter, field);

                //类属性注解
                //datetime的序列化与反序列化注解
                if (ArrayUtils.contains(Constants.DATE_TIME_LIST, field.getSqlType())) {
                    bufferedWriter.write("\t" + String.format(Constants.BEAN_DATE_FORMAT_EXPRESSION, DateUtils.YYYY_MM_DD_HH_MM_SS));
                    bufferedWriter.newLine();
                    bufferedWriter.write("\t" + String.format(Constants.BEAN_DATE_UNFORMAT_EXPRESSION, DateUtils.YYYY_MM_DD_HH_MM_SS));
                    bufferedWriter.newLine();
                }
                //date的序列化与反序列化注解
                if (ArrayUtils.contains(Constants.DATE_LIST, field.getSqlType())) {
                    bufferedWriter.write("\t" + String.format(Constants.BEAN_DATE_FORMAT_EXPRESSION, DateUtils.YYYY_MM_DD));
                    bufferedWriter.newLine();
                    bufferedWriter.write("\t" + String.format(Constants.BEAN_DATE_UNFORMAT_EXPRESSION, DateUtils.YYYY_MM_DD));
                    bufferedWriter.newLine();
                }
                //忽略属性的注解
                if (ArrayUtils.contains(Constants.IGNORE_BEAN_TO_JSON_FIELD.split(","), field.getPropertyName())) {
                    bufferedWriter.write("\t" + Constants.IGNORE_BEAN_TO_JSON_EXPRESSION);
                    bufferedWriter.newLine();
                }

                bufferedWriter.write("\t" + "private " + field.getJavaType() + " " + field.getPropertyName() + ";");
                bufferedWriter.newLine();
            }

            //toString方法重写
            StringBuilder sb = new StringBuilder();
            for (FieldInfo field : tableInfo.getFieldList()) {
                String properName = field.getPropertyName();
                if(ArrayUtils.contains(Constants.DATE_TIME_LIST,field.getSqlType())){
                    properName = "DateUtils.format(" + properName + ", DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())";
                }else if(ArrayUtils.contains(Constants.DATE_LIST,field.getSqlType())){
                    properName = "DateUtils.format(" + properName + ", DateTimePatternEnum.YYYY_MM_DD.getPattern())";
                }

                sb.append(field.getComment()).append(":\"")
                        .append(" + ")
                        .append("(")
                        .append(field.getPropertyName())
                        .append(" == null ? ")
                        .append("\"空\" : ")
                        .append(properName)
                        .append(")")
                        .append(" + ");
                sb.append("\", ");
            }
            String ans = sb.substring(0, sb.lastIndexOf("+") - 1);
            ans = "\"" + ans;

            bufferedWriter.newLine();
            bufferedWriter.write("\t" + "@Override");
            bufferedWriter.newLine();
            bufferedWriter.write("\t" + "public String toString() {");
            bufferedWriter.newLine();
            bufferedWriter.write("\t\t" + "return ");
            bufferedWriter.write(ans);
            bufferedWriter.write(";");
            bufferedWriter.newLine();
            bufferedWriter.write("\t" + "}");
            bufferedWriter.newLine();

            //类结尾语句
            bufferedWriter.write("}");
            bufferedWriter.flush();

        } catch (Exception e) {
            logger.error("创建pojo失败！" + e.getMessage());
        } finally {
            //关流：先创建的后关闭
            if (bufferedWriter != null) {
                try {
                    bufferedWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }


    }
}
