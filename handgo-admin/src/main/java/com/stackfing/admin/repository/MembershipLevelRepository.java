package com.stackfing.admin.repository;

import com.stackfing.pojo.MembershipLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface MembershipLevelRepository extends JpaRepository<MembershipLevel, Long> {

    @Query("SELECT ml FROM MembershipLevel ml WHERE ml.minConsumption <= ?1 ORDER BY ml.priority DESC")
    List<MembershipLevel> findEligibleLevels(BigDecimal totalConsumption);

    List<MembershipLevel> findByIsEnableTrueOrderByPriorityDesc();
}
