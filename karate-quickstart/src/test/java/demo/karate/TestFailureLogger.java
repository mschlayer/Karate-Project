package demo.karate;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class TestFailureLogger implements TestWatcher {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestFailureLogger.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        LOGGER.error("Test fehlgeschlagen: {}", context.getDisplayName(), cause);
    }
}
