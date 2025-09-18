package com.CAApplication.serviceimpl;


import com.CAApplication.entity.User;
import com.CAApplication.repository.UserRepository;
import com.CAApplication.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
@Autowired
    private  UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }


}
