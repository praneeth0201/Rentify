package com.rentify.demo.service;

import com.rentify.demo.Dao.UserDao;

public interface UserService {
    public Boolean authUser(String userName,String password);
}
