package demo.karate;

import io.karatelabs.core.Runner;
import io.karatelabs.core.SuiteResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(TestFailureLogger.class)
class HelloRunner {
    @Test
    void testHello() {
        SuiteResult result = Runner.path("classpath:demo/karate/hello.feature").parallel(1);
        assertTrue(result.isPassed(), () -> String.join("\n", result.getErrors()));
    }
}
