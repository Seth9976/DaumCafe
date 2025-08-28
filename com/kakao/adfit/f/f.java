package com.kakao.adfit.f;

import android.content.Context;
import com.kakao.adfit.common.matrix.transport.HttpTransport;
import com.kakao.adfit.j.a;
import com.kakao.adfit.k.e;
import com.kakao.adfit.k.g;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.G;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class f implements d {
    public static final f a;
    private static AtomicReference b;

    static {
        f.a = new f();
        f.b = new AtomicReference(new j());
    }

    private f() {
        super();
    }

    private final d a() {
        Object object0 = f.b.get();
        A.checkNotNullExpressionValue(object0, "clientReference.get()");
        return (d)object0;
    }

    private final com.kakao.adfit.j.d a(Context context0) {
        b b0 = b.f.a("https://12d029c63a9c4e43a254188dcb3a95d0@aem-kakao-collector.onkakao.net/3039");
        e e0 = new e();
        return new com.kakao.adfit.j.b(new HttpTransport(b0, e0, new com.kakao.adfit.k.b(), null, 0, 0, 56, null), new a(context0), new com.kakao.adfit.g.b(context0, 10, e0), 10);
    }

    private final Queue a(int v) {
        Queue queue0 = com.kakao.adfit.k.j.a(new com.kakao.adfit.k.a(v));
        A.checkNotNullExpressionValue(queue0, "synchronizedQueue(Circul…FifoQueue(maxBreadcrumb))");
        return queue0;
    }

    public static Queue a(f f0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 100;
        }
        return f0.a(v);
    }

    private final void a(d d0) {
        f.b.set(d0);
    }

    @Override  // com.kakao.adfit.f.d
    public i a(h h0, Object object0) {
        A.checkNotNullParameter(h0, "event");
        return this.a().a(h0, object0);
    }

    public final i a(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        return this.a(throwable0, null);
    }

    public i a(Throwable throwable0, Object object0) {
        return com.kakao.adfit.f.d.a.a(this, throwable0, object0);
    }

    @Override  // com.kakao.adfit.f.d
    public void a(com.kakao.adfit.i.b b0) {
        A.checkNotNullParameter(b0, "breadcrumb");
        this.a().a(b0);
    }

    private final List b(Context context0) {
        g g0 = new g(h0.emptyList(), f0.listOf("com.kakao.adfit"));
        return h0.listOf(new c[]{new com.kakao.adfit.f.e(new com.kakao.adfit.k.h(g0, false, 2, null), new com.kakao.adfit.k.f(g0)), new com.kakao.adfit.f.a(context0)});
    }

    public final Throwable b(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "t");
        StackTraceElement[] arr_stackTraceElement = throwable0.getStackTrace();
        if(arr_stackTraceElement == null) {
            return throwable0;
        }
        int v;
        for(v = 0; true; ++v) {
            if(v >= arr_stackTraceElement.length) {
                v = -1;
                break;
            }
            String s = arr_stackTraceElement[v].getClassName();
            if(s != null) {
                A.checkNotNullExpressionValue(s, "className");
                if(!N.startsWith$default(s, "com.kakao.adfit", false, 2, null)) {
                    continue;
                }
                break;
            }
        }
        if(v > 0) {
            throwable0.setStackTrace(((StackTraceElement[])G.copyOfRange(arr_stackTraceElement, 0, v)));
        }
        return throwable0;
    }

    public final boolean b() {
        return !(f.b.get() instanceof j);
    }

    public final void c(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(this.b()) {
            return;
        }
        Context context1 = context0.getApplicationContext();
        if(context1 != null) {
            context0 = context1;
        }
        __monitor_enter(this);
        try {
            f f0 = f.a;
            if(!f0.b()) {
                f0.a(new com.kakao.adfit.f.g(f0.b(context0), f0.a(context0), f.a(f0, 0, 1, null)));
                goto label_14;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        com.kakao.adfit.n.f.d("Matrix is initialized.");
        return;
    label_17:
        __monitor_exit(this);
    }
}

