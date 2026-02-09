package com.easy_java.entity.pojo;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.easy_java.enums.DateTimePatternEnum;
import com.easy_java.utils.DateUtils;

/**
 * @ClassName User
 * @Description 用户信息表
 * 
 * @Author skyswerly-2818348557@qq.com
 * @Date 2026/02/09 21:49
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {

	/**
	 * 用户ID
	 */
	@JsonIgnore
	private String userId;

	/**
	 * 邮箱
	 */
	private String email;

	/**
	 * 昵称
	 */
	private String nickName;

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

	/**
	 * 个性签名
	 */
	private String personalSignature;

	/**
	 * 状态
	 */
	@JsonIgnore
	private Integer status;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 上一次登录时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lastLoginTime;

	/**
	 * 地区名称
	 */
	private String regionName;

	/**
	 * 地区编码
	 */
	private String regionCode;

	/**
	 * 最后离线时间
	 */
	private Long lastOffTime;

	@Override
	public String toString() {
		return "用户ID:" + (userId == null ? "空" : userId) + ", 邮箱:" + (email == null ? "空" : email) + ", 昵称:" + (nickName == null ? "空" : nickName) + ", 添加好友验证：0不需要验证；1需要验证:" + (joinType == null ? "空" : joinType) + ", 性别：0女；1男:" + (sex == null ? "空" : sex) + ", 密码:" + (password == null ? "空" : password) + ", 个性签名:" + (personalSignature == null ? "空" : personalSignature) + ", 状态:" + (status == null ? "空" : status) + ", 创建时间:" + (createTime == null ? "空" : DateUtils.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())) + ", 上一次登录时间:" + (lastLoginTime == null ? "空" : DateUtils.format(lastLoginTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())) + ", 地区名称:" + (regionName == null ? "空" : regionName) + ", 地区编码:" + (regionCode == null ? "空" : regionCode) + ", 最后离线时间:" + (lastOffTime == null ? "空" : lastOffTime);
	}
}