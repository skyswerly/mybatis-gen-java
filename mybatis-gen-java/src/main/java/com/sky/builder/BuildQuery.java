package com.sky.builder;

import com.sky.bean.FieldInfo;
import com.sky.bean.TableInfo;
import com.sky.constants.Constants;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * @ClassName BuildQuery
 * @Description 生成query
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/9 20:59
 */
public class BuildQuery {

    private static final Logger logger = LoggerFactory.getLogger(BuildQuery.class);

    public static void execute(TableInfo tableInfo) {
        File folder = new File(Constants.PATH_QUERY);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String clazzName = tableInfo.getBeanName() + Constants.SUFFIX_BEAN_QUERY;
        File queryFile = new File(folder, clazzName + ".java");

        OutputStream outputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedWriter bufferedWriter = null;
        try {
            outputStream = new FileOutputStream(queryFile);
            outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            //所属包名
            bufferedWriter.write("package " + Constants.PACKAGE_QUERY + ";");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //导包
            bufferedWriter.write("import lombok.AllArgsConstructor;");
            bufferedWriter.newLine();
            bufferedWriter.write("import lombok.Data;");
            bufferedWriter.newLine();
            bufferedWriter.write("import lombok.NoArgsConstructor;");
            bufferedWriter.newLine();
            if (tableInfo.getHaveDate() || tableInfo.getHaveDateTime()) {
                bufferedWriter.write("import java.util.Date;");
                bufferedWriter.newLine();
            }
            if (tableInfo.getHaveBigDecimal()) {
                bufferedWriter.write("import java.math.BigDecimal;");
                bufferedWriter.newLine();
            }
            bufferedWriter.newLine();

            //类注释
            TableInfo clazzCommentInfo = SerializationUtils.clone(tableInfo);
            clazzCommentInfo.setBeanName(clazzCommentInfo.getBeanName() + "Query");
            clazzCommentInfo.setComment(clazzCommentInfo.getComment() + "查询对象");
            BuildComment.createClassComment(bufferedWriter, clazzCommentInfo);

            //类注解
            bufferedWriter.write("@Data");
            bufferedWriter.newLine();
            bufferedWriter.write("@AllArgsConstructor");
            bufferedWriter.newLine();
            bufferedWriter.write("@NoArgsConstructor");
            bufferedWriter.newLine();

            //类定义语句
            bufferedWriter.write("public class " + clazzName + " {");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //类属性定义
            for (FieldInfo field : tableInfo.getFieldList()) {
                //类属性注释
                BuildComment.createFieldComment(bufferedWriter, field);
                bufferedWriter.write("\t" + "private " + field.getJavaType() + " " + field.getPropertyName() + ";");
                bufferedWriter.newLine();
                bufferedWriter.newLine();

                //String类型的参数
                if(ArrayUtils.contains(Constants.STRING_LIST,field.getSqlType())){
                    bufferedWriter.write("\t" + "private " + field.getJavaType() + " " + field.getPropertyName() + Constants.SUFFIX_BEAN_QUERY_FUZZY + ";");
                    bufferedWriter.newLine();
                    bufferedWriter.newLine();
                }

                //日期类型
                if(ArrayUtils.contains(Constants.DATE_LIST,field.getSqlType()) || ArrayUtils.contains(Constants.DATE_TIME_LIST,field.getSqlType())){
                    bufferedWriter.write("\t" + "private String " + field.getPropertyName() + Constants.SUFFIX_BEAN_QUERY_TIME_START + ";");
                    bufferedWriter.newLine();
                    bufferedWriter.newLine();

                    bufferedWriter.write("\t" + "private String " + field.getPropertyName() + Constants.SUFFIX_BEAN_QUERY_TIME_END + ";");
                    bufferedWriter.newLine();
                    bufferedWriter.newLine();
                }
            }

            //类结尾语句
            bufferedWriter.write("}");
            bufferedWriter.flush();

        } catch (Exception e) {
            logger.error("创建query失败！" + e.getMessage());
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
