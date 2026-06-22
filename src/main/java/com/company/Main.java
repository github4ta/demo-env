package com.company;

import io.github.cdimascio.dotenv.Dotenv;

public class Main {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();

        String authUserEmail = dotenv.get("USER_EMAIL");
        String authUserPassword = dotenv.get("USER_PASSWORD");

        System.out.println(authUserEmail);
        System.out.println(authUserPassword);
    }
}
