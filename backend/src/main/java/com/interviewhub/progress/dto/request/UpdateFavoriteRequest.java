package com.interviewhub.progress.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateFavoriteRequest {

    @NotNull
    private Boolean favorite;
}
