package com.manacommunity.hrm.repository;
import com.manacommunity.hrm.entity.HrAppraisalForm;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface HrAppraisalFormRepository extends JpaRepository<HrAppraisalForm, Long> {
    Optional<HrAppraisalForm> findByEmployeeIdAndAppraisalCycleId(Long employeeId, Long cycleId);
    List<HrAppraisalForm> findByAppraisalCycleId(Long cycleId);
    List<HrAppraisalForm> findByReviewerIdAndStatus(Long reviewerId, String status);
}
