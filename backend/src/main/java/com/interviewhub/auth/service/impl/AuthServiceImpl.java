package com.interviewhub.auth.service.impl;

import com.interviewhub.auth.entity.RefreshToken;
import com.interviewhub.auth.entity.Role;
import com.interviewhub.auth.entity.User;
import com.interviewhub.auth.mapper.UserMapper;
import com.interviewhub.auth.repository.RefreshTokenRepository;
import com.interviewhub.auth.repository.RoleRepository;
import com.interviewhub.auth.repository.UserRepository;

import com.interviewhub.auth.security.JwtService;
import com.interviewhub.auth.security.UserPrincipal;
import com.interviewhub.auth.service.AuthService;
import com.interviewhub.auth.service.RefreshTokenService;
import com.interviewhub.common.dto.request.LoginRequest;
import com.interviewhub.common.dto.request.RefreshTokenRequest;
import com.interviewhub.common.dto.request.RegisterRequest;
import com.interviewhub.common.dto.response.AuthenticationResponse;
import com.interviewhub.common.dto.response.UserProfileResponse;
import com.interviewhub.common.enums.AuthProvider;
import com.interviewhub.common.enums.RoleType;
import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.Builder;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final RefreshTokenRepository refreshTokenRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    private final UserMapper userMapper;

    private final RefreshTokenService refreshTokenService;

    @Override
    public AuthenticationResponse register(RegisterRequest request) {

        // We'll implement next
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists.");
        }

        Role userRole = roleRepository.findByRoleName(RoleType.ROLE_USER)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Default role not found"));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .provider(AuthProvider.LOCAL)
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();

        user.getRoles().add(userRole);

        User savedUser = userRepository.save(user);

        UserPrincipal userPrincipal = new UserPrincipal(savedUser);

        String accessToken = jwtService.generateAccessToken(userPrincipal);

        String refreshToken = jwtService.generateRefreshToken(userPrincipal);

        refreshTokenService.create(savedUser);

        return AuthenticationResponse.builder()
                .userId(savedUser.getId())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(900L)
                .email(savedUser.getEmail())
                .fullName(savedUser.getFirstName() + " " + savedUser.getLastName())
                .build();

    }

    @Override
    public AuthenticationResponse login(LoginRequest request) {

        // We'll implement next
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        User savedUser = userRepository.save(user);

        UserPrincipal userPrincipal = new UserPrincipal(savedUser);

        String accessToken = jwtService.generateAccessToken(userPrincipal);

        String refreshToken = jwtService.generateRefreshToken(userPrincipal);

        refreshTokenRepository.deleteByUser(user);

        refreshTokenService.create(savedUser);

        return AuthenticationResponse.builder()
                .userId(savedUser.getId())   // <-- Add this
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(900L)
                .email(savedUser.getEmail())
                .fullName(savedUser.getFirstName() + " " + savedUser.getLastName())
                .build();

    }
    /// /////////////////////////////
    @Override
    public UserProfileResponse getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return UserProfileResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .fullName(user.getFirstName() + " " + user.getLastName())
                .email(user.getEmail())
                .roles(
                        user.getRoles()
                                .stream()
                                .map(role -> role.getRoleName().name())
                                .collect(Collectors.toSet())
                )
                .build();
    }
    @Override
    public AuthenticationResponse refreshToken(RefreshTokenRequest request) {
        throw new UnsupportedOperationException("Refresh token not implemented yet.");
    }

    @Override
    public void logout() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        refreshTokenRepository.deleteByUser(user);

        SecurityContextHolder.clearContext();
    }
}
