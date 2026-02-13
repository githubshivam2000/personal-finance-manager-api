package com.finance_manager.service;

import com.finance_manager.entity.Budget;
import com.finance_manager.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    public Budget setBudget(Budget budget) {
        return budgetRepository.save(budget);
    }

    public List<Budget> getAllBudgets() {
        return budgetRepository.findAll();
    }
    
    public double getLatestBudgetAmount() {

        return budgetRepository.findAll()
                .stream()
                .mapToDouble(Budget::getAmount)
                .max()
                .orElse(0);
    }

}
