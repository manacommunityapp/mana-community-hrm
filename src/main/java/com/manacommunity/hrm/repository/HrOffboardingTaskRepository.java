package com.manacommunity.hrm.repository;

import com.manacommunity.hrm.entity.HrOffboardingTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HrOffboardingTaskRepository extends JpaRepository<HrOffboardingTask, Long> {
    List<HrOffboardingTask> findByEmployeeIdOrderByDueDateAsc(Long employeeId);
    List<HrOffboardingTask> findByOrganizationIdAndIsCompletedFalse(Long organizationId);
}
