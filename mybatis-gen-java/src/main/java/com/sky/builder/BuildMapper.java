package com.sky.builder;

import com.sky.bean.FieldInfo;
import com.sky.bean.TableInfo;
import com.sky.constants.Constants;
import com.sky.utils.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * @ClassName BuildMapper
 * @Description 创建Mapper
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/10 20:29
 */
public class BuildMapper {

    private static final Logger logger = LoggerFactory.getLogger(BuildMapper.class);

    public static void execute(TableInfo tableInfo) {
        File folder = new File(Constants.PATH_MAPPERS);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String clazzName = tableInfo.getBeanName() + Constants.SUFFIX_MAPPERS;
        File mapperFile = new File(folder, clazzName + ".java");

        OutputStream outputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedWriter bufferedWriter = null;
        try {
            outputStream = new FileOutputStream(mapperFile);
            outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            //所属包名
            bufferedWriter.write("package " + Constants.PACKAGE_MAPPERS + ";");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //导包
            bufferedWriter.write("import org.apache.ibatis.annotations.Param;");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //类注释
            TableInfo clazzCommentInfo = SerializationUtils.clone(tableInfo);
            clazzCommentInfo.setBeanName(clazzCommentInfo.getBeanName() + "Mapper");
            clazzCommentInfo.setComment(clazzCommentInfo.getComment() + "的Mapper接口");
            BuildComment.createClassComment(bufferedWriter, clazzCommentInfo);

            //类定义语句
            bufferedWriter.write("public interface " + clazzName + "<T, P> extends BaseMapper {");
            bufferedWriter.newLine();
            bufferedWriter.newLine();

            //基础方法定义
            Map<String, List<FieldInfo>> keyIndexMap = tableInfo.getKeyIndexMap();
            for (Map.Entry<String, List<FieldInfo>> entry : keyIndexMap.entrySet()) {
                List<FieldInfo> keyFieldInfoList = entry.getValue();

                //获取方法名称
                StringBuilder methodNameSb = new StringBuilder();
                StringBuilder methodParamsSb = new StringBuilder();
                int index = 0;
                for (FieldInfo fieldInfo : keyFieldInfoList) {
                    index++;
                    methodNameSb.append(StringUtils.upperCaseFirstLatter(fieldInfo.getPropertyName()));
                    if (index < keyFieldInfoList.size()) {
                        methodNameSb.append("And");
                    }
                    methodParamsSb.append("@Param(\"")
                            .append(fieldInfo.getPropertyName())
                            .append("\") ").append(fieldInfo.getJavaType())
                            .append(" ").append(fieldInfo.getPropertyName());
                    if (index < keyFieldInfoList.size()) {
                        methodNameSb.append(", ");
                    }
                }

                //查询方法定义
                FieldInfo selectMethodCommentInfo = new FieldInfo();
                selectMethodCommentInfo.setComment("根据" + methodNameSb + "查询");
                BuildComment.createFieldComment(bufferedWriter, selectMethodCommentInfo);
                bufferedWriter.write("\tT selectBy" + methodNameSb + "(" + methodParamsSb + ");");
                bufferedWriter.newLine();
                bufferedWriter.newLine();

                //更新方法定义
                FieldInfo updateMethodCommentInfo = new FieldInfo();
                updateMethodCommentInfo.setComment("根据" + methodNameSb + "更新");
                BuildComment.createFieldComment(bufferedWriter, updateMethodCommentInfo);
                bufferedWriter.write("\tInteger updateBy" + methodNameSb + "(" + "@Param(\"bean\") T t, " + methodParamsSb + ");");
                bufferedWriter.newLine();
                bufferedWriter.newLine();

                //删除方法定义
                FieldInfo deleteMethodCommentInfo = new FieldInfo();
                deleteMethodCommentInfo.setComment("根据" + methodNameSb + "删除");
                BuildComment.createFieldComment(bufferedWriter, deleteMethodCommentInfo);
                bufferedWriter.write("\tInteger deleteBy" + methodNameSb + "(" + methodParamsSb + ");");
                bufferedWriter.newLine();
                bufferedWriter.newLine();
            }

            //类结尾语句
            bufferedWriter.write("}");
            bufferedWriter.flush();

        } catch (Exception e) {
            logger.error("创建mappers失败！" + e.getMessage());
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
