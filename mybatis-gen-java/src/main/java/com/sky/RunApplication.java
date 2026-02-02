package com.sky;

import com.sky.bean.TableInfo;
import com.sky.builder.BuildPojo;
import com.sky.builder.BuildTable;

import java.util.List;

/**
 * @ClassName RunApplication
 * @Description 启动类
 * @Author skyswerly
 * @Date 2026/2/1 0:57
 */
public class RunApplication {
    public static void main(String[] args) {
        //读表
        List<TableInfo> tableInfos = BuildTable.getTables();

        //循环创建pojo
        for(TableInfo tableInfo : tableInfos){
            BuildPojo.execute(tableInfo);
        }
    }
}
