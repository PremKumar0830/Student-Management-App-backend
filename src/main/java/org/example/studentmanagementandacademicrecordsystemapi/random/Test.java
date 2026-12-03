package org.example.studentmanagementandacademicrecordsystemapi.random;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class Test {

    private Test2 test2;

    public Test(Test2 test2) {
        this.test2 = test2;
    }
    @PostConstruct
    public void createTest1(){
        test2.create(this);
    }
}
