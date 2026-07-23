package com.interviewhub.sheet.service.impl;

import com.interviewhub.common.exception.BadRequestException;
import com.interviewhub.common.exception.ResourceNotFoundException;
import com.interviewhub.sheet.dto.request.CreateSheetRequest;
import com.interviewhub.sheet.dto.request.UpdateSheetRequest;
import com.interviewhub.sheet.dto.response.SheetResponse;
import com.interviewhub.sheet.entity.Sheet;
import com.interviewhub.sheet.mapper.SheetMapper;
import com.interviewhub.sheet.repository.SheetRepository;
import com.interviewhub.sheet.service.SheetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class SheetServiceImpl implements SheetService {

    private final SheetRepository repository;
    private final SheetMapper mapper;

    @Override
    public SheetResponse create(CreateSheetRequest request) {

        if (repository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("Sheet already exists.");
        }

        Sheet sheet = Sheet.builder()
                .name(request.getName())
                .description(request.getDescription())
                .category(request.getCategory())
                .active(true)
                .build();

        return mapper.toResponse(repository.save(sheet));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SheetResponse> getAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SheetResponse getById(UUID id) {

        Sheet sheet = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sheet not found."));

        return mapper.toResponse(sheet);
    }

    @Override
    public SheetResponse update(UUID id,
                                UpdateSheetRequest request) {

        Sheet sheet = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sheet not found."));

        if (request.getName() != null &&
                !request.getName().equalsIgnoreCase(sheet.getName())) {

            if (repository.existsByNameIgnoreCase(request.getName())) {
                throw new BadRequestException("Sheet already exists.");
            }

            sheet.setName(request.getName());
        }

        if (request.getDescription() != null)
            sheet.setDescription(request.getDescription());

        if (request.getCategory() != null)
            sheet.setCategory(request.getCategory());

        if (request.getActive() != null)
            sheet.setActive(request.getActive());

        return mapper.toResponse(repository.save(sheet));
    }

    @Override
    public void delete(UUID id) {

        Sheet sheet = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Sheet not found."));

        repository.delete(sheet);
    }
}
