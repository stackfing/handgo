package com.stackfing.admin.service;

import com.stackfing.pojo.Referral;

import java.util.List;

/**
 * 推荐服务接口
 */
public interface ReferralService {
    /**
     * 生成推荐码
     * @param userId 用户ID
     * @return 推荐码
     */
    String generateReferralCode(Long userId);

    /**
     * 记录推荐关系
     * @param referral 推荐信息
     */
    void recordReferral(Referral referral);

    /**
     * 获取推荐列表
     * @param referrerId 推荐人ID
     * @return 推荐列表
     */
    List<Referral> getReferralList(Long referrerId);

    /**
     * 获取推荐记录
     * @param referrerId 推荐人ID
     * @param refereeId 被推荐人ID
     * @return 推荐记录
     */
    Referral getReferralRecord(Long referrerId, Long refereeId);

    /**
     * 奖励推荐人
     * @param referrerId 推荐人ID
     * @return 是否奖励成功
     */
    boolean rewardReferrer(Long referrerId);
}
