package org.onetech.expense.importer.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.config.StorageProperties;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class FileStorage {

    private static final Set<String> ALLOWED = Set.of("csv", "tsv", "txt", "json");

    private final Path root;
    private final long maxBytes;

    public FileStorage(StorageProperties properties) {
        this.root = Paths.get(properties.uploads()).toAbsolutePath().normalize();
        this.maxBytes = properties.maxBytes();
    }

    public record StoredFile(String relativePath, long size) {
    }

    public StoredFile store(long userId, String originalName, byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            throw new BusinessException("内容是空的，请选择或粘贴包含支出记录的内容。");
        }
        if (bytes.length > maxBytes) {
            throw new BusinessException(HttpStatus.CONTENT_TOO_LARGE, "文件超过 20 MB，请先拆分或精简后再导入");
        }
        String ext = extensionOf(originalName);
        if (!ALLOWED.contains(ext)) {
            throw new BusinessException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "只支持 CSV、TSV、TXT、JSON 文件");
        }
        String relative = userId + "/" + UUID.randomUUID() + "." + ext;
        Path target = resolveSafe(relative);
        try {
            Files.createDirectories(target.getParent());
            Files.write(target, bytes);
        } catch (IOException e) {
            throw new BusinessException(HttpStatus.INTERNAL_SERVER_ERROR, "文件保存失败，请稍后重试");
        }
        return new StoredFile(relative, bytes.length);
    }

    public byte[] read(String relativePath) {
        Path path = resolveSafe(relativePath);
        try {
            return Files.readAllBytes(path);
        } catch (IOException e) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "文件不存在或已被清理");
        }
    }

    public boolean exists(String relativePath) {
        if (relativePath == null || relativePath.isBlank()) {
            return false;
        }
        return Files.isRegularFile(resolveSafe(relativePath));
    }

    public void delete(String relativePath) {
        if (relativePath == null || relativePath.isBlank()) {
            return;
        }
        try {
            Files.deleteIfExists(resolveSafe(relativePath));
        } catch (IOException | BusinessException ignored) {
            // 清理失败不影响业务删除
        }
    }

    public static String extensionOf(String name) {
        if (name == null) {
            return "";
        }
        int i = name.lastIndexOf('.');
        return i < 0 ? "" : name.substring(i + 1).toLowerCase(Locale.ROOT);
    }

    private Path resolveSafe(String relative) {
        Path path = root.resolve(relative).normalize();
        if (!path.startsWith(root)) {
            throw new BusinessException("文件路径不合法");
        }
        return path;
    }
}
