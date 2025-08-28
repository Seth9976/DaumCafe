package com.kakao.adfit.n;

import U7.l;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j0 {
    static final class a implements k {
        private final j0 b;
        private final l c;
        private boolean d;

        public a(j0 j00, l l0) {
            A.checkNotNullParameter(j00, "parent");
            A.checkNotNullParameter(l0, "downStream");
            super();
            this.b = j00;
            this.c = l0;
        }

        @Override  // com.kakao.adfit.n.k
        public void a() {
            if(this.b()) {
                return;
            }
            this.b.b(this);
        }

        public final void a(float f) {
            if(this.b()) {
                return;
            }
            this.c.invoke(f);
        }

        public boolean b() {
            return this.d;
        }
    }

    private final String a;
    private final View b;
    private final float c;
    private final float d;
    private final long e;
    private final Handler f;
    private final CopyOnWriteArrayList g;
    private float h;
    private boolean i;

    public j0(String s, View view0, float f, float f1, long v) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(view0, "targetView");
        super();
        this.a = s;
        this.b = view0;
        this.c = f;
        this.d = f1;
        this.e = v;
        this.f = new Handler(Looper.getMainLooper());
        this.g = new CopyOnWriteArrayList();
        this.h = -1.0f;
    }

    public j0(String s, View view0, float f, float f1, long v, int v1, s s1) {
        if((v1 & 4) != 0) {
            f = 0.5f;
        }
        if((v1 & 8) != 0) {
            Context context0 = view0.getContext();
            A.checkNotNullExpressionValue(context0, "targetView.context");
            f1 = h0.m.a(context0);
        }
        if((v1 & 16) != 0) {
            v = 500L;
        }
        this(s, view0, f, f1, v);
    }

    public static final float a(j0 j00) {
        return j00.c;
    }

    private final void a() {
        for(Object object0: this.g) {
            ((a)object0).a(0.0f);
        }
        this.f.removeCallbacksAndMessages(null);
    }

    private final void a(a j0$a0) {
        if(this.i && this.g.isEmpty()) {
            this.h = -1.0f;
            B b0 = new B(this, 1);
            this.f.post(b0);
        }
        this.g.add(j0$a0);
    }

    public final k a(l l0) {
        A.checkNotNullParameter(l0, "onNext");
        k k0 = new a(this, l0);
        this.a(((a)k0));
        return k0;
    }

    public final void a(boolean z) {
        if(this.i != z) {
            this.i = z;
            this.h = -1.0f;
            if(!this.g.isEmpty()) {
                if(z) {
                    this.c();
                    return;
                }
                this.a();
            }
        }
    }

    private final float b() {
        Context context0 = this.b.getContext();
        A.checkNotNullExpressionValue(context0, "context");
        if(!i.i(context0)) {
            Context context1 = this.b.getContext();
            A.checkNotNullExpressionValue(context1, "targetView.context");
            if(i.h(context1)) {
                return 0.0f;
            }
        }
        return this.b.hasWindowFocus() ? i0.a(this.b, this.d) : 0.0f;
    }

    private final void b(a j0$a0) {
        if(this.g.isEmpty()) {
            return;
        }
        this.g.remove(j0$a0);
        if(!this.i || this.g.isEmpty()) {
            this.a();
        }
    }

    private static final void b(j0 j00) {
        A.checkNotNullParameter(j00, "this$0");
        if(j00.i && !j00.g.isEmpty()) {
            j00.c();
        }
    }

    private final void c() {
        float f = this.b();
        if(this.h != f) {
            this.h = f;
            if(f > 0.0f) {
                String s = String.format("%.2f%%", Arrays.copyOf(new Object[]{((float)(100.0f * f))}, 1));
                A.checkNotNullExpressionValue(s, "format(format, *args)");
                f.d((this.a + " is exposed: ratio = " + s));
            }
            else {
                f.d((this.a + " is not exposed"));
            }
        }
        for(Object object0: this.g) {
            ((a)object0).a(f);
        }
        if(this.i && !this.g.isEmpty()) {
            B b0 = new B(this, 0);
            this.f.postDelayed(b0, this.e);
        }
    }

    public static void c(j0 j00) {
        j00.c();
    }

    public static void d(j0 j00) {
        j0.b(j00);
    }
}

