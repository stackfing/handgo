package com.stackfing.admin.repository;

import com.stackfing.pojo.OrderDetail;
import com.stackfing.pojo.OrderMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OrderMasterRepository extends JpaRepository<OrderMaster, Long> {

    @Query("SELECT SUM(od.price * od.total) FROM OrderMaster om JOIN OrderDetail od ON om.orderId = od.orderId WHERE om.customerId = ?1 AND om.status = 1")
    BigDecimal calculateTotalConsumption(Long customerId);

    List<OrderMaster> findByCustomerId(Long customerId);
}
