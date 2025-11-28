package com.stackfing.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.math.BigDecimal;

/**
 * 会员等级实体类
 */
@Entity
@Data
public class MembershipLevel {

    @Id
    @GeneratedValue
    private Long id;

    // 等级名称
    private String levelName;

    // 最低消费金额
    private BigDecimal minConsumption;

    // 折扣率
    private BigDecimal discountRate;

    // 客服类型
    private String customerServiceType;

    // 优先级（数字越大优先级越高）
    private Integer priority;

    // 是否启用
    private Boolean isEnable = true;
}
