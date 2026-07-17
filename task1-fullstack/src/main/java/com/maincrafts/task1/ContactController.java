package com.maincrafts.task1;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    /**
     * Handles the contact form submission sent as JSON from the frontend.
     * Prints the submitted data to the console (no database yet, per the task spec)
     * and returns a JSON response so the page can show a confirmation without reloading.
     */
    @PostMapping
    public Map<String, Object> handleContact(@RequestBody ContactRequest request) {

        System.out.println("========== New Contact Form Submission ==========");
        System.out.println("Time:    " + LocalDateTime.now());
        System.out.println("Name:    " + request.getName());
        System.out.println("Email:   " + request.getEmail());
        System.out.println("Message: " + request.getMessage());
        System.out.println("===================================================");

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "success");
        response.put("message", "Thanks " + request.getName() + "! Your message has been received.");
        return response;
    }
}
