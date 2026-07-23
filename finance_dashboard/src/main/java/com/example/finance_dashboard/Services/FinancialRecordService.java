package com.example.finance_dashboard.Services;

import com.example.finance_dashboard.Entity.FinancialRecord;
import com.example.finance_dashboard.Entity.User;
import com.example.finance_dashboard.Repositories.FinancialRecordRepository;
import com.example.finance_dashboard.Repositories.UserRepository;
import com.example.finance_dashboard.dtos.request.FinancialRecord.CreateFinancialRecordRequestDto;
import com.example.finance_dashboard.dtos.request.FinancialRecord.UpdateFinancialRecordRequestDto;
import com.example.finance_dashboard.dtos.response.FinancialRecord.FinancialRecordResponseDto;
import com.example.finance_dashboard.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository financialRecordRepository;
    private final UserRepository userRepository;

    public FinancialRecordService(FinancialRecordRepository financialRecordRepository,
                                  UserRepository userRepository) {
        this.financialRecordRepository = financialRecordRepository;
        this.userRepository = userRepository;
    }
    public FinancialRecordResponseDto createFinancialRecord(CreateFinancialRecordRequestDto requestDto) {
        User user = userRepository.findById(requestDto.getCreatedByUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User Doesnt Exsist with Id:"+requestDto.getCreatedByUserId()));

        FinancialRecord record = new FinancialRecord();
        record.setAmount(requestDto.getAmount());
        record.setType(requestDto.getType());
        record.setCategory(requestDto.getCategory());
        record.setRecordDate(requestDto.getRecordDate());
        record.setNote(requestDto.getNote());
        record.setCreatedBy(user);

        FinancialRecord saved = financialRecordRepository.save(record);
        return mapToResponseDto(saved);
    }
    public List<FinancialRecordResponseDto> getAllFinancialRecords() {
        return financialRecordRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }
    public FinancialRecordResponseDto getFinancialRecordById(Long id) {
        FinancialRecord record = financialRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Record not Found with Id:"+id));
        return mapToResponseDto(record);
    }
    public FinancialRecordResponseDto updateFinancialRecord(Long id, UpdateFinancialRecordRequestDto requestDto) {
        FinancialRecord record = financialRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Financial Record not Found with Id:"+id));

        record.setAmount(requestDto.getAmount());
        record.setType(requestDto.getType());
        record.setCategory(requestDto.getCategory());
        record.setRecordDate(requestDto.getRecordDate());
        record.setNote(requestDto.getNote());

        FinancialRecord updated = financialRecordRepository.save(record);
        return mapToResponseDto(updated);
    }
    public void deleteFinancialRecord(Long id) {
        if (financialRecordRepository.existsById(id)) {
            financialRecordRepository.deleteById(id);
        } else {
            throw new ResourceNotFoundException("Financial Record not Found with Id:"+id);
        }
    }
    private FinancialRecordResponseDto mapToResponseDto(FinancialRecord record) {
        FinancialRecordResponseDto dto = new FinancialRecordResponseDto();
        dto.setId(record.getId());
        dto.setAmount(record.getAmount());
        dto.setType(record.getType());
        dto.setCategory(record.getCategory());
        dto.setRecordDate(record.getRecordDate());
        dto.setNote(record.getNote());
        dto.setCreatedAt(record.getCreatedAt());
        dto.setUpdatedAt(record.getUpdatedAt());
        if (record.getCreatedBy() != null) {
            dto.setCreatedByName(record.getCreatedBy().getName());
        }
        return dto;
    }
}