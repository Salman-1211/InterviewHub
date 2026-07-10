package com.interviewhub.common.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Builder
@Getter
@Setter
public class AuthenticationResponse {

    private UUID userId;

    private String fullName;

    private String email;

    private String accessToken;

    private String refreshToken;

    private Long expiresIn;

    private String tokenType;

}
