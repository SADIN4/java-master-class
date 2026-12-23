package com.dinar.user;

public class UserService {

    private UserDao userDao;

    public UserService()
    {
        userDao = new UserDao();
    }

    public User getUserById(String id)
    {
        return userDao.getUserById(id);
    }

    public User[] getAllUsers()
    {
        return userDao.getAllUsers();
    }
}
