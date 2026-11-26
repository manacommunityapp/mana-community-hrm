package com.manacommunity.hrm.repository;
import com.manacommunity.hrm.entity.HrTrainingEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HrTrainingEnrollmentRepository extends JpaRepository<HrTrainingEnrollment, Long> {
    List<HrTrainingEnrollment> findByEmployeeId(Long employeeId);
    List<HrTrainingEnrollment> findByTrainingProgramId(Long programId);
    boolean existsByEmployeeIdAndTrainingProgramId(Long employeeId, Long programId);
}
