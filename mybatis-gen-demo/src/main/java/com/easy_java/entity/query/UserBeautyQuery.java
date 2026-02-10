package com.easy_java.entity.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName UserBeautyQuery
 * @Description 靓号表查询对象
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/02/10 22:06
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserBeautyQuery {

	/**
	 * 自增ID
	 */
	private Integer id;

	/**
	 * 邮箱
	 */
	private String email;

	private String emailFuzzy;

	/**
	 * 用户ID
	 */
	private String userId;

	private String userIdFuzzy;

	/**
	 * 0：未使用；1：已使用
	 */
	private Integer status;

}