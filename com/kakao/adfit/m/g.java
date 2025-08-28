package com.kakao.adfit.m;

import android.content.Context;
import com.kakao.adfit.n.f;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

public final class g {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final g a(Context context0) {
            g g1;
            A.checkNotNullParameter(context0, "context");
            g g0 = g.e;
            if(g0 == null) {
                __monitor_enter(this);
                try {
                    g1 = g.e;
                    if(g1 == null) {
                        Context context1 = context0.getApplicationContext();
                        A.checkNotNullExpressionValue(context1, "context.applicationContext");
                        g1 = new g(context1, null);
                        g.e = g1;
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                __monitor_exit(this);
                return g1;
            }
            return g0;
        }

        public final void a(String s, String s1) {
            A.checkNotNullParameter(s, "adUnitId");
            A.checkNotNullParameter(s1, "actionId");
            g g0 = g.e;
            if(g0 != null) {
                g0.a(s, s1);
            }
        }

        public final void b(Context context0) {
            A.checkNotNullParameter(context0, "context");
            this.a(context0);
        }
    }

    private final l a;
    private final LinkedBlockingQueue b;
    private Thread c;
    public static final a d;
    private static volatile g e;

    static {
        g.d = new a(null);
    }

    private g(Context context0) {
        static final class c extends Lambda implements U7.a {
            final Context a;

            public c(Context context0) {
                this.a = context0;
                super(0);
            }

            public final e a() {
                return new e(this.a);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }

        super();
        this.a = n.lazy(new c(context0));
        this.b = new LinkedBlockingQueue();
    }

    public g(Context context0, s s0) {
        this(context0);
    }

    public final void a(String s, String s1) {
        A.checkNotNullParameter(s, "adUnitId");
        A.checkNotNullParameter(s1, "actionId");
        com.kakao.adfit.m.a a0 = new com.kakao.adfit.m.a(s, s1);
        this.b.offer(a0);
        Thread thread0 = this.b();
        if(thread0 != null) {
            thread0.start();
        }
    }

    private final Thread b() {
        final class b extends FunctionReferenceImpl implements U7.a {
            public b(Object object0) {
                super(0, object0, g.class, "work", "work()V", 0);
            }

            public final void a() {
                g.b(((g)this.receiver));
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        Thread thread0;
        __monitor_enter(this);
        try {
            if(this.c == null) {
                thread0 = N7.b.thread$default(false, false, null, null, 10, new b(this), 14, null);
                this.c = thread0;
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return thread0;
    label_10:
        __monitor_exit(this);
        return null;
    }

    public static final void b(g g0) {
        g0.f();
    }

    private final boolean c() {
        __monitor_enter(this);
        try {
            if(this.b.isEmpty() || Thread.currentThread().isInterrupted()) {
                this.c = null;
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_7:
        __monitor_exit(this);
        return true;
    label_9:
        __monitor_exit(this);
        return false;
    }

    private final e d() {
        return (e)this.a.getValue();
    }

    private final void e() {
        com.kakao.adfit.m.a a0 = (com.kakao.adfit.m.a)this.b.poll();
        if(a0 == null) {
            return;
        }
        while(true) {
            do {
            label_3:
                this.d().a(a0);
                a0 = (com.kakao.adfit.m.a)this.b.poll();
            }
            while(a0 != null);
            f.d("flush ActionLog");
            this.d().b();
            try {
                a0 = (com.kakao.adfit.m.a)this.b.poll(20L, TimeUnit.SECONDS);
                if(a0 != null) {
                    goto label_3;
                }
            }
            catch(Exception unused_ex) {
            }
            break;
        }
    }

    private final void f() {
        do {
            this.e();
        }
        while(!this.c());
    }
}

