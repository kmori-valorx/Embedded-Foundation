package com.valorx.framework.config;

/**
 * Supported execution modes. Controlled by the {@code executionMode} key in
 * {@code common.properties}.
 */
public enum ExecutionMode {

    /** Wave Embedded: open a Salesforce URL and interact inside an iframe. */
    EMBEDDED,

    /** Wave Extension: attach to an existing Chrome session and use the
     *  extension's own URL/context. */
    EXTENSION;

    public static ExecutionMode fromString(String value) {
        if (value == null) return EMBEDDED;
        return switch (value.trim().toLowerCase()) {
            case "extension" -> EXTENSION;
            default          -> EMBEDDED;
        };
    }
}
