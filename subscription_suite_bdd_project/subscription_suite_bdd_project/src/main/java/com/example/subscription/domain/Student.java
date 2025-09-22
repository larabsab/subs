package com.example.subscription.domain;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Student {
    private final String name;
    private PlanType plan = PlanType.BASIC;
    private int completedCourses;
    private int credits;
    private int vouchers;
    private int coins;
    private final Set<String> enrolledCourseIds = new HashSet<>();

    private Student(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public static Student basic(String name) { return new Student(name); }

    // getters
    public String getName() { return name; }
    public PlanType getPlan() { return plan; }
    public int getCompletedCourses() { return completedCourses; }
    public int getCredits() { return credits; }
    public int getVouchers() { return vouchers; }
    public int getCoins() { return coins; }

    // helpers p/ testes
    public void setCompletedCourses(int n) { this.completedCourses = n; }
    public void addCredits(int n) { this.credits += n; }
    public void addVouchers(int n) { this.vouchers += n; }
    public void addCoins(int n) { this.coins += n; }
    public void consumeCoins(int amount) {
        if (amount < 0 || amount > coins) throw new IllegalArgumentException("invalid amount");
        this.coins -= amount;
    }

    // ===== User Story 1 =====
    public void completeCourse(double average) {
        if (Double.isNaN(average) || average < 0.0 || average > 10.0) {
            throw new IllegalArgumentException("Average must be between 0.0 and 10.0");
        }
        completedCourses += 1;

        if (average >= BusinessRules.MIN_APPROVAL_AVERAGE) {
            credits += BusinessRules.CREDITS_PER_APPROVED_COURSE;
        }

        if (plan == PlanType.BASIC && completedCourses >= BusinessRules.PREMIUM_THRESHOLD_COMPLETED) {
            plan = PlanType.PREMIUM;
            vouchers += BusinessRules.PREMIUM_BONUS_VOUCHERS;
            coins += BusinessRules.PREMIUM_BONUS_COINS;
        }
    }

    public void grantTopContributorBonus() {
        credits += 1;
    }

    // ===== User Story 2 =====
    public boolean isEnrolledIn(String courseId) {
        return enrolledCourseIds.contains(courseId);
    }

    public void enrollWithCredit(String courseId) {
        if (isEnrolledIn(courseId)) {
            throw new EnrollmentException("ALREADY_ENROLLED", "Student already enrolled in course");
        }
        if (credits <= 0) {
            throw new EnrollmentException("INSUFFICIENT_CREDIT_OR_VOUCHER", "No credits available");
        }
        credits -= 1;
        enrolledCourseIds.add(courseId);
    }

    public void enrollWithVoucher(String courseId) {
        if (isEnrolledIn(courseId)) {
            throw new EnrollmentException("ALREADY_ENROLLED", "Student already enrolled in course");
        }
        if (vouchers <= 0) {
            throw new EnrollmentException("INSUFFICIENT_CREDIT_OR_VOUCHER", "No voucher available");
        }
        vouchers -= 1;
        enrolledCourseIds.add(courseId);
    }
}
