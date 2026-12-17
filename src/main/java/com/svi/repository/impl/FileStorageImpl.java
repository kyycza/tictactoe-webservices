package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.constant.AppConstants;
import com.svi.constant.ErrorMessages;
import com.svi.exceptions.StorageException;
import com.svi.repository.FileStorage;
import com.svi.utils.ValidationUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FileStorageImpl implements FileStorage {

    private final AppConfig appConfig;

    protected FileStorageImpl() {
        this.appConfig = null;
    }

    @Inject
    public FileStorageImpl(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    @Override
    public Optional<List<String>> readLines(String id) {
        Path file = fileFor(id);
        if (!Files.isRegularFile(file)) {
            return Optional.empty();
        }
        try {
            List<String> lines = new ArrayList<>();
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
            }
            return Optional.of(lines);
        } catch (NoSuchFileException e) {
            // file was deleted between the check and the read.
            return Optional.empty();
        } catch (IOException e) {
            throw new StorageException(String.format(ErrorMessages.READ_FAILED, file.getFileName()), e);
        }
    }

    @Override
    public void appendLine(String id, String line) {
        Path file = fileFor(id);
        try {
            // Created every time, in case the folder was deleted while the service was running.
            Files.createDirectories(appConfig.getRecordsPath());
            byte[] bytes = (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8);
            Files.write(file, bytes, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new StorageException(String.format(ErrorMessages.WRITE_FAILED, file.getFileName()), e);
        }
    }

    @Override
    public List<String> listIds() {
        Path folder = appConfig.getRecordsPath();
        List<String> ids = new ArrayList<>();
        if (!Files.isDirectory(folder)) {
            return ids;
        }
        try (DirectoryStream<Path> files = Files.newDirectoryStream(folder, "*" + AppConstants.FILE_EXTENSION)) {
            for (Path file : files) {
                String name = file.getFileName().toString();
                String id = name.substring(0, name.length() - AppConstants.FILE_EXTENSION.length());
                // only <uuid>.txt files are records; anything else in the folder is skipped.
                if (Files.isRegularFile(file) && ValidationUtils.isUuid(id)) {
                    ids.add(id);
                }
            }
        } catch (IOException e) {
            throw new StorageException(String.format(ErrorMessages.READ_FAILED, folder), e);
        }
        Collections.sort(ids);
        return ids;
    }

    /** <records folder>/<id>.txt. The ID must be a UUID, so "../file" can't reach other folders. */
    private Path fileFor(String id) {
        if (!ValidationUtils.isUuid(id)) {
            throw new StorageException(String.format(ErrorMessages.READ_FAILED, id));
        }
        return appConfig.getRecordsPath().resolve(id + AppConstants.FILE_EXTENSION);
    }
}
