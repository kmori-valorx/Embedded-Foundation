package com.valorx.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads common.properties once (lazy singleton) and exposes typed getters.
 * Falls back to system properties / environment variables so CI can override
 * any value without touching the file.
 */
public final class ConfigManager {

    private static final String PROPERTIES_FILE = "common.properties";
    private static volatile ConfigManager instance;

    private final Properties props;

    // ── Singleton ────────────────────────────────────────────────────────────

    private ConfigManager() {
        props = new Properties();
        try (InputStream is = Thread.currentThread()
                                    .getContextClassLoader()
                                    .getResourceAsStream(PROPERTIES_FILE)) {
            if (is == null) {
                throw new IllegalStateException(
                        "Cannot find '" + PROPERTIES_FILE + "' on classpath. " +
                        "Ensure resources/ is listed as a test-resource in pom.xml.");
            }
            props.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + PROPERTIES_FILE, e);
        }
    }

    public static ConfigManager get() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    /** System-property → env-var → file → defaultValue (never null). */
    private String resolve(String key, String defaultValue) {
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isBlank()) return sysValue.trim();

        String envValue = System.getenv(key.replace(".", "_").toUpperCase());
        if (envValue != null && !envValue.isBlank()) return envValue.trim();

        String fileValue = props.getProperty(key);
        if (fileValue != null && !fileValue.isBlank()) return fileValue.trim();

        return defaultValue;
    }

    // ── Public getters ───────────────────────────────────────────────────────

    /**
     * Execution mode: {@code "embedded"} or {@code "extension"}.
     * <ul>
     *   <li><b>embedded</b>  – open {@link #getBaseUrl()} and switch into the
     *       Wave iframe.</li>
     *   <li><b>extension</b> – connect to an existing Chrome session and
     *       navigate via the Wave Extension URL.</li>
     * </ul>
     */
    public ExecutionMode getExecutionMode() {
        String raw = resolve("executionMode", "embedded");
        return ExecutionMode.fromString(raw);
    }

    /** Base URL of the Salesforce org (used in embedded mode). */
    public String getBaseUrl() {
        return resolve("baseUrl", "");
    }

    /** Browser name (currently only {@code "chrome"} is supported). */
    public String getBrowser() {
        return resolve("browser", "chrome");
    }

    /** Default timeout in seconds for explicit waits and Selenide conditions. */
    public int getTimeout() {
        return Integer.parseInt(resolve("timeout", "15"));
    }

    /**
     * When {@code true}, the framework attaches to an already-running Chrome
     * instance via Remote Debugging Protocol instead of launching a new one.
     */
    public boolean isConnectToExistingBrowser() {
        return Boolean.parseBoolean(resolve("connectToExistingBrowser", "false"));
    }

    /**
     * The {@code host:port} that Chrome is listening on when
     * {@link #isConnectToExistingBrowser()} is {@code true}
     * (e.g., {@code "localhost:9222"}).
     */
    public String getDebuggerAddress() {
        return resolve("debuggerAddress", "localhost:9222");
    }
}
