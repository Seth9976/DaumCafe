package com.kakao.adfit.n;

import Y4.c;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View.MeasureSpec;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g0 {
    private final View a;
    private float b;
    private int c;
    private int d;
    private int e;
    private int f;
    private final DisplayMetrics g;
    private Display h;
    private float i;

    public g0(View view0, float f, int v, int v1) {
        public static final class a implements View.OnAttachStateChangeListener {
            final g0 a;

            public a(g0 g00) {
                this.a = g00;
                super();
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view0) {
                A.checkNotNullParameter(view0, "v");
                Display display0 = view0.getDisplay();
                g0.a(this.a, display0);
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view0) {
                A.checkNotNullParameter(view0, "v");
                g0.a(this.a, null);
            }
        }

        A.checkNotNullParameter(view0, "view");
        super();
        this.a = view0;
        this.b = f;
        this.c = v;
        this.d = v1;
        this.g = new DisplayMetrics();
        view0.addOnAttachStateChangeListener(new a(this));
        view0.addOnLayoutChangeListener(new c(this, 1));
    }

    public g0(View view0, float f, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            f = 1.777778f;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(view0, f, v, v1);
    }

    private final int a(int v, int v1, int v2) {
        if(v2 > 0 && v1 != 0x40000000) {
            if(v1 != 0) {
                v2 = Math.min(v2, View.MeasureSpec.getSize(v));
            }
            return View.MeasureSpec.makeMeasureSpec(v2, 0x80000000);
        }
        return v;
    }

    private final void a(float f, int v, int v1) {
        this.i = f;
        this.e = v;
        this.f = v1;
    }

    private static final void a(View view0) {
        view0.requestLayout();
    }

    public static final void a(g0 g00, Display display0) {
        g00.h = display0;
    }

    private static final void a(g0 g00, View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        A.checkNotNullParameter(g00, "this$0");
        if(g00.f()) {
            view0.post(new T4.a(view0, 2));
        }
    }

    public final float a() {
        return this.b;
    }

    public final void a(float f) {
        if(this.b != f) {
            this.b = f;
            this.a.requestLayout();
        }
    }

    public final void a(float f, float f1) {
        this.a((f <= 0.0f || f1 <= 0.0f ? 0.0f : f / f1));
    }

    public final void a(int v) {
        if(this.d != v) {
            this.d = v;
            this.a.requestLayout();
        }
    }

    public final void a(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getMode(v1);
        if(v2 == 0x40000000 && v3 == 0x40000000) {
            this.a(this.b, v, v1);
            return;
        }
        int v4 = this.a(v, v2, this.c);
        int v5 = this.a(v1, v3, this.d);
        float f = this.b;
        if(f <= 0.0f) {
            this.a(f, v4, v5);
            return;
        }
        Display display0 = this.h;
        if(display0 == null) {
            this.a(f, v4, v5);
            return;
        }
        display0.getMetrics(this.g);
        int v6 = v2 == 0 ? Math.min(this.g.widthPixels, this.g.heightPixels) : Math.min(Math.min(this.g.widthPixels, this.g.heightPixels), View.MeasureSpec.getSize(v4));
        if(v6 <= 0) {
            v6 = View.MeasureSpec.getSize(v4);
            if(v6 <= 0) {
                this.a(f, v4, v5);
                return;
            }
        }
        int v7 = (int)(((float)v6) / f + 0.5f);
        if(v3 != 0) {
            int v8 = View.MeasureSpec.getSize(v5);
            if(v7 > v8) {
                v6 = (int)(((float)v8) * f + 0.5f);
                v7 = v8;
            }
        }
        if(v2 != 0x40000000) {
            v4 = View.MeasureSpec.makeMeasureSpec(v6, 0x40000000);
        }
        if(v3 != 0x40000000) {
            v5 = View.MeasureSpec.makeMeasureSpec(v7, 0x40000000);
        }
        this.a(f, v4, v5);
    }

    public static void b(g0 g00, View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        g0.a(g00, view0, v, v1, v2, v3, v4, v5, v6, v7);
    }

    public final int b() {
        return this.f;
    }

    public final void b(int v) {
        if(this.c != v) {
            this.c = v;
            this.a.requestLayout();
        }
    }

    public final void b(int v, int v1) {
        this.a(((float)v), ((float)v1));
    }

    public static void c(View view0) {
        g0.a(view0);
    }

    public final int c() {
        return this.d;
    }

    public final void c(int v, int v1) {
        this.b(v);
        this.a(v1);
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.e;
    }

    private final boolean f() {
        return Float.compare(this.i, this.b) == 0 ? 0 : 1;
    }
}

