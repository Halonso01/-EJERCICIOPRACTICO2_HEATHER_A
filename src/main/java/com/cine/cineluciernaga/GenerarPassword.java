package com.cine.cineluciernaga;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerarPassword {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "Cine123";

        String passwordEncriptada = encoder.encode(password);

        System.out.println(passwordEncriptada);
    }
}