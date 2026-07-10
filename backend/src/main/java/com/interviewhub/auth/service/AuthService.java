package com.interviewhub.auth.service;

import com.interviewhub.common.dto.request.LoginRequest;
import com.interviewhub.common.dto.request.RefreshTokenRequest;
import com.interviewhub.common.dto.request.RegisterRequest;
import com.interviewhub.common.dto.response.AuthenticationResponse;
import com.interviewhub.common.dto.response.UserProfileResponse;


public interface AuthService {
    AuthenticationResponse register(RegisterRequest request);

    AuthenticationResponse login(LoginRequest request);

    UserProfileResponse getCurrentUser();

    AuthenticationResponse refreshToken(RefreshTokenRequest request);

    void logout();

}
