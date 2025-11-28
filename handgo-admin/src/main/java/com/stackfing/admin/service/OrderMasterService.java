package com.stackfing.admin.service;

import com.stackfing.pojo.OrderMaster;
import java.math.BigDecimal;
import java.util.List;

public interface OrderMasterService {
    void updateUserMembership(Long customerId);
    BigDecimal calculateTotalConsumption(Long customerId);
    List<OrderMaster> findByCustomerId(Long customerId);
    OrderMaster save(OrderMaster orderMaster);
}
