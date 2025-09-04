package com.example.filterprocessor;

import com.example.filterprocessor.model.Address;
import com.example.filterprocessor.model.Contact;
import com.example.filterprocessor.model.Order;
import com.example.filterprocessor.model.Person;
import com.example.filterprocessor.processor.FilterProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * DemoRunner implements CommandLineRunner to execute filtering logic on application startup.
 * It creates sample Person data, applies the FilterProcessor, and prints the filtered results.
 *
 * @author debashish
 */
@Component
@RequiredArgsConstructor
public class DemoRunner implements CommandLineRunner {

    private final FilterProcessor filterProcessor;

    @Override
    public void run(String... args) {
        List<Person> persons = Arrays.asList(
                new Person(
                        "Alice", 25, new Address("Bangalore", "India"),
                        Arrays.asList("reading", "music"),
                        Arrays.asList(new Order("O1", 200), new Order("O2", 800)),
                        Arrays.asList(new Contact("email", "alice@gmail.com"), new Contact("phone", "12345"))
                ),
                new Person(
                        "Bob", 35, new Address("Bangalore", "India"),
                        Arrays.asList("cricket", "traveling"),
                        Arrays.asList(new Order("O3", 3000)),
                        Arrays.asList(new Contact("email", "bob@gmail.com"), new Contact("email", "bob@hotmail.com"))
                ),
                new Person(
                        "Charlie", 28, new Address("New York", "USA"),
                        Arrays.asList("gaming", "music"),
                        Arrays.asList(new Order("O4", 1000)),
                        Arrays.asList(new Contact("email", "charlie@gmail.com"))
                )
        );

        List<Person> filtered = filterProcessor.filter(persons);

        System.out.println("Filtered Persons:");
        filtered.forEach(p -> System.out.println(p));
    }
}
