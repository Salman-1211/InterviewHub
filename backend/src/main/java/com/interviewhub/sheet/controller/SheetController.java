package com.interviewhub.sheet.controller;

import com.interviewhub.sheet.dto.request.CreateSheetRequest;
import com.interviewhub.sheet.dto.request.UpdateSheetRequest;
import com.interviewhub.sheet.dto.response.SheetResponse;
import com.interviewhub.sheet.service.SheetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/sheets")
@RequiredArgsConstructor
public class SheetController {

    private final SheetService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SheetResponse create(
            @Valid @RequestBody CreateSheetRequest request) {

        return service.create(request);
    }

    @GetMapping
    public List<SheetResponse> getAll() {

        return service.getAll();
    }

    @GetMapping("/{id}")
    public SheetResponse getById(
            @PathVariable UUID id) {

        return service.getById(id);
    }

    @PutMapping("/{id}")
    public SheetResponse update(
            @PathVariable UUID id,
            @RequestBody UpdateSheetRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID id) {

        service.delete(id);
    }
}
