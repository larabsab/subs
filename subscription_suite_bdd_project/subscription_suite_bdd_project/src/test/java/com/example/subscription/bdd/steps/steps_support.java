package com.example.subscription.bdd.steps;

import com.example.subscription.bdd.World;
import com.example.subscription.domain.Student;

final class steps_support {
    private steps_support() {}
    static void basicStudent(World world, String name, int completed, int credits) {
        world.student = Student.basic(name);
        world.student.setCompletedCourses(completed);
        world.student.addCredits(credits);
    }
}
