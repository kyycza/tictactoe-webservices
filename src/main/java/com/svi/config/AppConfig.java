package com.svi.config;

import com.svi.constant.AppConstants;
import com.svi.constant.ContextKeys;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.servlet.ServletContext;
import java.nio.file.Path;
import java.nio.file.Paths;

@ApplicationScoped
public class AppConfig {

    private final Path recordsPath;

    protected AppConfig() {
        this.recordsPath = null;
    }

    // payara calls this one and gives it the whiteboard
    @Inject
    public AppConfig(ServletContext context) {
        Object path = context.getAttribute(ContextKeys.RECORDS_PATH);

        // fallback: if a value is missing, use a safe backup
        this.recordsPath = Paths.get(path != null ? path.toString() : AppConstants.DEFAULT_RECORDS_PATH);
    }

    public Path getRecordsPath() {
        return recordsPath;
    }
}