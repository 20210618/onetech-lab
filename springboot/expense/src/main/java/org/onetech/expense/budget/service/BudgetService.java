package org.onetech.expense.budget.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.onetech.expense.budget.dto.BudgetView;
import org.onetech.expense.budget.mapper.BudgetMapper;
import org.onetech.expense.common.BusinessException;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("100000000");

    private final BudgetMapper budgetMapper;

    public BudgetView get(long userId) {
        BigDecimal amount = budgetMapper.selectMonthlyAmount(userId);
        return new BudgetView(amount == null ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP) : amount);
    }

    @Transactional
    public BudgetView put(long userId, BigDecimal monthlyAmount) {
        if (monthlyAmount == null || monthlyAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("预算需要是不小于 0 的数字，例如 6000");
        }
        if (monthlyAmount.compareTo(MAX_AMOUNT) > 0) {
            throw new BusinessException("预算超出范围");
        }
        BigDecimal normalized = monthlyAmount.setScale(2, RoundingMode.HALF_UP);
        budgetMapper.upsert(userId, normalized);
        return new BudgetView(normalized);
    }
}
