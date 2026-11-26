package com.manacommunity.hrm.dto;

import com.manacommunity.hrm.enums.AttendanceStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class AttendanceResponse {
    private LocalDate date;
    private LocalTime firstCheckIn;
    private LocalTime lastCheckOut;
    private Integer totalWorkMinutes;
    private AttendanceStatus status;
    private Integer overtimeMinutes;
    private Boolean overtimeApproved;
    private String remarks;
}
