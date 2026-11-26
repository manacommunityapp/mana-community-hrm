package com.manacommunity.hrm.repository;

import com.manacommunity.hrm.entity.HrEmploymentHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HrEmploymentHistoryRepository extends JpaRepository<HrEmploymentHistory, Long> {
    List<HrEmploymentHistory> findByEmployeeIdOrderByEffectiveDateDesc(Long employeeId);
    List<HrEmploymentHistory> findByOrganizationIdOrderByEffectiveDateDesc(Long organizationId);
}
