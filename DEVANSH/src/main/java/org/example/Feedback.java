package org.example;

public class Feedback {

    private int id;
    private String userName;
    private String message;

    public Feedback() {}

    public Feedback(int id, String userName, String message) {
        this.id = id;
        this.userName = userName;
        this.message = message;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
