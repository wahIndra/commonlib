package com.javalib.common.sanitization;

import org.owasp.encoder.Encode;
import org.apache.commons.text.StringEscapeUtils;

/**
 * Utility class for sanitizing user inputs to prevent common security
 * vulnerabilities.
 * Compatible with Java 1.8+.
 */
public class InputSanitizer {

    private InputSanitizer() {
        // Prevent instantiation
    }

    /**
     * Sanitizes the input string for safe inclusion in HTML content.
     * This method encodes characters that have special meaning in HTML.
     * 
     * @param input The input string to sanitize.
     * @return The sanitized string, or null if input is null.
     */
    public static String sanitizeForHtml(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forHtml(input);
    }

    /**
     * Sanitizes the input string for safe inclusion in HTML attributes.
     * 
     * @param input The input string to sanitize.
     * @return The sanitized string, or null if input is null.
     */
    public static String sanitizeForHtmlAttribute(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forHtmlAttribute(input);
    }

    /**
     * Sanitizes the input string for safe inclusion in JavaScript blocks.
     * 
     * @param input The input string to sanitize.
     * @return The sanitized string, or null if input is null.
     */
    public static String sanitizeForJavaScript(String input) {
        if (input == null) {
            return null;
        }
        return Encode.forJavaScript(input);
    }

    /**
     * Basic string cleaning: trims whitespace and removes non-printable characters.
     * 
     * @param input The input string to clean.
     * @return The cleaned string, or null if input is null.
     */
    public static String cleanString(String input) {
        if (input == null) {
            return null;
        }
        // Remove non-printable characters and trim
        String cleaned = input.replaceAll("[\\p{Cntrl}&&[^\r\n\t]]", "");
        return cleaned.trim();
    }

    /**
     * Cleans the input string to contain only alphanumeric characters (a-z, A-Z,
     * 0-9).
     * All other characters are replaced with a single space.
     * Multiple spaces are collapsed into a single space.
     * The result is trimmed.
     * 
     * @param input The input string to clean.
     * @return The cleaned alphanumeric string, or null if input is null.
     */
    public static String cleanToAlphanumeric(String input) {
        if (input == null) {
            return null;
        }
        // Replace non-alphanumeric characters with space
        String replaced = input.replaceAll("[^a-zA-Z0-9]", " ");
        // Collapse multiple spaces into one and trim
        return replaced.replaceAll("\\s+", " ").trim();
    }

    /**
     * Truncates the input string to the specified maximum length.
     * 
     * @param input     The input string to truncate.
     * @param maxLength The maximum length of the result.
     * @return The truncated string, or null if input is null. Returns empty string
     *         if maxLength is negative.
     */
    public static String truncate(String input, int maxLength) {
        if (input == null) {
            return null;
        }
        if (maxLength < 0) {
            return "";
        }
        if (input.length() <= maxLength) {
            return input;
        }
        return input.substring(0, maxLength);
    }
}
