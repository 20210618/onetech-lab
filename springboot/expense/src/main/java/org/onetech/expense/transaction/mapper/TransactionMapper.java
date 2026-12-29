package org.onetech.expense.transaction.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.onetech.expense.transaction.dto.CategorySum;
import org.onetech.expense.transaction.dto.DailyMerchantSum;
import org.onetech.expense.transaction.dto.DailySum;
import org.onetech.expense.transaction.dto.ExportRow;
import org.onetech.expense.transaction.dto.MerchantMonthSum;
import org.onetech.expense.transaction.dto.MerchantSum;
import org.onetech.expense.transaction.dto.SmallSum;
import org.onetech.expense.transaction.dto.TimeSum;
import org.onetech.expense.transaction.dto.TransactionView;
import org.onetech.expense.transaction.entity.ExpenseTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface TransactionMapper {

    int insert(ExpenseTransaction tx);

    int insertBatch(@Param("list") List<ExpenseTransaction> list);

    int updateSelective(ExpenseTransaction tx);

    int deleteByIdAndUser(@Param("id") long id, @Param("userId") long userId);

    ExpenseTransaction selectByIdAndUser(@Param("id") long id, @Param("userId") long userId);

    TransactionView selectViewByIdAndUser(@Param("id") long id, @Param("userId") long userId);

    List<TransactionView> selectPage(@Param("userId") long userId, @Param("from") LocalDate from, @Param("to") LocalDate to,
                                     @Param("category") String category, @Param("keyword") String keyword,
                                     @Param("filterType") String filterType,
                                     @Param("size") int size, @Param("offset") long offset);

    long countPage(@Param("userId") long userId, @Param("from") LocalDate from, @Param("to") LocalDate to,
                   @Param("category") String category, @Param("keyword") String keyword,
                   @Param("filterType") String filterType);

    BigDecimal sumPage(@Param("userId") long userId, @Param("from") LocalDate from, @Param("to") LocalDate to,
                       @Param("category") String category, @Param("keyword") String keyword,
                       @Param("type") String type);

    long countBySource(@Param("userId") long userId, @Param("sourceId") long sourceId);

    long countByUser(@Param("userId") long userId);

    ExpenseTransaction selectMax(@Param("userId") long userId, @Param("type") String type,
                                 @Param("from") LocalDate from, @Param("to") LocalDate to);

    List<TimeSum> sumByTime(@Param("userId") long userId, @Param("type") String type,
                            @Param("date") LocalDate date, @Param("cutoffTime") String cutoffTime);

    List<DailySum> sumByDateRange(@Param("userId") long userId, @Param("type") String type,
                                  @Param("from") LocalDate from, @Param("to") LocalDate to,
                                  @Param("cutoffTime") String cutoffTime);

    List<CategorySum> sumByCategory(@Param("userId") long userId, @Param("type") String type,
                                    @Param("from") LocalDate from, @Param("to") LocalDate to,
                                    @Param("cutoffTime") String cutoffTime);

    List<MerchantSum> sumByMerchant(@Param("userId") long userId, @Param("type") String type,
                                    @Param("from") LocalDate from, @Param("to") LocalDate to);

    List<MerchantMonthSum> sumByMerchantMonth(@Param("userId") long userId, @Param("type") String type,
                                              @Param("from") LocalDate from, @Param("to") LocalDate to);

    List<DailyMerchantSum> sumByDateMerchant(@Param("userId") long userId, @Param("type") String type,
                                             @Param("from") LocalDate from, @Param("to") LocalDate to);

    SmallSum smallSum(@Param("userId") long userId, @Param("type") String type,
                      @Param("from") LocalDate from, @Param("to") LocalDate to);

    List<String> selectDedupeKeys(@Param("userId") long userId);

    List<ExportRow> selectExportRows(@Param("userId") long userId, @Param("from") LocalDate from, @Param("to") LocalDate to);

    int deleteBySource(@Param("userId") long userId, @Param("sourceId") long sourceId);
}
