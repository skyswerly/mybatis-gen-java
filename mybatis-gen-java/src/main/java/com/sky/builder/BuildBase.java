package com.sky.builder;

import com.sky.constants.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @ClassName BuildBase
 * @Description 基础类的生成类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/3 1:24
 */
public class BuildBase {

    private static Logger logger = LoggerFactory.getLogger(BuildBase.class);

    public static void execute(){
        List<String> headInfoList = new ArrayList<>();

        //生成日期枚举类
        headInfoList.add("package " + Constants.PACKAGE_ENUMS + ";");
        build(headInfoList,"DateTimePatternEnum",Constants.PATH_ENUMS);

        //清空headInfoList
        headInfoList.clear();

        //生成工具类
        headInfoList.add("package " + Constants.PACKAGE_UTILS + ";");
        build(headInfoList,"DateUtils", Constants.PATH_UTILS);

        //清空headInfoList
        headInfoList.clear();

        //生成baseMapper
        headInfoList.add("package " + Constants.PACKAGE_MAPPERS + ";");
        build(headInfoList,"BaseMapper", Constants.PATH_MAPPERS);
    }

    private static void build(List<String> headInfoList, String fileName, String outputPath){
        File folder = new File(outputPath);
        if(!folder.exists()){
            folder.mkdirs();
        }
        File javaFile = new File(outputPath,fileName + ".java");

        OutputStream outputStream = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedWriter bufferedWriter = null;

        InputStream inputStream = null;
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;
        try{
            outputStream = new FileOutputStream(javaFile);
            outputStreamWriter = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            String templatePath = Objects.requireNonNull(BuildBase.class.getClassLoader().getResource("template/" + fileName + ".txt")).getPath();
            inputStream = new FileInputStream(templatePath);
            inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            bufferedReader = new BufferedReader(inputStreamReader);

            for(String headInfo : headInfoList){
                bufferedWriter.write(headInfo);
                bufferedWriter.newLine();
                if(headInfo.contains("package")){
                    bufferedWriter.newLine();
                }
            }

            String line = null;
            while((line = bufferedReader.readLine()) != null){
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
            bufferedWriter.flush();

        }catch (Exception e){
            logger.error("生成基础类:{}，失败：{}",fileName,e.getMessage());
        }finally {
            if(bufferedReader != null){
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    logger.error("bufferedReader关闭失败！");
                }
            }
            if(inputStreamReader != null){
                try {
                    inputStreamReader.close();
                } catch (IOException e) {
                    logger.error("inputStreamReader关闭失败！");
                }
            }
            if(inputStream != null){
                try {
                    inputStream.close();
                } catch (IOException e) {
                    logger.error("inputStream关闭失败！");
                }
            }

            if(bufferedWriter != null){
                try {
                    bufferedWriter.close();
                } catch (IOException e) {
                    logger.error("bufferedWriter关闭失败！");
                }
            }
            if(outputStreamWriter != null){
                try {
                    outputStreamWriter.close();
                } catch (IOException e) {
                    logger.error("outputStreamWriter关闭失败！");
                }
            }
            if(outputStream != null){
                try {
                    outputStream.close();
                } catch (IOException e) {
                    logger.error("outputStream关闭失败！");
                }
            }
        }
    }
}
