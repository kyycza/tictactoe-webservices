package com.svi.tictactoe.config;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.constant.ContextKeys;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebListener
public class ContextInitializer implements ServletContextListener {

    private static final Logger LOG = Logger.getLogger(ContextInitializer.class.getName());

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        context.setAttribute(ContextKeys.STARTUP_TIME, System.currentTimeMillis());

        Path recordsPath = readRecordsPath(context); //reads the folder ftom web.xml
        context.setAttribute(ContextKeys.RECORDS_PATH, recordsPath.toString());
        createFolder(recordsPath); // create the folder if it doesnt exist

        LOG.info("TicTacToe records folder: " + recordsPath);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) { //called when the app stops or redeployed
        LOG.info("TicTacToe web service stopped.");
    }

    private Path readRecordsPath(ServletContext context) {
        String value = context.getInitParameter(ContextKeys.GAME_HISTORY_PATH);
        if (value == null || value.trim().isEmpty()) { //fallback: missing or blank in web.xml -> use /records
            value = AppConstants.DEFAULT_RECORDS_PATH;
        }
        return Paths.get(value.trim()).toAbsolutePath().normalize(); // "/records" -> C:\records (full, cleaned-up path)
    }

    private void createFolder(Path folder) {
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            LOG.log(Level.WARNING,"Could not create the records folder " + folder, e);
        }
    }
}
