package com.svi.tictactoe.utils;

import com.svi.tictactoe.constant.AppConstants;

import java.util.regex.Pattern;

/**
 * Small checks used by the repository.
 */
public final class ValidationUtils {

    private static final Pattern UUID_PATTERN = Pattern.compile(AppConstants.UUID_REGEX);

    private ValidationUtils() {
    }

    /** IDs must be UUIDs. This also stops paths like "../file" from reaching other folders. */
    public static boolean isUuid(String value) {
        return value != null && UUID_PATTERN.matcher(value).matches();
    }
}
