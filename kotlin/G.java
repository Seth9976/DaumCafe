package kotlin;

import P7.c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.jvm.internal.A;

public class g {
    public g() {
        super();
    }

    public static void addSuppressed(Throwable throwable0, Throwable throwable1) {
        A.checkNotNullParameter(throwable0, "<this>");
        A.checkNotNullParameter(throwable1, "exception");
        if(throwable0 != throwable1) {
            c.IMPLEMENTATIONS.addSuppressed(throwable0, throwable1);
        }
    }

    public static final StackTraceElement[] getStackTrace(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        StackTraceElement[] arr_stackTraceElement = throwable0.getStackTrace();
        A.checkNotNull(arr_stackTraceElement);
        return arr_stackTraceElement;
    }

    public static void getStackTrace$annotations(Throwable throwable0) {
    }

    public static final List getSuppressedExceptions(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        return c.IMPLEMENTATIONS.getSuppressed(throwable0);
    }

    public static void getSuppressedExceptions$annotations(Throwable throwable0) {
    }

    public static String stackTraceToString(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        StringWriter stringWriter0 = new StringWriter();
        PrintWriter printWriter0 = new PrintWriter(stringWriter0);
        throwable0.printStackTrace(printWriter0);
        printWriter0.flush();
        String s = stringWriter0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }
}

