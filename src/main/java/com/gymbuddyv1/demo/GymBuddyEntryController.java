package com.gymbuddyv1.demo;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GymBuddyEntryController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/todos")
    public String todos() { return "M1, M2, M3";
        //public List<TodoEntry> getTodoEntries() {
        //return List.of(new TodoEntry("M1"), new TodoEntry("M2"), new TodoEntry("M3"));
    }
}