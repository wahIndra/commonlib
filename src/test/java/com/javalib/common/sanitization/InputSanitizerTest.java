package com.javalib.common.sanitization;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InputSanitizerTest {

    @Test
    public void testSanitizeForHtml() {
        String input = "<script>alert('xss')</script>";
        String expected = "&lt;script&gt;alert(&#39;xss&#39;)&lt;/script&gt;";
        assertEquals(expected, InputSanitizer.sanitizeForHtml(input));
    }

    @Test
    public void testSanitizeForHtmlAttribute() {
        String input = "\"><script>alert(1)</script>";
        // OWASP encoder behavior for attributes might vary slightly but generally
        // encodes quotes
        String result = InputSanitizer.sanitizeForHtmlAttribute(input);
        assertNotNull(result);
        assertFalse(result.contains("<"));
        assertFalse(result.contains("\""));
    }

    @Test
    public void testSanitizeForJavaScript() {
        String input = "'; alert(1); //";
        String result = InputSanitizer.sanitizeForJavaScript(input);
        assertNotNull(result);
        // Should be encoded to prevent breaking out of string context
        assertTrue(result.contains("\\x27"));
    }

    @Test
    public void testCleanString() {
        String input = "  Hello\u0000World  ";
        String expected = "HelloWorld";
        assertEquals(expected, InputSanitizer.cleanString(input));
    }

    @Test
    public void testNullInputs() {
        assertNull(InputSanitizer.sanitizeForHtml(null));
        assertNull(InputSanitizer.sanitizeForHtmlAttribute(null));
        assertNull(InputSanitizer.sanitizeForJavaScript(null));
        assertNull(InputSanitizer.cleanString(null));
        assertNull(InputSanitizer.cleanString(null));
    }

    @Test
    public void testCleanToAlphanumeric() {
        String input = "Hello @ World! 123 #$%";
        String expected = "Hello World 123";
        assertEquals(expected, InputSanitizer.cleanToAlphanumeric(input));
    }

    @Test
    public void testCleanToAlphanumericDoubleSpaces() {
        String input = "Hello   World  123";
        String expected = "Hello World 123";
        assertEquals(expected, InputSanitizer.cleanToAlphanumeric(input));
    }

    @Test
    public void testCleanToAlphanumericNull() {
        assertNull(InputSanitizer.cleanToAlphanumeric(null));
    }

    @Test
    public void testTruncate() {
        String input = "Hello World";
        assertEquals("Hello", InputSanitizer.truncate(input, 5));
    }

    @Test
    public void testTruncateLongerLength() {
        String input = "Hello";
        assertEquals("Hello", InputSanitizer.truncate(input, 10));
    }

    @Test
    public void testTruncateNull() {
        assertNull(InputSanitizer.truncate(null, 5));
    }

    @Test
    public void testTruncateNegative() {
        assertEquals("", InputSanitizer.truncate("Hello", -1));
    }
}
