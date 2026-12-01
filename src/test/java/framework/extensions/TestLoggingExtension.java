package framework.extensions;

import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.Optional;

public class TestLoggingExtension implements BeforeEachCallback, TestWatcher {

    private static final Logger LOG = LoggerFactory.getLogger(TestLoggingExtension.class);

    private static final String MDC_KEY = "test";

    @Override
    public void beforeEach(ExtensionContext context) {
        MDC.put(MDC_KEY, context.getRequiredTestMethod().getName());
        LOG.info("========== START: {} ==========", testName(context));
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        LOG.info("========== PASSED: {} ==========", testName(context));
        MDC.remove(MDC_KEY);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        LOG.error("========== FAILED: {} | {} ==========", testName(context), cause.toString());
        MDC.remove(MDC_KEY);
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        LOG.warn("========== ABORTED: {} | {} ==========", testName(context), cause.toString());
        MDC.remove(MDC_KEY);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        LOG.warn("========== DISABLED: {} | {} ==========", testName(context), reason.orElse("no reason"));
    }

    private String testName(ExtensionContext context) {
        String className = context.getRequiredTestClass().getSimpleName();
        String methodName = context.getRequiredTestMethod().getName();
        return className + "." + methodName + " [" + context.getDisplayName() + "]";
    }
}
