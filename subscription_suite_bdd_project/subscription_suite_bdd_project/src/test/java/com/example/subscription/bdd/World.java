package com.example.subscription.bdd;

import org.springframework.stereotype.Component;
import io.cucumber.spring.ScenarioScope;

import com.example.subscription.domain.Student;

@Component
@ScenarioScope
public class World {
    public Student student;
    public Exception error;
}
