# Java Common Lib

A standalone Java library compatible with Java 1.8 to 21, providing common utilities for Java development.

## Features

### Input Sanitization (`InputSanitizer`)
- **XSS Prevention**: 
    - `sanitizeForHtml(String)`
    - `sanitizeForHtmlAttribute(String)`
    - `sanitizeForJavaScript(String)`
- **String Cleaning**:
    - `cleanString(String)`: Trims and removes non-printable characters.
    - `cleanToAlphanumeric(String)`: Retains only a-z, A-Z, 0-9. Collapses multiple spaces.
- **Truncation**:
    - `truncate(String, int)`: Safely truncates strings to a maximum length.

## Installation

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.javalib.common</groupId>
    <artifactId>javacommonlib</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## Usage

```java
import com.javalib.common.sanitization.InputSanitizer;

public class Example {
    public void demo() {
        String unsafe = "<script>alert('xss')</script>";
        String safe = InputSanitizer.sanitizeForHtml(unsafe);
        
        String messy = "Hello   World! @#$";
        String clean = InputSanitizer.cleanToAlphanumeric(messy); // "Hello World"
    }
}
```

## Requirements
- Java 1.8 or higher
