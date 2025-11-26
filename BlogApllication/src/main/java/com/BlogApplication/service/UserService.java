package com.BlogApplication.service;

import com.BlogApplication.DTO.UserDto;
import com.BlogApplication.Repo.UserRepo;
import com.BlogApplication.entities.Users;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public Users createUser(UserDto userDto){
        Users user = new Users();

        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        user.setAge(userDto.getAge());
        user.setGender(userDto.getGender());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        Users newUser = userRepo.save(user);
        return newUser;
    }

    public List<Users> getAllUsers() {
        return userRepo.findAll();
    }

    public Users updateUser(UserDto userDto, Integer id) {
        Users existingUser = userRepo.findById(id).orElse(null);

        if (existingUser == null) {
            return null;
        }

        if (userDto.getEmail() != null) {
            existingUser.setEmail(userDto.getEmail());
        }
        if (userDto.getName() != null) {
            existingUser.setName(userDto.getName());
        }
        if (userDto.getAge() != 0) {  // for int, 0 = not provided
            existingUser.setAge(userDto.getAge());
        }
        if (userDto.getGender() != null) {
            existingUser.setGender(userDto.getGender());
        }
        if (userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        return userRepo.save(existingUser);
    }

    public Users getUserById(Integer id) {
        return userRepo.findById(id).orElse(null);
    }

    public boolean deleteUser(Integer id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }

    public Users getUserByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
}
