package com.maincrafts.task1;

/**
 * Simple data holder for the incoming contact form submission.
 * Spring converts the JSON body sent by the frontend into this object automatically.
 */
public class ContactRequest {

    private String name;
    private String email;
    private String message;

    public ContactRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
