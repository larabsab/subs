package com.example.subscription;

import com.example.subscription.domain.PlanType;
import com.example.subscription.domain.Student;
import com.example.subscription.service.SubscriptionService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SubscriptionServiceTest {

    @Test
    void shouldGrant3CreditsWhenCourseAverageIsAtLeastSeven() {
        Student s = Student.basic("Ana");
        SubscriptionService service = new SubscriptionService();

        service.registerCourseCompletion(s, 7.5);

        assertEquals(1, s.getCompletedCourses());
        assertEquals(3, s.getCredits());
        assertEquals(PlanType.BASIC, s.getPlan());
    }

    @Test
    void shouldNotGrantCreditsWhenAverageBelowSeven() {
        Student s = Student.basic("Bruno");
        SubscriptionService service = new SubscriptionService();

        service.registerCourseCompletion(s, 6.9);

        assertEquals(1, s.getCompletedCourses());
        assertEquals(0, s.getCredits());
        assertEquals(PlanType.BASIC, s.getPlan());
    }

    @Test
    void shouldGrant1CreditToTopContributorOnMonthClose() {
        Student s = Student.basic("Carla");
        SubscriptionService service = new SubscriptionService();

        service.closeMonth(s, true);

        assertEquals(1, s.getCredits());
    }

    @Test
    void shouldUpgradeToPremiumAt12CompletedCoursesAndGiveVoucherAndCoins() {
        Student s = Student.basic("Diego");
        s.setCompletedCourses(11);
        SubscriptionService service = new SubscriptionService();

        service.registerCourseCompletion(s, 8.0);

        assertEquals(12, s.getCompletedCourses());
        assertEquals(PlanType.PREMIUM, s.getPlan());
        assertEquals(1, s.getVouchers());
        assertEquals(3, s.getCoins());
    }
}
