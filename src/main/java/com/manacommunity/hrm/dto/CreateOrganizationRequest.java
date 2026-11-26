package com.manacommunity.hrm.dto;

import com.manacommunity.hrm.enums.HrOrganizationType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrganizationRequest {

    @NotBlank
    private String organizationName;

    @NotNull
    private HrOrganizationType organizationType;

    private String gstNumber;
    private String registrationNumber;

    @Email(message = "Invalid email format")
    private String contactEmail;

    private String contactPhone;
    private String address;
}
