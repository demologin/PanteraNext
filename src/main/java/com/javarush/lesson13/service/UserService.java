package com.javarush.lesson13.service;

import com.javarush.lesson13.model.User;

public class UserService {

    public User createUser(String login, String password) {
        return new User(login, password);
    }

}
