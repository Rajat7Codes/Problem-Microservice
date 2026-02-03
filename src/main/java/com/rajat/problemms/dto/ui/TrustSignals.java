package com.rajat.problemms.dto.ui;

public record TrustSignals(
        boolean logoDetected,
        boolean legalTextPresent,
        boolean securityIconsPresent
) {
    public static TrustSignals empty() {
        return new TrustSignals(false, false, false);
    }

    public boolean hasAnySignals() {
        return logoDetected || legalTextPresent || securityIconsPresent;
    }
}


