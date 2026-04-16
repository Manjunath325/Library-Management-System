package com.knf.dev.librarymanagementsystem.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import com.knf.dev.librarymanagementsystem.dto.UserRegistrationDto;
import com.knf.dev.librarymanagementsystem.entity.User;

public interface UserService extends UserDetailsService {
	User save(UserRegistrationDto registrationDto);
}