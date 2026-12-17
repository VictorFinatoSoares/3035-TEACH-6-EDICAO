package com.springboot_aula.spring_boot;

import org.springframework.stereotype.Repository;

@Repository
public class MyRepository {

    private final String NAME_STUDENT = "Victor Finato";

    public String sayHelloForStudents() {
        return "Hello " + NAME_STUDENT;
    }
}
