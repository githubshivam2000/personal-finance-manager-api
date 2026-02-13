package com.finance_manager.controller;

import com.finance_manager.service.ExpenseService;
import com.finance_manager.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private BudgetService budgetService;

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {

        double totalExpense = expenseService.getTotalExpenses();
        double budget = budgetService.getLatestBudgetAmount();
        double remaining = budget - totalExpense;

        Map<String, Object> report = new HashMap<>();

        report.put("totalExpense", totalExpense);
        report.put("budget", budget);
        report.put("remainingBudget", remaining);
        report.put("overspent", remaining < 0);

        return report;
    }
}
