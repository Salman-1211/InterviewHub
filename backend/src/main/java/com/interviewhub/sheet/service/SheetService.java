package com.interviewhub.sheet.service;

import com.interviewhub.sheet.dto.request.CreateSheetRequest;
import com.interviewhub.sheet.dto.request.UpdateSheetRequest;
import com.interviewhub.sheet.dto.response.SheetResponse;

import java.util.List;
import java.util.UUID;

public interface SheetService {

    SheetResponse create(CreateSheetRequest request);

    List<SheetResponse> getAll();

    SheetResponse getById(UUID id);

    SheetResponse update(UUID id, UpdateSheetRequest request);

    void delete(UUID id);
}
