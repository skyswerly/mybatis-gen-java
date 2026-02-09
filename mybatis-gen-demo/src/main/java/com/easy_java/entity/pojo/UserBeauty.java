package com.easy_java.entity.pojo;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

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
public class UserBeauty implements Serializable {

	/**
	 * 自增ID
	 */
	private Integer id;

	/**
	 * 邮箱
	 */
	private String email;

	/**
	 * 用户ID
	 */
	@JsonIgnore
	private String userId;

	/**
	 * 0：未使用；1：已使用
	 */
	@JsonIgnore
	private Integer status;

	@Override
	public String toString() {
		return "自增ID:" + (id == null ? "空" : id) + ", 邮箱:" + (email == null ? "空" : email) + ", 用户ID:" + (userId == null ? "空" : userId) + ", 0：未使用；1：已使用:" + (status == null ? "空" : status);
	}
}