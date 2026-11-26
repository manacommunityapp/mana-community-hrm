package com.manacommunity.hrm.repository;

import com.manacommunity.hrm.entity.HrExpenseItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HrExpenseItemRepository extends JpaRepository<HrExpenseItem, Long> {
    List<HrExpenseItem> findByExpenseClaimId(Long claimId);
}
