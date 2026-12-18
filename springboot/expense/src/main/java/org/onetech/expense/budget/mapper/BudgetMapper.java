package org.onetech.expense.budget.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface BudgetMapper {

    BigDecimal selectMonthlyAmount(@Param("userId") long userId);

    int upsert(@Param("userId") long userId, @Param("monthlyAmount") BigDecimal monthlyAmount);
}
