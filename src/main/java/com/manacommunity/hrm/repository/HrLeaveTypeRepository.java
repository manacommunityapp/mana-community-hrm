package com.manacommunity.hrm.repository;

import com.manacommunity.hrm.entity.HrLeaveType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HrLeaveTypeRepository extends JpaRepository<HrLeaveType, Long> {

    List<HrLeaveType> findByOrganizationIdAndIsActiveTrue(Long organizationId);

    List<HrLeaveType> findByIsCarryForwardTrue();

    Optional<HrLeaveType> findByOrganizationIdAndLeaveTypeNameIgnoreCase(Long organizationId, String leaveTypeName);
}
