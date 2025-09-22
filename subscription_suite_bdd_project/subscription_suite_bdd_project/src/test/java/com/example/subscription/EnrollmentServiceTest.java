package com.example.subscription;

import com.example.subscription.domain.EnrollmentException;
import com.example.subscription.domain.PlanType;
import com.example.subscription.domain.Student;
import com.example.subscription.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceTest {

    @Test
    void shouldEnrollConsumingOneCredit() {
        Student s = Student.basic("Ana");
        s.addCredits(2);
        EnrollmentService service = new EnrollmentService();

        service.enroll(s, "ML-101", false);

        assertTrue(s.isEnrolledIn("ML-101"));
        assertEquals(1, s.getCredits());
        assertEquals(PlanType.BASIC, s.getPlan());
    }

    @Test
    void shouldRejectWhenNoCreditsOrVoucher() {
        Student s = Student.basic("Bruno");
        EnrollmentService service = new EnrollmentService();

        EnrollmentException ex = assertThrows(EnrollmentException.class,
                () -> service.enroll(s, "DS-201", false));
        assertEquals("INSUFFICIENT_CREDIT_OR_VOUCHER", ex.getCode());
        assertFalse(s.isEnrolledIn("DS-201"));
    }

    @Test
    void shouldConvertCoinsToCreditsAndEnroll() {
        Student s = Student.basic("Carla");
        s.addCoins(3); // 3 coins -> 1 credit
        EnrollmentService service = new EnrollmentService();

        service.convertCoinsToCredits(s);
        service.enroll(s, "AI-300", false);

        assertTrue(s.isEnrolledIn("AI-300"));
        assertEquals(0, s.getCoins());
        assertEquals(0, s.getCredits());
    }

    @Test
    void shouldUseVoucherWithoutConsumingCredit() {
        Student s = Student.basic("Diego");
        s.addCredits(1);
        s.addVouchers(1);
        EnrollmentService service = new EnrollmentService();

        service.enroll(s, "SEC-101", true); // usa voucher

        assertTrue(s.isEnrolledIn("SEC-101"));
        assertEquals(1, s.getCredits());  // não consumiu
        assertEquals(0, s.getVouchers());
    }

    @Test
    void shouldRejectDuplicateEnrollment() {
        Student s = Student.basic("Eva");
        s.addCredits(2);
        EnrollmentService service = new EnrollmentService();

        service.enroll(s, "ML-101", false);
        EnrollmentException ex = assertThrows(EnrollmentException.class,
                () -> service.enroll(s, "ML-101", false));

        assertEquals("ALREADY_ENROLLED", ex.getCode());
        assertEquals(1, s.getCredits()); // consumiu só uma vez
    }
}
