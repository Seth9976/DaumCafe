package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

public abstract class u {
    public static final long a;
    public static final Method b;
    public static final Method c;
    public static final Method d;
    public static final Method e;

    static {
        Class class0 = String.class;
        Class class1 = Trace.class;
        if(Build.VERSION.SDK_INT < 29) {
            try {
                u.a = class1.getField("TRACE_TAG_APP").getLong(null);
                Class class2 = Long.TYPE;
                u.b = class1.getMethod("isTagEnabled", class2);
                Class class3 = Integer.TYPE;
                u.c = class1.getMethod("asyncTraceBegin", class2, class0, class3);
                u.d = class1.getMethod("asyncTraceEnd", class2, class0, class3);
                u.e = class1.getMethod("traceCounter", class2, class0, class3);
            }
            catch(Exception exception0) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", exception0);
            }
        }
    }

    public static void beginAsyncSection(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            t.a(s, v);
            return;
        }
        try {
            u.c.invoke(null, u.a, s, v);
        }
        catch(Exception unused_ex) {
            Log.v("TraceCompat", "Unable to invoke asyncTraceBegin() via reflection.");
        }
    }

    public static void beginSection(String s) {
        Trace.beginSection(s);
    }

    public static void endAsyncSection(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            t.b(s, v);
            return;
        }
        try {
            u.d.invoke(null, u.a, s, v);
        }
        catch(Exception unused_ex) {
            Log.v("TraceCompat", "Unable to invoke endAsyncSection() via reflection.");
        }
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static boolean isEnabled() {
        if(Build.VERSION.SDK_INT >= 29) {
            return t.c();
        }
        try {
            return ((Boolean)u.b.invoke(null, u.a)).booleanValue();
        }
        catch(Exception unused_ex) {
            Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
            return false;
        }
    }

    public static void setCounter(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            t.d(s, ((long)v));
            return;
        }
        try {
            u.e.invoke(null, u.a, s, v);
        }
        catch(Exception unused_ex) {
            Log.v("TraceCompat", "Unable to invoke traceCounter() via reflection.");
        }
    }
}

