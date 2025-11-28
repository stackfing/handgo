package com.stackfing.admin.repository;

import com.stackfing.pojo.Referral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, Long> {
    List<Referral> findByReferrerId(Long referrerId);
    Referral findByRefereeId(Long refereeId);
}
