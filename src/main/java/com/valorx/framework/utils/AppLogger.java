package com.valorx.framework.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Thin wrapper around SLF4J that provides a single static accessor pattern.
 *
 * <p>Usage inside any class:
 * <pre>{@code
 *   private static final Logger log = AppLogger.get(MyClass.class);
 * }</pre>
 *
 * Logback (on the classpath via the {@code logback-classic} dependency)
 * provides the actual implementation; configure it in
 * {@code src/test/resources/logback.xml} if custom appenders are needed.
 */
public final class AppLogger {

    private AppLogger() {}

    public static Logger get(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    public static Logger get(String name) {
        return LoggerFactory.getLogger(name);
    }
}
