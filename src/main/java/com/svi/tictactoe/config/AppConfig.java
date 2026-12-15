package com.svi.tictactoe.config;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.constant.ContextKeys;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.servlet.ServletContext;
import java.nio.file.Path;
import java.nio.file.Paths;

@ApplicationScoped // one shared copy for the whole app
public class AppConfig {

    private Path recordsPath;   // where the records folder is
    private long startupTime;   // when the app started

    protected AppConfig() {
    }

    // payara calls this one and gives it the whiteboard
    @Inject
    public AppConfig(ServletContext context) {
        // read the two values from the whiteboard
        Object path = context.getAttribute(ContextKeys.RECORDS_PATH);
        Object startup = context.getAttribute(ContextKeys.STARTUP_TIME);

        // fallback: if a value is missing, use a safe backup
        this.recordsPath = Paths.get(path != null ? path.toString() : AppConstants.DEFAULT_RECORDS_PATH);
        this.startupTime = startup instanceof Long ? (Long) startup : System.currentTimeMillis();
    }

    public Path getRecordsPath() {
        return recordsPath;
    }

    public long getStartupTime() {
        return startupTime;
    }
}