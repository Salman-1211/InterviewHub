package com.interviewhub.auth.service;

import com.interviewhub.auth.entity.RefreshToken;
import com.interviewhub.auth.entity.User;

public interface RefreshTokenService {

    RefreshToken create(User user);

    RefreshToken verify(String token);

    void revoke(User user);

}
