package com.dinar.user;

import java.util.UUID;

public class UserDao {

    private static final User[] users;

    static {
        users = new User[]{
                new User(UUID.fromString("f47ac10b-58cc-4372-a567-0e02b2c3d479"), "James"),
                new User(UUID.fromString("9c18e542-7a3d-4b81-9f26-6d8e2a5c104b"), "Jamila"),
                new User(UUID.fromString("3a92f7d1-8c45-4e60-b712-5f09d6a83c21"), "Dinar"),
                new User(UUID.fromString("e6b14c83-2f97-4a52-8d31-7c05a9e642bf"), "Hamza"),
                new User(UUID.fromString("7d25a961-3b48-4f17-a803-2e6c9b54d710"), "Samira")
        };
    }

    public User[] getAllUsers()
    {
        return users;
    }

    public User getUserById(String id)
    {
        for (User user : users)
        {
            if (user.getUuid().toString().equals(id))
            {
                return user;
            }
        }
        return null;
    }
}
