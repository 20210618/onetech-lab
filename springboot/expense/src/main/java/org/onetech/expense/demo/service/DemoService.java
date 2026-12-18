package org.onetech.expense.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.onetech.expense.budget.mapper.BudgetMapper;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.demo.dto.DemoResult;
import org.onetech.expense.source.entity.ExpenseSource;
import org.onetech.expense.source.mapper.SourceMapper;
import org.onetech.expense.transaction.entity.ExpenseTransaction;
import org.onetech.expense.transaction.mapper.TransactionMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DemoService {

    private static final int BATCH_SIZE = 500;
    private static final BigDecimal DEFAULT_DEMO_BUDGET = new BigDecimal("12000.00");

    private final DemoDataGenerator generator;
    private final SourceMapper sourceMapper;
    private final TransactionMapper transactionMapper;
    private final BudgetMapper budgetMapper;

    @Transactional
    public DemoResult generate(long userId) {
        ExpenseSource existing = sourceMapper.selectByUserAndKind(userId, "demo");
        if (existing != null) {
            transactionMapper.deleteBySource(userId, existing.getId());
            sourceMapper.deleteByIdAndUser(existing.getId(), userId);
        }
        List<ExpenseTransaction> txs = generator.generate(LocalDate.now());
        if (txs.isEmpty()) {
            throw new BusinessException("示例数据生成失败，请稍后重试");
        }
        ExpenseSource source = new ExpenseSource();
        source.setUserId(userId);
        source.setName("示例数据");
        source.setKind("demo");
        sourceMapper.insert(source);
        LocalDate first = null;
        LocalDate last = null;
        for (ExpenseTransaction tx : txs) {
            tx.setUserId(userId);
            tx.setSourceId(source.getId());
            if (first == null || tx.getTxDate().isBefore(first)) {
                first = tx.getTxDate();
            }
            if (last == null || tx.getTxDate().isAfter(last)) {
                last = tx.getTxDate();
            }
        }
        for (int i = 0; i < txs.size(); i += BATCH_SIZE) {
            transactionMapper.insertBatch(txs.subList(i, Math.min(i + BATCH_SIZE, txs.size())));
        }
        // 首次体验示例数据时给一个默认预算，方便直接看到预算进度
        if (budgetMapper.selectMonthlyAmount(userId) == null) {
            budgetMapper.upsert(userId, DEFAULT_DEMO_BUDGET);
        }
        return new DemoResult(source.getId(), txs.size(), first.toString(), last.toString());
    }
}
