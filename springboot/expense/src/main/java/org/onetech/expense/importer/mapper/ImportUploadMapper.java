package org.onetech.expense.importer.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.onetech.expense.importer.entity.ImportUpload;

import java.time.OffsetDateTime;
import java.util.List;

@Mapper
public interface ImportUploadMapper {

    int insert(ImportUpload upload);

    ImportUpload selectByIdAndUser(@Param("id") String id, @Param("userId") long userId);

    int deleteByIdAndUser(@Param("id") String id, @Param("userId") long userId);

    List<ImportUpload> selectOlderThan(@Param("before") OffsetDateTime before);
}
