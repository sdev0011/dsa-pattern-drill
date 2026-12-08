package drill.common;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.opentest4j.TestAbortedException;

/**
 * Registered for every test (see junit-platform.properties).
 * A method that still throws UnsupportedOperationException("TODO") is reported
 * as SKIPPED, not FAILED, so the build stays green while you work through the list.
 * Once you write the method, its tests run for real.
 */
public class TodoSkip implements TestExecutionExceptionHandler {
    @Override
    public void handleTestExecutionException(ExtensionContext ctx, Throwable t) throws Throwable {
        if (t instanceof UnsupportedOperationException && "TODO".equals(t.getMessage())) {
            throw new TestAbortedException("Not solved yet");
        }
        throw t;
    }
}
