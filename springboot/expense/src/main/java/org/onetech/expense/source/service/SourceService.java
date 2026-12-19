package org.onetech.expense.source.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.importer.service.FileStorage;
import org.onetech.expense.source.dto.DeleteSourceResult;
import org.onetech.expense.source.dto.SourceView;
import org.onetech.expense.source.entity.ExpenseSource;
import org.onetech.expense.source.mapper.SourceMapper;
import org.onetech.expense.transaction.mapper.TransactionMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SourceService {

    private final SourceMapper sourceMapper;
    private final TransactionMapper transactionMapper;
    private final FileStorage fileStorage;

    public List<SourceView> list(long userId) {
        return sourceMapper.selectByUserWithStats(userId);
    }

    @Transactional
    public DeleteSourceResult delete(long userId, long id) {
        ExpenseSource source = sourceMapper.selectByIdAndUser(id, userId);
        if (source == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "数据源不存在");
        }
        long count = transactionMapper.countBySource(userId, id);
        sourceMapper.deleteByIdAndUser(id, userId);
        fileStorage.delete(source.getFilePath());
        return new DeleteSourceResult(count);
    }

    public record FilePayload(String fileName, byte[] bytes) {
    }

    public FilePayload file(long userId, long id) {
        ExpenseSource source = sourceMapper.selectByIdAndUser(id, userId);
        if (source == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "数据源不存在");
        }
        String path = source.getFilePath();
        if (path == null || path.isBlank() || !fileStorage.exists(path)) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "该数据源没有原始文件");
        }
        String fileName = source.getFileName() == null || source.getFileName().isBlank() ? source.getName() : source.getFileName();
        return new FilePayload(fileName, fileStorage.read(path));
    }
}
