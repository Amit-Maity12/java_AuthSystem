package main;

import model.*;
public class MainApp {
    public static void main(String[] args){
        User user = new User("Amit", "password");
        System.out.println("Username "+user.getUsername());
    }
}
