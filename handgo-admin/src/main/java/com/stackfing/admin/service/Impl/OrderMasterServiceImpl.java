package com.stackfing.admin.service.Impl;

import com.stackfing.admin.repository.CustomerRepository;
import com.stackfing.admin.repository.MembershipLevelRepository;
import com.stackfing.admin.repository.OrderMasterRepository;
import com.stackfing.admin.service.OrderMasterService;
import com.stackfing.pojo.Customer;
import com.stackfing.pojo.MembershipLevel;
import com.stackfing.pojo.OrderMaster;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderMasterServiceImpl implements OrderMasterService {

    @Autowired
    private OrderMasterRepository orderMasterRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private MembershipLevelRepository membershipLevelRepository;

    @Override
    public void updateUserMembership(Long customerId) {
        // Calculate total consumption
        BigDecimal totalConsumption = calculateTotalConsumption(customerId);

        // Get customer
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return;
        }

        // Get all enabled membership levels sorted by priority
        List<MembershipLevel> membershipLevels = membershipLevelRepository.findByIsEnableTrueOrderByPriorityDesc();
        if (membershipLevels.isEmpty()) {
            return;
        }

        // Determine the highest membership level the customer qualifies for
        String highestLevelName = "普通会员";
        for (MembershipLevel level : membershipLevels) {
            if (totalConsumption.compareTo(level.getMinConsumption()) >= 0) {
                highestLevelName = level.getLevelName();
                break;
            }
        }

        // Update customer's membership level
        customer.setMembershipLevel(highestLevelName);
        customer.setTotalConsumption(totalConsumption);
        customerRepository.save(customer);
    }

    @Override
    public BigDecimal calculateTotalConsumption(Long customerId) {
        return orderMasterRepository.calculateTotalConsumption(customerId);
    }

    @Override
    public List<OrderMaster> findByCustomerId(Long customerId) {
        return orderMasterRepository.findByCustomerId(customerId);
    }

    @Override
    public OrderMaster save(OrderMaster orderMaster) {
        return orderMasterRepository.save(orderMaster);
    }
}
