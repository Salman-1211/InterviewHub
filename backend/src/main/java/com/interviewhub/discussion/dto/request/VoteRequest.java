package com.interviewhub.discussion.dto.request;

import com.interviewhub.discussion.enums.VoteType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VoteRequest {

    @NotNull
    private VoteType voteType;
}
