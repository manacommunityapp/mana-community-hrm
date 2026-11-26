package com.manacommunity.hrm.repository;

import com.manacommunity.hrm.entity.HrAsset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HrAssetRepository extends JpaRepository<HrAsset, Long> {
    Page<HrAsset> findByOrganizationId(Long orgId, Pageable pageable);
    Page<HrAsset> findByOrganizationIdAndStatus(Long orgId, String status, Pageable pageable);
}
