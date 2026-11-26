package com.manacommunity.hrm.repository;
import com.manacommunity.hrm.entity.HrInterview;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HrInterviewRepository extends JpaRepository<HrInterview, Long> {
    List<HrInterview> findByApplicantId(Long applicantId);
    List<HrInterview> findByOrganizationIdAndInterviewerId(Long orgId, Long interviewerId);
}
