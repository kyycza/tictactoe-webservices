package com.svi.tictactoe;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

/**
 * Entry point of the web service. Every path starts with /api.
 */
@ApplicationPath("/api")
public class Main extends Application {
}