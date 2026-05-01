package com.yourname.app;

public class App {
    public static void main(String[] args) {

        GreetingService service = new GreetingService();

        String message = service.getGreeting("Developer");

        System.out.println(message);
    }
}
