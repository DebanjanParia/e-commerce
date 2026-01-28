package com.furniture.user.service;

import com.furniture.user.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    User createUser(User user);

    User getUser(long userId);

    User editUser(User user, long userId);

    String deleteUser(long userId);

    List<User> getAllUser();
}
