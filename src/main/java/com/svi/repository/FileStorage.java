package com.svi.repository;

import java.util.List;
import java.util.Optional;

public interface FileStorage {

    Optional<List<String>> readLines(String id);

    void appendLine (String id, String line);

    List<String> listIds();
}
