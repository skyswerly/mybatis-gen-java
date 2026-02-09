package com.easy_java.entity.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @ClassName UserBeauty
 * @Description 靓号表
 * 
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/02/09 21:49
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