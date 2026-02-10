package com.easy_java.entity.query;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

/**
 * @ClassName UserQuery
 * @Description 用户信息表查询对象
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/02/10 22:06
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserQuery {

	/**
	 * 用户ID
	 */
	private String userId;

	private String userIdFuzzy;

	/**
	 * 邮箱
	 */
	private String email;

	private String emailFuzzy;

	/**
	 * 昵称
	 */
	private String nickName;

	private String nickNameFuzzy;

	/**
	 * 添加好友验证：0不需要验证；1需要验证
	 */
	private Integer joinType;

	/**
	 * 性别：0女；1男
	 */
	private Integer sex;

	/**
	 * 密码
	 */
	private String password;

	private String passwordFuzzy;

	/**
	 * 个性签名
	 */
	private String personalSignature;

	private String personalSignatureFuzzy;

	/**
	 * 状态
	 */
	private Integer status;

	/**
	 * 创建时间
	 */
	private Date createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 上一次登录时间
	 */
	private Date lastLoginTime;

	private String lastLoginTimeStart;

	private String lastLoginTimeEnd;

	/**
	 * 地区名称
	 */
	private String regionName;

	private String regionNameFuzzy;

	/**
	 * 地区编码
	 */
	private String regionCode;

	private String regionCodeFuzzy;

	/**
	 * 最后离线时间
	 */
	private Long lastOffTime;

}