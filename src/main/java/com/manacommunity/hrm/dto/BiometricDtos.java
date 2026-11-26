package com.manacommunity.hrm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BiometricDtos {

    public enum BiometricPersonType {
        RESIDENT,
        DOMESTIC_STAFF,
        VENDOR_WORKER,
        SECURITY_GUARD,
        STAFF
    }

    public enum AccessDecision {
        GRANTED_OPEN,
        DENIED_UNENROLLED,
        DENIED_OUTSIDE_HOURS,
        DENIED_REVOKED,
        DENIED_LOCKDOWN
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class KioskAttendanceRequest {
        @NotBlank(message = "Turnstile identifier is required")
        private String turnstileIdentifier;

        @NotBlank(message = "Face embedding hash is required")
        private String faceEmbeddingHash;

        @NotNull(message = "Confidence score is required")
        private BigDecimal confidenceScore;

        private String punchType; // CLOCK_IN, CLOCK_OUT, GATE_ACCESS, VISITOR_CHECKIN
        private String snapshotUrl;
        private Boolean isLivenessVerified;
        private LocalDateTime deviceTimestamp;
    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VerifyFaceResult {
        private String turnstileIdentifier;
        private AccessDecision decision;
        private boolean relayUnlock;
        private int relayUnlockDurationMs;
        private String personName;
        private BiometricPersonType personType;
        private String unitNumber;
        private BigDecimal confidenceScore;
        private String message;
    }
}
