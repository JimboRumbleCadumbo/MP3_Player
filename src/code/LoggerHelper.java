package code;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Simple helper for writing timestamped log messages to a text file.
 */
public final class LoggerHelper {

    private static final Path LOG_FILE_PATH = Paths.get("logs", "messages.log");
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private LoggerHelper() {
        // Utility class
    }

    /**
     * Append the provided message to the log file, creating it on first use.
     *
     * @param message text to log; null is logged as the literal "null"
     */
    public static void logMessage(String message) {
        String safeMessage = message == null ? "null" : message;
        String entry = String.format("[%s] %s%n",
                LocalDateTime.now().format(TIMESTAMP_FORMAT),
                safeMessage);

        try {
            Path directory = LOG_FILE_PATH.getParent();
            if (directory != null) {
                Files.createDirectories(directory);
            }

            Files.write(LOG_FILE_PATH,
                    entry.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Failed to write log message: " + e.getMessage());
        }
    }
}
