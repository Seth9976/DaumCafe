package c;

public abstract class b {
    public static final StackTraceElement access$artificialFrame(Throwable throwable0, String s) {
        StackTraceElement stackTraceElement0 = throwable0.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE." + s, "_", stackTraceElement0.getFileName(), stackTraceElement0.getLineNumber());
    }

    public static final String getARTIFICIAL_FRAME_PACKAGE_NAME() [...] // Inlined contents
}

