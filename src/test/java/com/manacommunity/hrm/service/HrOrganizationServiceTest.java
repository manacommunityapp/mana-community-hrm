package com.manacommunity.hrm.service;

import com.manacommunity.hrm.dto.CreateOrganizationRequest;
import com.manacommunity.hrm.dto.OrganizationResponse;
import com.manacommunity.hrm.entity.HrOrganization;
import com.manacommunity.hrm.enums.HrOrganizationType;
import com.manacommunity.hrm.repository.HrBranchRepository;
import com.manacommunity.hrm.repository.HrDepartmentRepository;
import com.manacommunity.hrm.repository.HrDesignationRepository;
import com.manacommunity.hrm.repository.HrOrganizationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HrOrganizationServiceTest {

    @Mock
    private HrOrganizationRepository organizationRepository;

    @Mock
    private HrBranchRepository branchRepository;

    @Mock
    private HrDepartmentRepository departmentRepository;

    @Mock
    private HrDesignationRepository designationRepository;

    @InjectMocks
    private HrOrganizationService organizationService;

    private HrOrganization sampleOrg;

    @BeforeEach
    void setUp() {
        sampleOrg = HrOrganization.builder()
                .id(1L)
                .communityId(100L)
                .organizationName("Mana Facility Management")
                .organizationType(HrOrganizationType.APARTMENT_ASSOCIATION)
                .gstNumber("29AAAAA0000A1Z5")
                .registrationNumber("REG-2024-001")
                .contactEmail("contact@mana.com")
                .contactPhone("9876543210")
                .address("Block A, Main Office")
                .isActive(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void createOrganization_savesAndReturnsResponse() {
        CreateOrganizationRequest request = new CreateOrganizationRequest();
        request.setOrganizationName("Mana Facility Management");
        request.setOrganizationType(HrOrganizationType.APARTMENT_ASSOCIATION);
        request.setGstNumber("29AAAAA0000A1Z5");
        request.setRegistrationNumber("REG-2024-001");
        request.setContactEmail("contact@mana.com");
        request.setContactPhone("9876543210");
        request.setAddress("Block A, Main Office");

        when(organizationRepository.save(any(HrOrganization.class))).thenReturn(sampleOrg);

        OrganizationResponse response = organizationService.createOrganization(100L, request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(100L, response.getCommunityId());
        assertEquals("Mana Facility Management", response.getOrganizationName());
        assertEquals(HrOrganizationType.APARTMENT_ASSOCIATION, response.getOrganizationType());
        verify(organizationRepository).save(any(HrOrganization.class));
    }

    @Test
    void getOrganization_returnsExistingOrg() {
        when(organizationRepository.findByIdAndCommunityId(1L, 100L)).thenReturn(Optional.of(sampleOrg));

        OrganizationResponse response = organizationService.getOrganization(1L, 100L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Mana Facility Management", response.getOrganizationName());
    }

    @Test
    void getOrganization_throwsWhenNotFound() {
        when(organizationRepository.findByIdAndCommunityId(99L, 100L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> organizationService.getOrganization(99L, 100L));
    }

    @Test
    void listOrganizations_returnsListForCommunity() {
        when(organizationRepository.findByCommunityId(100L)).thenReturn(List.of(sampleOrg));

        List<OrganizationResponse> responses = organizationService.listOrganizations(100L);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("Mana Facility Management", responses.get(0).getOrganizationName());
    }
}
