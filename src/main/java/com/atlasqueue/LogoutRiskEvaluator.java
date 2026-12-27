package com.atlasqueue;

public class LogoutRiskEvaluator {
    public enum RiskLevel {
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }

    public static RiskLevel evaluate(double nearestPlayerDistance, int hostileCount, boolean onGround) {
        if (nearestPlayerDistance < 64.0) {
            return RiskLevel.CRITICAL;
        }
        if (hostileCount > 5 || !onGround) {
            return RiskLevel.HIGH;
        }
        if (nearestPlayerDistance < 128.0 || hostileCount > 0) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }
}
