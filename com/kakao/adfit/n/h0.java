package com.kakao.adfit.n;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h0 {
    public static final class a {
        private final String a;
        private final View b;
        private long c;
        private float d;
        private int e;
        private int f;
        private float g;
        public U7.a h;

        public a(String s, View view0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(view0, "targetView");
            super();
            this.a = s;
            this.b = view0;
            this.c = 1000L;
            this.d = 0.5f;
            Context context0 = view0.getContext();
            A.checkNotNullExpressionValue(context0, "targetView.context");
            this.e = j.b(context0, 200);
            Context context1 = view0.getContext();
            A.checkNotNullExpressionValue(context1, "targetView.context");
            this.f = j.b(context1, 50);
            Context context2 = view0.getContext();
            A.checkNotNullExpressionValue(context2, "targetView.context");
            this.g = h0.m.a(context2);
        }

        public final a a(U7.a a0) {
            A.checkNotNullParameter(a0, "onViewable");
            this.b(a0);
            return this;
        }

        public final h0 a() {
            return new h0(this, null);
        }

        public final void a(float f) {
            this.d = f;
        }

        public final void a(int v) {
            this.f = v;
        }

        public final void a(long v) {
            this.c = v;
        }

        public final float b() {
            return this.d;
        }

        public final void b(int v) {
            this.e = v;
        }

        public final void b(U7.a a0) {
            A.checkNotNullParameter(a0, "<set-?>");
            this.h = a0;
        }

        public final long c() {
            return this.c;
        }

        public final int d() {
            return this.f;
        }

        public final int e() {
            return this.e;
        }

        public final String f() {
            return this.a;
        }

        public final U7.a g() {
            U7.a a0 = this.h;
            if(a0 != null) {
                return a0;
            }
            A.throwUninitializedPropertyAccessException("onViewable");
            return null;
        }

        public final float h() {
            return this.g;
        }

        public final View i() {
            return this.b;
        }
    }

    public static final class b {
        private b() {
            super();
        }

        public b(s s0) {
            this();
        }

        private final float a(float f) {
            if(Float.compare(0.0f, f) > 0 || f > 1.0f) {
                return f <= 0.0f ? 0.0f : 1.0f;
            }
            return f;
        }

        public static final float a(b h0$b0, float f) {
            return h0$b0.a(f);
        }

        public final float a(Context context0) {
            A.checkNotNullParameter(context0, "context");
            return this.b(context0) ? 0.72f : 0.0f;
        }

        private final boolean b(Context context0) {
            try {
                String s = context0.getPackageName();
                ApplicationInfo applicationInfo0 = context0.getPackageManager().getApplicationInfo(s, 0x80);
                A.checkNotNullExpressionValue(applicationInfo0, "context.packageManager.g…ageManager.GET_META_DATA)");
                return applicationInfo0.metaData.getBoolean("com.kakao.adfit.alphalayer", false);
            }
            catch(Exception exception0) {
                f.a(("Failed to get a meta-data: " + exception0), exception0);
                return false;
            }
        }
    }

    private final String a;
    private final View b;
    private final long c;
    private final float d;
    private final int e;
    private final int f;
    private final float g;
    private final U7.a h;
    private final long i;
    private c j;
    private long k;
    private float l;
    public static final b m;

    static {
        h0.m = new b(null);
    }

    private h0(a h0$a0) {
        public static final class c extends Handler {
            final h0 a;

            public c(h0 h00, Looper looper0) {
                this.a = h00;
                super(looper0);
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                A.checkNotNullParameter(message0, "msg");
                if(message0.what == 0) {
                    h0.a(this.a);
                }
            }
        }

        super();
        this.a = h0$a0.f();
        this.b = h0$a0.i();
        long v = Math.max(h0$a0.c(), 0L);
        this.c = v;
        this.d = b.a(h0.m, h0$a0.b());
        this.e = h0$a0.e();
        this.f = h0$a0.d();
        this.g = b.a(h0.m, h0$a0.h());
        this.h = h0$a0.g();
        this.i = Math.max(v / 5L, 500L);
        this.j = new c(this, Looper.getMainLooper());
        this.k = -1L;
        this.l = -1.0f;
    }

    public h0(a h0$a0, s s0) {
        this(h0$a0);
    }

    private final void a() {
        if(this.b()) {
            this.h.invoke();
            return;
        }
        this.j.sendEmptyMessageDelayed(0, this.i);
    }

    public static final void a(h0 h00) {
        h00.a();
    }

    private final boolean b() {
        if(!this.b.hasWindowFocus()) {
            this.k = -1L;
            this.l = -1.0f;
            return false;
        }
        float f = i0.a(this.b, this.e, this.f, this.g);
        if(Float.compare(this.l, f) != 0) {
            this.l = f;
            if(f > 0.0f) {
                String s = String.format("%.2f%%", Arrays.copyOf(new Object[]{((float)(100.0f * f))}, 1));
                A.checkNotNullExpressionValue(s, "format(format, *args)");
                f.d((this.a + " is exposed: ratio = " + s));
            }
            else {
                f.d((this.a + " is not exposed"));
            }
        }
        if(f < this.d) {
            this.k = -1L;
            return false;
        }
        long v = SystemClock.elapsedRealtime();
        long v1 = this.k;
        if(v1 <= 0L) {
            this.k = v;
            return false;
        }
        return v - v1 >= this.c;
    }

    public final void c() {
        if(!this.j.hasMessages(0)) {
            this.k = -1L;
            this.l = -1.0f;
            this.j.sendEmptyMessage(0);
        }
    }

    public final void d() {
        this.j.removeMessages(0);
    }
}

