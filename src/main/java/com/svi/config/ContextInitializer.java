package com.svi.config;

import com.svi.constant.AppConstants;
import com.svi.constant.ContextKeys;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebListener
public class ContextInitializer implements ServletContextListener {

    private static final Logger LOG = Logger.getLogger(ContextInitializer.class.getName());

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();

        Path recordsPath = readRecordsPath(context); // reads the folder from web.xml
        context.setAttribute(ContextKeys.RECORDS_PATH, recordsPath.toString());
        createFolder(recordsPath); // creates the folder if it doesn't exist

        List<String> allowedOrigins = readAllowedOrigins(context); // the frontend addresses allowed by CORS
        context.setAttribute(ContextKeys.ALLOWED_ORIGINS, allowedOrigins);

        LOG.info("TicTacToe records folder: " + recordsPath);
        LOG.info("TicTacToe allowed origins: " + allowedOrigins);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) { // called when the app stops or is redeployed
        LOG.info("TicTacToe web service stopped.");
    }

    private Path readRecordsPath(ServletContext context) {
        String value = context.getInitParameter(ContextKeys.GAME_HISTORY_PATH);
        if (value == null || value.trim().isEmpty()) { // fallback: missing or blank in web.xml -> use records
            value = AppConstants.DEFAULT_RECORDS_PATH;
        }
        Path path = Paths.get(value.trim());
        if (!path.isAbsolute()) { // just a folder name -> put it inside Payara's domain1 folder
            String domainDir = System.getProperty(AppConstants.DOMAIN_DIR_PROPERTY);
            if (domainDir != null) {
                path = Paths.get(domainDir).resolve(path); // ...\domains\domain1\records
            }
        }
        return path.toAbsolutePath().normalize();
    }

    private List<String> readAllowedOrigins(ServletContext context) {
        List<String> origins = new ArrayList<>();
        String value = context.getInitParameter(ContextKeys.CORS_ALLOWED_ORIGINS);
        if (value == null) {
            return origins; // no setting -> no other origin is allowed
        }
        for (String origin : value.split(AppConstants.FIELD_DELIMITER)) {
            if (!origin.trim().isEmpty()) {
                origins.add(origin.trim());
            }
        }
        return origins;
    }

    private void createFolder(Path folder) {
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            LOG.log(Level.WARNING, "Could not create the records folder " + folder, e);
        }
    }
}
