package q6;

import android.os.Trace;

public abstract class b {
    public static void popTrace() {
        Trace.endSection();
    }

    public static void pushTrace(String s) {
        Trace.beginSection(s);
    }
}

