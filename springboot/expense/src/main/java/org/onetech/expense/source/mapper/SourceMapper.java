package org.onetech.expense.source.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.onetech.expense.source.dto.SourceView;
import org.onetech.expense.source.entity.ExpenseSource;

import java.util.List;

@Mapper
public interface SourceMapper {

    int insert(ExpenseSource source);

    ExpenseSource selectByIdAndUser(@Param("id") long id, @Param("userId") long userId);

    ExpenseSource selectByUserAndKind(@Param("userId") long userId, @Param("kind") String kind);

    List<SourceView> selectByUserWithStats(@Param("userId") long userId);

    int deleteByIdAndUser(@Param("id") long id, @Param("userId") long userId);
}
