package com.ycz.financialdatapaywall.repository;

import com.ycz.financialdatapaywall.model.FinancialData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FinancialDataRepository extends JpaRepository<FinancialData, Long> {

    List<FinancialData> findAllByAccessLevel(String accessLevel);

}