
package com.airline.service;

import com.airline.entity.User;
import com.airline.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User register(User user) {

        if (user.getName() == null ||
            user.getName().isBlank() ||
            user.getEmail() == null ||
            user.getEmail().isBlank() ||
            user.getPassword() == null ||
            user.getPassword().isBlank()) {

            throw new IllegalArgumentException(
                "All registration fields are required."
            );
        }

        String email = user.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                "Email already registered."
            );
        }

        user.setEmail(email);
        user.setRole("USER");

        return userRepository.save(user);
    }


    @Transactional(readOnly = true)
    public User login(String email, String password) {

    	User user = userRepository.findByEmail(
    			email.trim().toLowerCase()
    			).orElseThrow(() ->
    			new IllegalArgumentException(
    					"Invalid email or password."
    					)
    					);

    	if (!user.getPassword().equals(password)) {
    		throw new IllegalArgumentException(
    				"Invalid email or password."
    				);
    	}

    	return user;
    }

}
