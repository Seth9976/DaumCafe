package androidx.tracing;

import android.os.Build.VERSION;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class a {
    public static long a;
    public static Method b;
    public static Method c;
    public static Method d;
    public static Method e;
    public static boolean f;

    public static void a(String s, Exception exception0) {
        if(exception0 instanceof InvocationTargetException) {
            Throwable throwable0 = exception0.getCause();
            throw throwable0 instanceof RuntimeException ? ((RuntimeException)throwable0) : new RuntimeException(throwable0);
        }
        Log.v("Trace", "Unable to call " + s + " via reflection", exception0);
    }

    public static void beginAsyncSection(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            c.beginAsyncSection(s, v);
            return;
        }
        try {
            if(a.c == null) {
                a.c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            a.c.invoke(null, a.a, s, v);
            return;
        }
        catch(Exception exception0) {
        }
        a.a("asyncTraceBegin", exception0);
    }

    public static void beginSection(String s) {
        b.beginSection(s);
    }

    public static void endAsyncSection(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            c.endAsyncSection(s, v);
            return;
        }
        try {
            if(a.d == null) {
                a.d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            a.d.invoke(null, a.a, s, v);
            return;
        }
        catch(Exception exception0) {
        }
        a.a("asyncTraceEnd", exception0);
    }

    public static void endSection() {
        b.endSection();
    }

    public static void forceEnableAppTracing() {
        if(Build.VERSION.SDK_INT < 0x1F && !a.f) {
            try {
                a.f = true;
                Trace.class.getMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            }
            catch(Exception exception0) {
                a.a("setAppTracingAllowed", exception0);
            }
        }
    }

    public static boolean isEnabled() {
        if(Build.VERSION.SDK_INT >= 29) {
            return c.isEnabled();
        }
        try {
            Class class0 = Trace.class;
            if(a.b == null) {
                a.a = class0.getField("TRACE_TAG_APP").getLong(null);
                a.b = class0.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean)a.b.invoke(null, a.a)).booleanValue();
        }
        catch(Exception exception0) {
        }
        a.a("isTagEnabled", exception0);
        return false;
    }

    public static void setCounter(String s, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            c.setCounter(s, v);
            return;
        }
        try {
            if(a.e == null) {
                a.e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            a.e.invoke(null, a.a, s, v);
            return;
        }
        catch(Exception exception0) {
        }
        a.a("traceCounter", exception0);
    }
}

