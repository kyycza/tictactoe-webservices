package com.svi.constant;


public final class AppConstants {

    private AppConstants() {
    }

    public static final String DEFAULT_RECORDS_PATH = "/records";
    public static final String DOMAIN_DIR_PROPERTY = "com.sun.aas.instanceRoot"; // Payara's domain1 folder
    public static final String FILE_EXTENSION = ".txt";
    public static final String FIELD_DELIMITER = ",";
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static final int FIRST_CELL = 0;
    public static final int LAST_CELL = 8;
    public static final int BOARD_SIZE = 9;

    public static final int MAX_NAME_LENGTH = 12;

    public static final String UUID_REGEX =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
    public static final String SYMBOL_REGEX = "^[XO]$";
    public static final String DATE_REGEX = "^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$";
    public static final String NAME_REGEX = "^[^,\\r\\n]+$";
}