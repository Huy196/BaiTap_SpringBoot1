package com.example.baitap.service;

import com.example.baitap.dto.UserDto;
import com.example.baitap.model.Role;
import com.example.baitap.model.User;
import com.example.baitap.repository.IRoleRepository;
import com.example.baitap.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository userRepo;
    private final IRoleRepository roleRepo;
    private final PasswordEncoder encoder;

    public void createUser(UserDto dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(encoder.encode(dto.getPassword()));
        Set<Role> roles = dto.getRoles().stream()
                .map(r -> roleRepo.findByName(r).orElseThrow())
                .collect(Collectors.toSet());
        user.setRoles(roles);
        userRepo.save(user);
    }

    public List<UserDto> getAllUser(){
        return userRepo.findAll().stream()
                .map(user -> {
                    UserDto dto = new UserDto();
                    dto.setEmail(user.getEmail());
                    dto.setPassword(user.getPassword());
                    dto.setRoles(user.getRoles().stream()
                            .map(Role::getName)
                            .collect(Collectors.toSet()));
                    return dto;
                })
                .collect(Collectors.toList());
    }

}
