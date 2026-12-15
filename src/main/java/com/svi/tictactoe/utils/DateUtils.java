package com.svi.tictactoe.utils;

import com.svi.tictactoe.constant.AppConstants;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class DateUtils {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter
            .ofPattern(AppConstants.DATE_FORMAT.replace("yyyy", "uuuu"))
            .withResolverStyle(ResolverStyle.STRICT);

    private DateUtils() {
    }

    public static boolean isValid(String value) {
        if (value == null) {
            return false;
        }
        try {
            LocalDateTime.parse(value, FORMAT);   // try to read it as a date
            return true;                          // it worked: real date
        } catch (DateTimeParseException e) {
            return false;                         // not a real date
        }
    }
}