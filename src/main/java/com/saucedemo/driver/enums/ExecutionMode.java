package com.saucedemo.driver.enums;

public enum ExecutionMode {

    LOCAL("local"),
    GRID("grid");

    private final String mode;

    ExecutionMode(String mode) {
        this.mode = mode;
    }

    public String getMode() {
        return mode;
    }

    /**
     * Converts String to ExecutionMode enum.
     *
     * @param executionMode execution mode from config
     * @return ExecutionMode enum
     */
    public static ExecutionMode fromString(String executionMode) {

        if (executionMode == null || executionMode.trim().isEmpty()) {
            throw new IllegalArgumentException("Execution mode cannot be null or empty.");
        }

        for (ExecutionMode value : ExecutionMode.values()) {
            if (value.mode.equalsIgnoreCase(executionMode.trim())) {
                return value;
            }
        }

        throw new IllegalArgumentException(
                "Unsupported execution mode: " + executionMode
                        + ". Supported modes are: local, grid");
    }
}