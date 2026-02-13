package com.fsad.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Java Full Stack";
    private String dateOfCompletion = "2024";

    @Override
    public String toString() {
        return "Certification [id=" + id +
               ", name=" + name +
               ", date=" + dateOfCompletion + "]";
    }
}
