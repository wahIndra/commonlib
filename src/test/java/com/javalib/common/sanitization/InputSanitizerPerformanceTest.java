package com.javalib.common.sanitization;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InputSanitizerPerformanceTest {

    @Test
    public void testPerformanceAndStability() {
        String input = "Some input string with @#$ special characters and   multiple spaces   to clean 1234567890";
        int iterations = 1000000;

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < iterations; i++) {
            String cleaned = InputSanitizer.cleanToAlphanumeric(input);
            assertNotNull(cleaned);
            String truncated = InputSanitizer.truncate(cleaned, 10);
            assertNotNull(truncated);

            // Basic check to ensure JVM doesn't optimize away the calls (though unlikely
            // with side-effect free code unless we use the result)
            if (i % 100000 == 0) {
                assertTrue(cleaned.length() > 0);
            }
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("Performance Test: " + iterations + " iterations took " + duration + "ms");

        // Assert that it runs within a reasonable time (e.g., < 2 seconds for 1M ops)
        // Adjust based on environment, but 1M simple regex ops should be fast.
        // Giving a generous buffer.
        assertTrue(duration < 5000, "Performance test took too long: " + duration + "ms");
    }
}
