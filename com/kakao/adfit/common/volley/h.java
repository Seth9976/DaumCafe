package com.kakao.adfit.common.volley;

import B.e;
import android.os.SystemClock;
import android.util.Log;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public abstract class h {
    static class a {
        static class com.kakao.adfit.common.volley.h.a.a {
            public final String a;
            public final long b;
            public final long c;

            public com.kakao.adfit.common.volley.h.a.a(String s, long v, long v1) {
                super();
                this.a = s;
                this.b = v;
                this.c = v1;
            }
        }

        private final List a;
        private boolean b;
        public static final boolean c;

        static {
            a.c = h.b;
        }

        public a() {
            super();
            this.a = new ArrayList();
            this.b = false;
        }

        private long a() {
            if(this.a.size() == 0) {
                return 0L;
            }
            long v = ((com.kakao.adfit.common.volley.h.a.a)this.a.get(0)).c;
            return ((com.kakao.adfit.common.volley.h.a.a)j0.l(1, this.a)).c - v;
        }

        public void a(String s) {
            __monitor_enter(this);
            try {
                this.b = true;
                long v = this.a();
                if(v > 0L) {
                    long v1 = ((com.kakao.adfit.common.volley.h.a.a)this.a.get(0)).c;
                    h.b("(%-4d ms) %s", new Object[]{v, s});
                    Iterator iterator0 = this.a.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            goto label_15;
                        }
                        Object object0 = iterator0.next();
                        h.b("(+%-4d) [%2d] %s", new Object[]{((long)(((com.kakao.adfit.common.volley.h.a.a)object0).c - v1)), ((com.kakao.adfit.common.volley.h.a.a)object0).b, ((com.kakao.adfit.common.volley.h.a.a)object0).a});
                        v1 = ((com.kakao.adfit.common.volley.h.a.a)object0).c;
                    }
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_15:
            __monitor_exit(this);
            return;
        label_17:
            __monitor_exit(this);
        }

        public void a(String s, long v) {
            __monitor_enter(this);
            try {
                if(this.b) {
                    throw new IllegalStateException("Marker added to finished log");
                }
                com.kakao.adfit.common.volley.h.a.a h$a$a0 = new com.kakao.adfit.common.volley.h.a.a(s, v, SystemClock.elapsedRealtime());
                this.a.add(h$a$a0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }

        @Override
        public void finalize() {
            if(!this.b) {
                this.a("Request on the loose");
                h.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }
    }

    public static String a = "AdFitNet";
    public static boolean b;
    private static final String c;

    static {
        h.b = Log.isLoggable("AdFitNet", 2);
        h.c = h.class.getName();
    }

    private static String a(String s, Object[] arr_object) {
        if(arr_object != null) {
            s = String.format(Locale.US, s, arr_object);
        }
        StackTraceElement[] arr_stackTraceElement = new Throwable().fillInStackTrace().getStackTrace();
        for(int v = 2; v < arr_stackTraceElement.length; ++v) {
            if(!arr_stackTraceElement[v].getClassName().equals(h.c)) {
                String s1 = arr_stackTraceElement[v].getClassName();
                String s2 = s1.substring(s1.lastIndexOf(46) + 1);
                StringBuilder stringBuilder0 = e.x(s2.substring(s2.lastIndexOf(36) + 1), ".");
                stringBuilder0.append(arr_stackTraceElement[v].getMethodName());
                return j0.r(z.n("[", Thread.currentThread().getId(), "] ", stringBuilder0.toString()), ": ", s);
            }
        }
        return j0.r(z.n("[", Thread.currentThread().getId(), "] ", "<unknown>"), ": ", s);
    }

    public static void a(Throwable throwable0, String s, Object[] arr_object) {
        Log.e(h.a, h.a(s, arr_object), throwable0);
    }

    public static void b(String s, Object[] arr_object) {
        Log.d(h.a, h.a(s, arr_object));
    }

    public static void c(String s, Object[] arr_object) {
        Log.e(h.a, h.a(s, arr_object));
    }

    public static void d(String s, Object[] arr_object) {
        if(h.b) {
            Log.v(h.a, h.a(s, arr_object));
        }
    }

    public static void e(String s, Object[] arr_object) {
        Log.wtf(h.a, h.a(s, arr_object));
    }
}

