package com.stackfing.admin.service.Impl;

import com.stackfing.admin.repository.ReferralRepository;
import com.stackfing.admin.service.ReferralService;
import com.stackfing.pojo.Referral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * 推荐服务实现类
 */
@Service
public class ReferralServiceImpl implements ReferralService {

    @Autowired
    private ReferralRepository referralRepository;

    @Override
    public String generateReferralCode(Long userId) {
        // TODO: Implement logic to generate referral code for the specific user
        return UUID.randomUUID().toString().substring(0, 8);
    }

    @Override
    public void recordReferral(Referral referral) {
        referralRepository.save(referral);
    }

    @Override
    public List<Referral> getReferralList(Long referrerId) {
        return referralRepository.findByReferrerId(referrerId);
    }

    @Override
    public Referral getReferralRecord(Long referrerId, Long refereeId) {
        // TODO: Implement logic to get referral record with both referrerId and refereeId
        return referralRepository.findByRefereeId(refereeId);
    }

    @Override
    public boolean rewardReferrer(Long referrerId) {
        // TODO: Implement referral reward logic
        return true;
    }
}
