package com.example.subscription.service;

import org.springframework.stereotype.Service;
import com.example.subscription.domain.Student;

@Service
public class SubscriptionService {

    public void registerCourseCompletion(Student student, double average) {
        student.completeCourse(average);
    }

    public void closeMonth(Student student, boolean isTopContributor) {
        if (isTopContributor) {
            student.grantTopContributorBonus();
        }
    }
}
