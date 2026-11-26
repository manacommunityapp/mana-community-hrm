package com.manacommunity.hrm.dto;

import lombok.Data;

@Data
public class CheckInRequest {
    private Double latitude;
    private Double longitude;
    private String deviceId;
    private String source;
}
