package com.librario.service;

import com.librario.dto.*;
import com.librario.model.*;
import com.librario.repository.*;
import com.librario.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository ur, RoleRepository rr, BCryptPasswordEncoder enc, JwtUtil ju) {
        this.userRepository = ur; this.roleRepository = rr; this.encoder = enc; this.jwtUtil = ju;
    }

    public JwtResponse login(LoginRequest req) {
        var userOpt = userRepository.findByEmail(req.getEmail());
        if (userOpt.isEmpty()) throw new RuntimeException("Invalid credentials");
        var user = userOpt.get();
        if (!encoder.matches(req.getPassword(), user.getPassword())) throw new RuntimeException("Invalid credentials");
        List<String> roles = user.getRoles().stream().map(Role::getName).toList();
        String token = jwtUtil.generateToken(user.getEmail(), roles);
        return new JwtResponse(token, user.getEmail(), roles);
    }

    public void register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) throw new RuntimeException("Email taken");
        User u = new User();
        u.setEmail(req.getEmail());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setName(req.getName());
        Role r = roleRepository.findByName("ROLE_MEMBER").orElseThrow();
        u.setRoles(new HashSet<>(List.of(r)));
        userRepository.save(u);
    }
}
