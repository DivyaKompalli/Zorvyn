package com.zorvyn.finance.service;

import com.zorvyn.finance.dto.FinancialRecordDto;
import com.zorvyn.finance.model.FinancialRecord;
import com.zorvyn.finance.repository.FinancialRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;

    public FinancialRecord createRecord(FinancialRecordDto dto) {
        FinancialRecord record = new FinancialRecord();
        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNotes(dto.getNotes());
        return recordRepository.save(record);
    }

    public List<FinancialRecord> getAllRecords(String category, com.zorvyn.finance.model.RecordType type) {
        if (category != null && !category.isBlank()) {
            return recordRepository.findByCategory(category);
        }
        if (type != null) {
            return recordRepository.findByType(type);
        }
        return recordRepository.findAll();
    }

    public FinancialRecord getRecordById(Long id) {
        return recordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Record not found"));
    }

    public FinancialRecord updateRecord(Long id, FinancialRecordDto dto) {
        FinancialRecord record = getRecordById(id);
        record.setAmount(dto.getAmount());
        record.setType(dto.getType());
        record.setCategory(dto.getCategory());
        record.setDate(dto.getDate());
        record.setNotes(dto.getNotes());
        return recordRepository.save(record);
    }

    public void deleteRecord(Long id) {
        FinancialRecord record = getRecordById(id);
        recordRepository.delete(record);
    }
}
