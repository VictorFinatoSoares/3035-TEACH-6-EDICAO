package com.springboot_aula.spring_boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {

    @Autowired
    private MyRepository myRepository;

    public String sayHello() {
        return this.myRepository.sayHelloForStudents();
    }
}
