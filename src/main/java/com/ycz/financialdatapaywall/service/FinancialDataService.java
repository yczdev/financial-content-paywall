package com.ycz.financialdatapaywall.service;

import com.ycz.financialdatapaywall.model.FinancialData;
import com.ycz.financialdatapaywall.repository.FinancialDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional; // Import

@Service
public class FinancialDataService {

    private final FinancialDataRepository financialDataRepository;

    @Autowired
    public FinancialDataService(FinancialDataRepository financialDataRepository) {
        this.financialDataRepository = financialDataRepository;
    }

    public List<FinancialData> getAllFinancialData() {
        return financialDataRepository.findAll();
    }

    public List<FinancialData> getFreeContent() {
        return financialDataRepository.findAllByAccessLevel("FREE");
    }

    public List<FinancialData> getPremiumContent() {
        return financialDataRepository.findAllByAccessLevel("PREMIUM");
    }

    public FinancialData saveData(FinancialData data) {
        return financialDataRepository.save(data);
    }

    public Optional<FinancialData> getFinancialDataById(Long id) {
        return financialDataRepository.findById(id);
    }
}