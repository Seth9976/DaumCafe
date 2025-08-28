package androidx.core.os;

import android.os.Trace;

public abstract class t {
    public static void a(String s, int v) {
        Trace.beginAsyncSection(s, v);
    }

    public static void b(String s, int v) {
        Trace.endAsyncSection(s, v);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }

    public static void d(String s, long v) {
        Trace.setCounter(s, v);
    }
}

