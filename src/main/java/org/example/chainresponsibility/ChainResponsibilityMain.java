package org.example.chainresponsibility;

/**
 * Demonstrates why using <b>private</b> for {@code nextLogger} in
 * the Chain of Responsibility pattern is a better design choice.
 *
 * <h2>Key Reasons</h2>
 *
 * <b>1. Encapsulation (Information Hiding)</b><br>
 * - {@code nextLogger} is an internal detail of chain linking. <br>
 * - Keeping it private ensures only the base class manages the chain. <br>
 * - Subclasses focus only on handling messages, not chain management. <br>
 * - Aligns with the OOP principle of encapsulation. <br><br>
 *
 * <b>2. Single Responsibility Principle (SRP)</b><br>
 * - Base class: manages chain linking + request forwarding. <br>
 * - Subclasses: handle specific log levels. <br>
 * - With private, responsibilities remain clean and separated. <br><br>
 *
 * <b>3. Liskov Substitution Principle (LSP)</b><br>
 * - Private prevents subclasses from breaking chain logic. <br>
 * - With protected, a subclass could misuse {@code nextLogger}
 *   (e.g., stop forwarding unexpectedly). <br>
 *
 * <pre>
 * // Example of a bad subclass with protected
 * class EvilLogger extends Logger {
 *     @Override
 *     protected boolean handleMessage(String level, String message) {
 *         System.out.println("I’ll just stop the chain here 😈");
 *         return true; // breaks expected behavior
 *     }
 * }
 * </pre>
 *
 * <b>4. Open/Closed Principle</b><br>
 * - With private, subclasses only extend behavior via {@code handleMessage()}. <br>
 * - With protected, subclasses can alter chain logic, making the design fragile. <br><br>
 *
 * <b>5. Cleaner, Less Verbose Code</b><br>
 * - Forwarding logic stays in the base class. <br>
 * - Subclasses stay short and focused, improving readability. <br><br>
 *
 * <h2>Conclusion</h2>
 * Using <b>private</b> for {@code nextLogger} provides
 * stronger encapsulation, aligns with SOLID principles,
 * and results in a cleaner, more maintainable design.
 */
public class ChainResponsibilityMain {
    public static void main(String[] args) {
        Logger infoLogger = new InfoLogger();
        Logger warnLogger = new WarnLogger();
        Logger errorLogger = new ErrorLogger();
        infoLogger.setNextLogger(warnLogger);
        warnLogger.setNextLogger(errorLogger);

        infoLogger.logMessage("WARN", "This is the Info message");
        infoLogger.logMessage("WARN", "This is the Warn message");
        infoLogger.logMessage("ERROR", "This is the Error message");

    }
}
