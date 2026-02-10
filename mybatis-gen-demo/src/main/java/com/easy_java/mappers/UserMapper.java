package com.easy_java.mappers;

import org.apache.ibatis.annotations.Param;

/**
 * @ClassName UserMapper
 * @Description 用户信息表的Mapper接口
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/02/10 22:06
 */
public interface UserMapper<T, P> extends BaseMapper {

	/**
	 * 根据Email查询
	 */
	T selectByEmail(@Param("email") String email);

	/**
	 * 根据Email更新
	 */
	Integer updateByEmail(@Param("bean") T t, @Param("email") String email);

	/**
	 * 根据Email删除
	 */
	Integer deleteByEmail(@Param("email") String email);

	/**
	 * 根据UserId查询
	 */
	T selectByUserId(@Param("userId") String userId);

	/**
	 * 根据UserId更新
	 */
	Integer updateByUserId(@Param("bean") T t, @Param("userId") String userId);

	/**
	 * 根据UserId删除
	 */
	Integer deleteByUserId(@Param("userId") String userId);

}