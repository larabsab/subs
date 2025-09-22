package com.example.subscription.domain;

public final class BusinessRules {
    private BusinessRules() {}

    // User Story 1
    public static final double MIN_APPROVAL_AVERAGE = 7.0;
    public static final int CREDITS_PER_APPROVED_COURSE = 3;
    public static final int PREMIUM_THRESHOLD_COMPLETED = 12;
    public static final int PREMIUM_BONUS_VOUCHERS = 1;
    public static final int PREMIUM_BONUS_COINS = 3;

    // User Story 2
    public static final int COINS_PER_CREDIT = 3; // 3 moedas -> 1 crédito
}
