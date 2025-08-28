package R5;

import java.util.Stack;

public final class e {
    public final e cause;
    public final String className;
    public final String localizedMessage;
    public final StackTraceElement[] stacktrace;

    public e(String s, String s1, StackTraceElement[] arr_stackTraceElement, e e0) {
        super();
        this.localizedMessage = s;
        this.className = s1;
        this.stacktrace = arr_stackTraceElement;
        this.cause = e0;
    }

    public static e makeTrimmedThrowableData(Throwable throwable0, d d0) {
        Stack stack0 = new Stack();
        while(throwable0 != null) {
            stack0.push(throwable0);
            throwable0 = throwable0.getCause();
        }
        e e0;
        for(e0 = null; !stack0.isEmpty(); e0 = new e(throwable1.getLocalizedMessage(), throwable1.getClass().getName(), d0.getTrimmedStackTrace(throwable1.getStackTrace()), e0)) {
            Throwable throwable1 = (Throwable)stack0.pop();
        }
        return e0;
    }
}

