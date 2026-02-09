package com.sky;

import com.sky.bean.TableInfo;
import com.sky.builder.BuildBase;
import com.sky.builder.BuildPojo;
import com.sky.builder.BuildQuery;
import com.sky.builder.BuildTable;

import java.util.List;

/**
 * @ClassName RunApplication
 * @Description 启动类
 *
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/2/1 0:57
 */
public class RunApplication {
    public static void main(String[] args) {
        //读表
        List<TableInfo> tableInfos = BuildTable.getTables();

        //创建基础类
        BuildBase.execute();

        //循环创建pojo,query
        for(TableInfo tableInfo : tableInfos){
            //创建pojo
            BuildPojo.execute(tableInfo);

            //创建query
            BuildQuery.execute(tableInfo);
        }
    }
}
