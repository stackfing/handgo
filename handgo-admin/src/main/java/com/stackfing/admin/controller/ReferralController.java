package com.stackfing.admin.controller;

import com.stackfing.admin.service.ReferralService;
import com.stackfing.pojo.Referral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/referral")
public class ReferralController {

    @Autowired
    private ReferralService referralService;

    @GetMapping("/generate-code")
    public String generateReferralCode(@RequestParam Long userId) {
        return referralService.generateReferralCode(userId);
    }

    @PostMapping("/record")
    public void recordReferral(@RequestBody Referral referral) {
        referralService.recordReferral(referral);
    }

    @GetMapping("/list")
    public List<Referral> getReferralList(@RequestParam Long userId) {
        return referralService.getReferralList(userId);
    }

    @GetMapping("/record")
    public Referral getReferralRecord(@RequestParam Long referrerId, @RequestParam Long refereeId) {
        return referralService.getReferralRecord(referrerId, refereeId);
    }

    @PostMapping("/reward")
    public boolean rewardReferrer(@RequestParam Long referrerId) {
        return referralService.rewardReferrer(referrerId);
    }
}
