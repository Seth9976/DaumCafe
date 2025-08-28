package bc;

import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import net.daum.android.cafe.log.Logger.Tag;

public final class d {
    public static final int $stable = 0;
    public static final int ASSERT = 7;
    public static final c Companion = null;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    public String a;
    public Set b;
    public Set c;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d() {
        super();
    }

    public static final void access$setDebuggable$p(d d0, boolean z) {
        d0.getClass();
    }

    public static final void access$setDefaultTag$p(d d0, String s) {
        d0.getClass();
    }

    public static final void access$setIgnoreStackSet$p(d d0, Set set0) {
        d0.b = set0;
    }

    public static final void access$setIgnoreTag$p(d d0, Set set0) {
        d0.c = set0;
    }

    public static final void access$setLoggerLevel$p(d d0, int v) {
        d0.getClass();
    }

    public static final void access$setStackPrefix$p(d d0, String s) {
        d0.a = s;
    }

    public final String getMessageWithTrace(String s) {
        StackTraceElement stackTraceElement0;
        A.checkNotNullParameter(s, "message");
        StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
        A.checkNotNull(arr_stackTraceElement);
        String s1 = d.class.getCanonicalName();
        for(int v = 0; true; ++v) {
            stackTraceElement0 = null;
            if(v >= arr_stackTraceElement.length) {
                break;
            }
            StackTraceElement stackTraceElement1 = arr_stackTraceElement[v];
            String s2 = stackTraceElement1.getClassName();
            A.checkNotNullExpressionValue(s2, "getClassName(...)");
            if(this.b != null && !this.b.contains(s2)) {
                A.checkNotNull(s1);
                if(!N.startsWith$default(s2, s1, false, 2, null)) {
                    String s3 = this.a;
                    if(s3 != null) {
                        A.checkNotNull(s3);
                        if(N.startsWith$default(s2, s3, false, 2, null)) {
                            stackTraceElement0 = stackTraceElement1;
                            break;
                        }
                        continue;
                    }
                    stackTraceElement0 = stackTraceElement1;
                    break;
                }
            }
        }
        if(stackTraceElement0 == null) {
            return j0.n(2, "%s %s", "format(...)", new Object[]{"", s});
        }
        String s4 = stackTraceElement0.getClassName();
        String s5 = stackTraceElement0.getMethodName();
        int v1 = stackTraceElement0.getLineNumber();
        String s6 = String.format(Locale.US, "{%s}-[%s.%s():%d]", Arrays.copyOf(new Object[]{Thread.currentThread().getName(), s4, s5, v1}, 4));
        A.checkNotNullExpressionValue(s6, "format(...)");
        return j0.n(2, "%s %s", "format(...)", new Object[]{s6, s});
    }

    public final boolean isIgnoreTag(Logger.Tag logger$Tag0) {
        return this.c == null ? false : s0.contains(this.c, logger$Tag0);
    }
}

