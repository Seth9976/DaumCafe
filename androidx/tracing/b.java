package androidx.tracing;

import android.os.Trace;

public abstract class b {
    public static void beginSection(String s) {
        Trace.beginSection(s);
    }

    public static void endSection() {
        Trace.endSection();
    }
}

