package com.example.advancedblog.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.advancedblog.repository.UserRepository;
import com.example.advancedblog.entity.User;
import com.example.advancedblog.entity.Role;
import com.example.advancedblog.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.advancedblog.security.JwtUtil;

import java.util.HashSet;
import java.util.Optional;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    public String register(String username, String email, String password) {
        User u = new User();
        u.setUsername(username); u.setEmail(email); u.setPassword(passwordEncoder.encode(password));
        // add default ROLE_USER
        Role r = roleRepo.findByName("ROLE_USER").orElseGet(() -> {
            Role nr = new Role(); nr.setName("ROLE_USER"); return roleRepo.save(nr);
        });
        HashSet<Role> roles = new HashSet<>(); roles.add(r); u.setRoles(roles);
        userRepo.save(u);
        return jwtUtil.generateToken(u);
    }

    public String login(String username, String password) {
        Optional<User> ou = userRepo.findByUsername(username);
        if(ou.isPresent()) {
            User u = ou.get();
            if(passwordEncoder.matches(password, u.getPassword())) {
                return jwtUtil.generateToken(u);
            }
        }
        return null;
    }
}
