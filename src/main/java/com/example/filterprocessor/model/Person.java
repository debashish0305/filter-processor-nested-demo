package com.example.filterprocessor.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Person {
    private String name;
    private int age;
    private Address address;
    private List<String> hobbies;
    private List<Order> orders;
    private List<Contact> contacts;
}
