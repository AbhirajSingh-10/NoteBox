package com.smartkeep.auth;

import com.smartkeep.auth.dto.RegisterRequest;
import com.smartkeep.category.CategoryService;
import com.smartkeep.common.exception.DuplicateResourceException;
import com.smartkeep.common.exception.InvalidRequestException;
import com.smartkeep.user.User;
import com.smartkeep.user.UserRepository;
import com.smartkeep.user.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final CategoryService categoryService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, CategoryService categoryService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.categoryService = categoryService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request){
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if(userRepository.existsByEmailIgnoreCase(email)){
            throw new DuplicateResourceException("Email is already registered");
        }

        if(request.password().getBytes(StandardCharsets.UTF_8).length>72){
            throw new InvalidRequestException("Password must not exceed 72 characters");
        }

        User user = new User();

        user.setEmail(email);
        user.setName(request.name());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setTimezone("Asis/Kolkata");

        User savedUser = userRepository.save(user);

        categoryService.initializeDefaultCategories(savedUser);

        return UserResponse.from(savedUser);
    }
}
