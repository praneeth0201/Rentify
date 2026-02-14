package com.rentify.demo.service;

import com.rentify.demo.Dao.UserDao;
import com.rentify.demo.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    UserDao userDao;

    @Autowired
    public UserServiceImpl(UserDao userDao){
        this.userDao=userDao;
    }
    @Override
    public Boolean authUser(String userName,String password) {

        Optional<User> userOpt=userDao.findByUserName(userName);

        if(userOpt.isEmpty()){
            return false;
        }
        User user=userOpt.get();
        return user.getPassword().equals(password);
    }
}
