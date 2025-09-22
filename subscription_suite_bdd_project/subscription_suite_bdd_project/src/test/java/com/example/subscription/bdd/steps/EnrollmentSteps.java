package com.example.subscription.bdd.steps;

import com.example.subscription.bdd.World;
import com.example.subscription.domain.EnrollmentException;
import com.example.subscription.service.EnrollmentService;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentSteps {

    @Autowired
    private World world;

    @Autowired
    private EnrollmentService service;

    // GIVENs específicos deste contexto
    @Given("a BASIC student named {string} with {int} completed courses and {int} credits and {int} coins")
    public void a_basic_student_with_credits_and_coins(String name, Integer completed, Integer credits, Integer coins) {
        steps_support.basicStudent(world, name, completed, credits);
        world.student.addCoins(coins);
    }

    @Given("a BASIC student named {string} with {int} completed courses and {int} credit and {int} voucher")
    public void a_basic_student_with_one_credit_and_voucher(String name, Integer completed, Integer credit, Integer voucher) {
        steps_support.basicStudent(world, name, completed, credit);
        world.student.addVouchers(voucher);
    }

    // WHENs
    @When("the student enrolls in course {string}")
    public void enrolls_using_credit(String courseId) {
        try { service.enroll(world.student, courseId, false); }
        catch (Exception e) { world.error = e; }
    }

    @When("the student tries to enroll in course {string}")
    public void tries_to_enroll(String courseId) {
        try { service.enroll(world.student, courseId, false); }
        catch (Exception e) { world.error = e; }
    }

    @When("the student enrolls in course {string} using a voucher")
    public void enrolls_using_voucher(String courseId) {
        try { service.enroll(world.student, courseId, true); }
        catch (Exception e) { world.error = e; }
    }

    @When("the student converts coins to credits")
    public void converts_coins_to_credits() {
        service.convertCoinsToCredits(world.student);
    }

    // THENs específicos deste contexto
    @Then("the student should be enrolled in {string}")
    public void should_be_enrolled(String courseId) {
        assertTrue(world.student.isEnrolledIn(courseId));
    }

    @Then("the student should have {int} vouchers")
    public void should_have_vouchers(Integer expected) {
        assertEquals(expected.intValue(), world.student.getVouchers());
    }

    @Then("the student should have {int} coins")
    public void should_have_coins(Integer expected) {
        assertEquals(expected.intValue(), world.student.getCoins());
    }

    @Then("the enrollment should be rejected with {string}")
    public void enrollment_rejected_with(String code) {
        assertNotNull(world.error, "Expected an error");
        assertTrue(world.error instanceof EnrollmentException);
        assertEquals(code, ((EnrollmentException) world.error).getCode());
    }
}
