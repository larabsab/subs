package com.example.subscription.bdd.steps;


import com.example.subscription.bdd.World;
import com.example.subscription.domain.PlanType;
import com.example.subscription.domain.Student;
import com.example.subscription.service.SubscriptionService;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class SubscriptionSteps {

    @Autowired
    private World world;

    @Autowired
    private SubscriptionService service;

    // GIVEN genérico usado por vários cenários
    @Given("a BASIC student named {string} with {int} completed courses and {int} credits")
    public void a_basic_student_named_with_completed_and_credits(String name, Integer completed, Integer credits) {
        world.student = Student.basic(name);
        world.student.setCompletedCourses(completed);
        world.student.addCredits(credits);
    }

    // WHENs de progresso/benefícios
    @When("the student finishes a course with average {double}")
    public void finishes_course_with_average(Double avg) {
        service.registerCourseCompletion(world.student, avg);
    }

    @When("the month closes and the student is top contributor")
    public void month_closes_top_contributor() {
        service.closeMonth(world.student, true);
    }

    // THENs genéricos (singular/plural)
    @Then("the student should have {int} completed course")
    @Then("the student should have {int} completed courses")
    public void should_have_completed_courses(Integer expected) {
        assertEquals(expected.intValue(), world.student.getCompletedCourses());
    }

    @Then("the student should have {int} credit")
    @Then("the student should have {int} credits")
    public void should_have_credits(Integer expected) {
        assertEquals(expected.intValue(), world.student.getCredits());
    }

    @Then("the student should have {int} voucher and {int} coins")
    public void should_have_voucher_and_coins(Integer vouchers, Integer coins) {
        assertEquals(vouchers.intValue(), world.student.getVouchers());
        assertEquals(coins.intValue(), world.student.getCoins());
    }

    @Then("the student plan should be {word}")
    public void plan_should_be(String plan) {
        assertEquals(PlanType.valueOf(plan), world.student.getPlan());
    }
}
