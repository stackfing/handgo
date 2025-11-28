package com.stackfing.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Author: fing
 * @Description:
 * @Date: 下午1:21 18-1-26
 */

@Entity
@Data
public class Customer {

	@Id
	@GeneratedValue
	private Long id;

	private boolean sex;

	private String account;

	private String password;

	private String phoneNumber;

	private String email;

	private int status = 0;

	private Date createTime;

	private Date updateTime;

	private Date lastLogin;

    // 会员等级相关字段
    private String membershipLevel = "普通会员";
    private BigDecimal totalConsumption = BigDecimal.ZERO;
    private Date membershipExpireTime;
    private String referralCode;
}