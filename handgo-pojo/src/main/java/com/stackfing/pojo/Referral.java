package com.stackfing.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.util.Date;

/**
 * 推荐实体类
 */
@Entity
@Data
public class Referral {

    @Id
    @GeneratedValue
    private Long id;

    // 推荐人ID
    private Long referrerId;

    // 被推荐人ID
    private Long refereeId;

    // 推荐码
    private String referralCode;

    // 推荐时间
    private Date referralTime;

    // 奖励状态（0:未奖励, 1:已奖励）
    private Integer rewardStatus = 0;
}
