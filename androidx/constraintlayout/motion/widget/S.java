package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.Interpolator;
import androidx.compose.animation.j0;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import m0.A;
import m0.d;
import m0.g;
import m0.i;
import o0.G;
import o0.H;
import o0.L;
import o0.W;
import o0.b;
import o0.u;

public final class s {
    public p[] A;
    public int B;
    public int C;
    public View D;
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    public int E;
    public float F;
    public Interpolator G;
    public boolean H;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    public static final int ROTATION_LEFT = 2;
    public static final int ROTATION_RIGHT = 1;
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;
    public final Rect a;
    public View b;
    public int c;
    public boolean d;
    public int e;
    public final I f;
    public final I g;
    public final q h;
    public final q i;
    public d[] j;
    public d k;
    public float l;
    public float m;
    public float n;
    public int[] o;
    public double[] p;
    public double[] q;
    public String[] r;
    public int[] s;
    public final float[] t;
    public final ArrayList u;
    public final float[] v;
    public final ArrayList w;
    public HashMap x;
    public HashMap y;
    public HashMap z;

    public s(View view0) {
        super();
        this.a = new Rect();
        this.d = false;
        this.e = -1;
        this.f = new I();
        this.g = new I();
        this.h = new q();
        this.i = new q();
        this.l = NaNf;
        this.m = 0.0f;
        this.n = 1.0f;
        this.t = new float[4];
        this.u = new ArrayList();
        this.v = new float[1];
        this.w = new ArrayList();
        this.B = androidx.constraintlayout.motion.widget.d.UNSET;
        this.C = androidx.constraintlayout.motion.widget.d.UNSET;
        this.D = null;
        this.E = androidx.constraintlayout.motion.widget.d.UNSET;
        this.F = NaNf;
        this.G = null;
        this.H = false;
        this.setView(view0);
    }

    public final int a(float[] arr_f, int[] arr_v) {
        if(arr_f != null) {
            double[] arr_f1 = this.j[0].getTimePoints();
            if(arr_v != null) {
                int v = 0;
                for(Object object0: this.u) {
                    arr_v[v] = ((I)object0).q;
                    ++v;
                }
            }
            int v2 = 0;
            for(int v1 = 0; v1 < arr_f1.length; ++v1) {
                this.j[0].getPos(arr_f1[v1], this.p);
                this.f.b(arr_f1[v1], this.o, this.p, arr_f, v2);
                v2 += 2;
            }
            return v2 / 2;
        }
        return 0;
    }

    public void addKey(androidx.constraintlayout.motion.widget.d d0) {
        this.w.add(d0);
    }

    public final void b(float[] arr_f, int v) {
        double f8;
        o0.q q0 = null;
        A a0 = this.y == null ? null : ((A)this.y.get("translationX"));
        A a1 = this.y == null ? null : ((A)this.y.get("translationY"));
        o0.q q1 = this.z == null ? null : ((o0.q)this.z.get("translationX"));
        HashMap hashMap0 = this.z;
        if(hashMap0 != null) {
            q0 = (o0.q)hashMap0.get("translationY");
        }
        for(int v1 = 0; v1 < v; ++v1) {
            float f = ((float)v1) * (1.0f / ((float)(v - 1)));
            float f1 = this.n;
            float f2 = 0.0f;
            if(Float.compare(f1, 1.0f) != 0) {
                float f3 = this.m;
                if(f < f3) {
                    f = 0.0f;
                }
                if(f > f3 && ((double)f) < 1.0) {
                    f = Math.min((f - f3) * f1, 1.0f);
                }
            }
            float f4 = f;
            double f5 = (double)f4;
            g g0 = this.f.b;
            float f6 = NaNf;
            for(Object object0: this.u) {
                I i0 = (I)object0;
                g g1 = i0.b;
                if(g1 != null) {
                    float f7 = i0.d;
                    if(f7 < f4) {
                        f2 = f7;
                        g0 = g1;
                    }
                    else if(Float.isNaN(f6)) {
                        f6 = i0.d;
                    }
                }
            }
            if(g0 == null) {
                f8 = f5;
            }
            else {
                if(Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                f8 = (double)(((float)g0.get(((double)((f4 - f2) / (f6 - f2))))) * (f6 - f2) + f2);
            }
            this.j[0].getPos(f8, this.p);
            d d0 = this.k;
            if(d0 != null) {
                double[] arr_f1 = this.p;
                if(arr_f1.length > 0) {
                    d0.getPos(f8, arr_f1);
                }
            }
            this.f.b(f8, this.o, this.p, arr_f, v1 * 2);
            if(q1 != null) {
                float f9 = arr_f[v1 * 2];
                arr_f[v1 * 2] = q1.get(f4) + f9;
            }
            else if(a0 != null) {
                float f10 = arr_f[v1 * 2];
                arr_f[v1 * 2] = a0.get(f4) + f10;
            }
            if(q0 != null) {
                int v2 = v1 * 2 + 1;
                float f11 = arr_f[v2];
                arr_f[v2] = q0.get(f4) + f11;
            }
            else if(a1 != null) {
                int v3 = v1 * 2 + 1;
                float f12 = arr_f[v3];
                arr_f[v3] = a1.get(f4) + f12;
            }
        }
    }

    public final float c(float f, float[] arr_f) {
        float f1 = 0.0f;
        float f2 = 1.0f;
        if(arr_f == null) {
            float f3 = this.n;
            if(((double)f3) != 1.0) {
                float f4 = this.m;
                if(f < f4) {
                    f = 0.0f;
                }
                if(f > f4 && ((double)f) < 1.0) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        else {
            arr_f[0] = 1.0f;
        }
        g g0 = this.f.b;
        float f5 = NaNf;
        for(Object object0: this.u) {
            I i0 = (I)object0;
            g g1 = i0.b;
            if(g1 != null) {
                float f6 = i0.d;
                if(f6 < f) {
                    g0 = g1;
                    f1 = f6;
                }
                else if(Float.isNaN(f5)) {
                    f5 = i0.d;
                }
            }
        }
        if(g0 != null) {
            if(!Float.isNaN(f5)) {
                f2 = f5;
            }
            float f7 = f2 - f1;
            double f8 = (double)((f - f1) / f7);
            f = ((float)g0.get(f8)) * f7 + f1;
            if(arr_f != null) {
                arr_f[0] = (float)g0.getDiff(f8);
            }
        }
        return f;
    }

    public final void d(float f, float f1, float f2, float[] arr_f) {
        double[] arr_f2;
        float[] arr_f1 = this.v;
        float f3 = this.c(f, arr_f1);
        d[] arr_d = this.j;
        if(arr_d != null) {
            arr_d[0].getSlope(((double)f3), this.q);
            this.j[0].getPos(((double)f3), this.p);
            float f4 = arr_f1[0];
            for(int v = 0; true; ++v) {
                arr_f2 = this.q;
                if(v >= arr_f2.length) {
                    break;
                }
                arr_f2[v] *= (double)f4;
            }
            d d0 = this.k;
            if(d0 != null) {
                double[] arr_f3 = this.p;
                if(arr_f3.length > 0) {
                    d0.getPos(((double)f3), arr_f3);
                    this.k.getSlope(((double)f3), this.q);
                    int[] arr_v = this.o;
                    double[] arr_f4 = this.q;
                    double[] arr_f5 = this.p;
                    this.f.getClass();
                    I.e(f1, f2, arr_f, arr_v, arr_f4, arr_f5);
                }
                return;
            }
            int[] arr_v1 = this.o;
            double[] arr_f6 = this.p;
            this.f.getClass();
            I.e(f1, f2, arr_f, arr_v1, arr_f2, arr_f6);
            return;
        }
        float f5 = this.g.f - this.f.f;
        float f6 = this.g.g - this.f.g;
        float f7 = this.g.i - this.f.i + f6;
        arr_f[0] = (this.g.h - this.f.h + f5) * f1 + (1.0f - f1) * f5;
        arr_f[1] = f7 * f2 + (1.0f - f2) * f6;
    }

    public final float e(float f, float f1, int v) {
        float f2 = this.g.f - this.f.f;
        float f3 = this.g.g - this.f.g;
        float f4 = this.f.h / 2.0f + this.f.f;
        float f5 = this.f.i / 2.0f + this.f.g;
        float f6 = (float)Math.hypot(f2, f3);
        if(((double)f6) < 1.000000E-07) {
            return NaNf;
        }
        float f7 = f - f4;
        float f8 = f1 - f5;
        if(((float)Math.hypot(f7, f8)) == 0.0f) {
            return 0.0f;
        }
        float f9 = f8 * f3 + f7 * f2;
        switch(v) {
            case 0: {
                return f9 / f6;
            }
            case 1: {
                return (float)Math.sqrt(f6 * f6 - f9 * f9);
            }
            case 2: {
                return f7 / f2;
            }
            case 3: {
                return f8 / f2;
            }
            case 4: {
                return f7 / f3;
            }
            case 5: {
                return f8 / f3;
            }
            default: {
                return 0.0f;
            }
        }
    }

    public final boolean f(View view0, float f, long v, i i0) {
        float f33;
        I i3;
        double f32;
        float f29;
        float f26;
        I i2;
        double f23;
        float f19;
        L l1;
        float f10;
        float f9;
        boolean z1;
        L l0;
        float f4;
        float f1 = this.c(f, null);
        int v1 = this.E;
        if(v1 != androidx.constraintlayout.motion.widget.d.UNSET) {
            float f2 = ((float)Math.floor(f1 / (1.0f / ((float)v1)))) * (1.0f / ((float)v1));
            float f3 = f1 % (1.0f / ((float)v1)) / (1.0f / ((float)v1));
            if(!Float.isNaN(this.F)) {
                f3 = (f3 + this.F) % 1.0f;
            }
            Interpolator interpolator0 = this.G;
            if(interpolator0 == null) {
                f4 = ((double)f3) > 0.5 ? 1.0f : 0.0f;
            }
            else {
                f4 = interpolator0.getInterpolation(f3);
            }
            f1 = f4 * (1.0f / ((float)v1)) + f2;
        }
        HashMap hashMap0 = this.y;
        if(hashMap0 != null) {
            for(Object object0: hashMap0.values()) {
                ((G)object0).setProperty(view0, f1);
            }
        }
        HashMap hashMap1 = this.x;
        if(hashMap1 == null) {
            l0 = null;
            z1 = false;
        }
        else {
            l0 = null;
            boolean z = false;
            for(Object object1: hashMap1.values()) {
                W w0 = (W)object1;
                if(w0 instanceof L) {
                    l0 = (L)w0;
                }
                else {
                    z |= w0.setProperty(view0, f1, v, i0);
                }
            }
            z1 = z;
        }
        d[] arr_d = this.j;
        I i1 = this.f;
        if(arr_d == null) {
            f33 = f1;
            float f34 = (this.g.f - i1.f) * f33 + i1.f;
            float f35 = (this.g.g - i1.g) * f33 + i1.g;
            int v16 = (int)(f34 + 0.5f + ((this.g.h - i1.h) * f33 + i1.h));
            int v17 = (int)(f35 + 0.5f + ((this.g.i - i1.i) * f33 + i1.i));
            if(this.g.h != i1.h || this.g.i != i1.i || this.d) {
                view0.measure(View.MeasureSpec.makeMeasureSpec(v16 - ((int)(f34 + 0.5f)), 0x40000000), View.MeasureSpec.makeMeasureSpec(v17 - ((int)(f35 + 0.5f)), 0x40000000));
                this.d = false;
            }
            view0.layout(((int)(f34 + 0.5f)), ((int)(f35 + 0.5f)), v16, v17);
        }
        else {
            arr_d[0].getPos(((double)f1), this.p);
            this.j[0].getSlope(((double)f1), this.q);
            d d0 = this.k;
            if(d0 != null) {
                double[] arr_f = this.p;
                if(arr_f.length > 0) {
                    d0.getPos(((double)f1), arr_f);
                    this.k.getSlope(((double)f1), this.q);
                }
            }
            if(this.H) {
                f23 = (double)f1;
                l1 = l0;
                i2 = i1;
                f10 = f1;
            }
            else {
                int[] arr_v = this.o;
                double[] arr_f1 = this.p;
                double[] arr_f2 = this.q;
                boolean z2 = this.d;
                float f5 = i1.f;
                float f6 = i1.g;
                float f7 = i1.h;
                float f8 = i1.i;
                if(arr_v.length == 0) {
                    f9 = f5;
                }
                else {
                    f9 = f5;
                    if(i1.r.length <= arr_v[arr_v.length - 1]) {
                        int v2 = arr_v[arr_v.length - 1] + 1;
                        i1.r = new double[v2];
                        i1.s = new double[v2];
                    }
                }
                f10 = f1;
                Arrays.fill(i1.r, NaN);
                for(int v3 = 0; v3 < arr_v.length; ++v3) {
                    double[] arr_f3 = i1.r;
                    int v4 = arr_v[v3];
                    arr_f3[v4] = arr_f1[v3];
                    i1.s[v4] = arr_f2[v3];
                }
                float f11 = NaNf;
                l1 = l0;
                float f12 = f8;
                float f13 = f9;
                float f14 = 0.0f;
                int v5 = 0;
                float f15 = 0.0f;
                float f16 = 0.0f;
                float f17 = 0.0f;
                while(true) {
                    double f18 = 0.0;
                    double[] arr_f4 = i1.r;
                    if(v5 >= arr_f4.length) {
                        break;
                    }
                    if(Double.isNaN(arr_f4[v5])) {
                        f19 = f13;
                        f13 = f19;
                        ++v5;
                    }
                    else {
                        if(!Double.isNaN(i1.r[v5])) {
                            f18 = i1.r[v5] + 0.0;
                        }
                        f19 = f13;
                        float f20 = (float)i1.s[v5];
                        switch(v5) {
                            case 1: {
                                break;
                            }
                            case 2: {
                                f15 = f20;
                                f6 = (float)f18;
                                f13 = f19;
                                ++v5;
                                continue;
                            }
                            case 3: {
                                f7 = (float)f18;
                                f13 = f19;
                                f16 = f20;
                                ++v5;
                                continue;
                            }
                            case 4: {
                                f17 = f20;
                                f12 = (float)f18;
                                f13 = f19;
                                ++v5;
                                continue;
                            }
                            case 5: {
                                f11 = (float)f18;
                                f13 = f19;
                                ++v5;
                                continue;
                            }
                            default: {
                                f13 = f19;
                                ++v5;
                                continue;
                            }
                        }
                        f14 = f20;
                        f13 = (float)f18;
                        v5 = 2;
                    }
                }
                s s0 = i1.o;
                if(s0 == null) {
                    f26 = f7;
                    f23 = (double)f1;
                    i2 = i1;
                    if(!Float.isNaN(f11)) {
                        view0.setRotation(f11 + ((float)Math.toDegrees(Math.atan2(f17 / 2.0f + f15, f16 / 2.0f + f14))) + 0.0f);
                    }
                    f29 = f13;
                }
                else {
                    float[] arr_f5 = new float[2];
                    float[] arr_f6 = new float[2];
                    s0.getCenter(((double)f1), arr_f5, arr_f6);
                    float f21 = arr_f5[0];
                    float f22 = arr_f5[1];
                    f23 = (double)f1;
                    double f24 = Math.sin(f6);
                    double f25 = Math.cos(f6);
                    i2 = i1;
                    f26 = f7;
                    float f27 = (float)(Math.cos(f6) * ((double)f13) * ((double)f15) + (Math.sin(f6) * ((double)f14) + ((double)arr_f6[0])));
                    float f28 = (float)(Math.sin(f6) * ((double)f13) * ((double)f15) + (((double)arr_f6[1]) - Math.cos(f6) * ((double)f14)));
                    if(arr_f2.length >= 2) {
                        arr_f2[0] = (double)f27;
                        arr_f2[1] = (double)f28;
                    }
                    if(!Float.isNaN(f11)) {
                        view0.setRotation(((float)(Math.toDegrees(Math.atan2(f28, f27)) + ((double)f11))));
                    }
                    f6 = (float)(((double)f22) - f25 * ((double)f13) - ((double)(f12 / 2.0f)));
                    f29 = (float)(f24 * ((double)f13) + ((double)f21) - ((double)(f7 / 2.0f)));
                }
                int v6 = (int)(f29 + 0.5f + f26);
                int v7 = (int)(f6 + 0.5f + f12);
                int v8 = v6 - ((int)(f29 + 0.5f));
                int v9 = v7 - ((int)(f6 + 0.5f));
                if(v8 != view0.getMeasuredWidth() || v9 != view0.getMeasuredHeight() || z2) {
                    view0.measure(View.MeasureSpec.makeMeasureSpec(v8, 0x40000000), View.MeasureSpec.makeMeasureSpec(v9, 0x40000000));
                }
                view0.layout(((int)(f29 + 0.5f)), ((int)(f6 + 0.5f)), v6, v7);
                this.d = false;
            }
            if(this.C != androidx.constraintlayout.motion.widget.d.UNSET) {
                if(this.D == null) {
                    this.D = ((View)view0.getParent()).findViewById(this.C);
                }
                View view1 = this.D;
                if(view1 != null) {
                    int v10 = view1.getTop();
                    int v11 = this.D.getBottom();
                    int v12 = this.D.getLeft();
                    int v13 = this.D.getRight();
                    if(view0.getRight() - view0.getLeft() > 0 && view0.getBottom() - view0.getTop() > 0) {
                        float f30 = ((float)(v13 + v12)) / 2.0f - ((float)view0.getLeft());
                        float f31 = ((float)(v11 + v10)) / 2.0f - ((float)view0.getTop());
                        view0.setPivotX(f30);
                        view0.setPivotY(f31);
                    }
                }
            }
            HashMap hashMap2 = this.y;
            if(hashMap2 != null) {
                for(Object object2: hashMap2.values()) {
                    A a0 = (A)object2;
                    if(a0 instanceof u) {
                        double[] arr_f7 = this.q;
                        if(arr_f7.length > 1) {
                            f32 = f23;
                            ((u)a0).setPathRotate(view0, f10, arr_f7[0], arr_f7[1]);
                        }
                    }
                    else {
                        f32 = f23;
                    }
                    f23 = f32;
                }
            }
            if(l1 == null) {
                i3 = i2;
            }
            else {
                i3 = i2;
                z1 |= l1.setPathRotate(view0, i0, f10, v, this.q[0], this.q[1]);
            }
            for(int v14 = 1; true; ++v14) {
                d[] arr_d1 = this.j;
                if(v14 >= arr_d1.length) {
                    break;
                }
                arr_d1[v14].getPos(f23, this.t);
                b.setInterpolatedValue(((a)i3.p.get(this.r[v14 - 1])), view0, this.t);
            }
            q q0 = this.h;
            if(q0.b == 0) {
                if(f10 <= 0.0f) {
                    view0.setVisibility(q0.c);
                }
                else {
                    q q1 = this.i;
                    if(Float.compare(f10, 1.0f) >= 0) {
                        view0.setVisibility(q1.c);
                    }
                    else if(q1.c != q0.c) {
                        view0.setVisibility(0);
                    }
                }
            }
            if(this.A != null) {
                for(int v15 = 0; true; ++v15) {
                    p[] arr_p = this.A;
                    if(v15 >= arr_p.length) {
                        break;
                    }
                    arr_p[v15].conditionallyFire(f10, view0);
                }
            }
            f33 = f10;
        }
        HashMap hashMap3 = this.z;
        if(hashMap3 != null) {
            for(Object object3: hashMap3.values()) {
                o0.q q2 = (o0.q)object3;
                if(q2 instanceof o0.g) {
                    ((o0.g)q2).setPathRotate(view0, f33, this.q[0], this.q[1]);
                }
                else {
                    q2.setProperty(view0, f33);
                }
            }
        }
        return z1;
    }

    public final void g(I i0) {
        i0.d(((float)(((int)this.b.getX()))), ((float)(((int)this.b.getY()))), ((float)this.b.getWidth()), ((float)this.b.getHeight()));
    }

    public int getAnimateRelativeTo() {
        return this.f.m;
    }

    public void getCenter(double f, float[] arr_f, float[] arr_f1) {
        double[] arr_f2 = new double[4];
        double[] arr_f3 = new double[4];
        this.j[0].getPos(f, arr_f2);
        this.j[0].getSlope(f, arr_f3);
        float f1 = 0.0f;
        Arrays.fill(arr_f1, 0.0f);
        int[] arr_v = this.o;
        I i0 = this.f;
        float f2 = i0.f;
        float f3 = i0.g;
        float f4 = i0.h;
        float f5 = i0.i;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for(int v = 0; v < arr_v.length; ++v) {
            float f9 = (float)arr_f2[v];
            float f10 = (float)arr_f3[v];
            switch(arr_v[v]) {
                case 1: {
                    f2 = f9;
                    f1 = f10;
                    break;
                }
                case 2: {
                    f3 = f9;
                    f8 = f10;
                    break;
                }
                case 3: {
                    f4 = f9;
                    f6 = f10;
                    break;
                }
                case 4: {
                    f5 = f9;
                    f7 = f10;
                }
            }
        }
        float f11 = f6 / 2.0f + f1;
        float f12 = f7 / 2.0f + f8;
        s s0 = i0.o;
        if(s0 != null) {
            float[] arr_f4 = new float[2];
            float[] arr_f5 = new float[2];
            s0.getCenter(f, arr_f4, arr_f5);
            float f13 = (float)(((double)arr_f4[1]) - Math.cos(f3) * ((double)f2) - ((double)(f5 / 2.0f)));
            double f14 = Math.sin(f3);
            double f15 = Math.cos(f3);
            f12 = (float)(Math.sin(f3) * ((double)f8) + (((double)arr_f5[1]) - Math.cos(f3) * ((double)f1)));
            f2 = (float)(Math.sin(f3) * ((double)f2) + ((double)arr_f4[0]) - ((double)(f4 / 2.0f)));
            f3 = f13;
            f11 = (float)(f15 * ((double)f8) + (f14 * ((double)f1) + ((double)arr_f5[0])));
        }
        arr_f[0] = f4 / 2.0f + f2 + 0.0f;
        arr_f[1] = f5 / 2.0f + f3 + 0.0f;
        arr_f1[0] = f11;
        arr_f1[1] = f12;
    }

    public float getCenterX() [...] // Inlined contents

    public float getCenterY() [...] // Inlined contents

    public int getDrawPath() {
        int v = this.f.c;
        for(Object object0: this.u) {
            v = Math.max(v, ((I)object0).c);
        }
        return Math.max(v, this.g.c);
    }

    public float getFinalHeight() {
        return this.g.i;
    }

    public float getFinalWidth() {
        return this.g.h;
    }

    public float getFinalX() {
        return this.g.f;
    }

    public float getFinalY() {
        return this.g.g;
    }

    public int getKeyFrameInfo(int v, int[] arr_v) {
        float[] arr_f = new float[2];
        int v1 = 0;
        int v2 = 0;
        for(Object object0: this.w) {
            androidx.constraintlayout.motion.widget.d d0 = (androidx.constraintlayout.motion.widget.d)object0;
            int v3 = d0.d;
            if(v3 == v || v != -1) {
                arr_v[v2] = 0;
                arr_v[v2 + 1] = v3;
                int v4 = d0.a;
                arr_v[v2 + 2] = v4;
                double f = (double)(((float)v4) / 100.0f);
                this.j[0].getPos(f, this.p);
                this.f.b(f, this.o, this.p, arr_f, 0);
                arr_v[v2 + 3] = Float.floatToIntBits(arr_f[0]);
                int v5 = v2 + 4;
                arr_v[v5] = Float.floatToIntBits(arr_f[1]);
                if(d0 instanceof k) {
                    arr_v[v2 + 5] = ((k)d0).p;
                    arr_v[v2 + 6] = Float.floatToIntBits(((k)d0).l);
                    v5 = v2 + 7;
                    arr_v[v5] = Float.floatToIntBits(((k)d0).m);
                }
                arr_v[v2] = v5 + 1 - v2;
                ++v1;
                v2 = v5 + 1;
            }
        }
        return v1;
    }

    public int getKeyFramePositions(int[] arr_v, float[] arr_f) {
        int v = 0;
        int v1 = 0;
        for(Object object0: this.w) {
            int v2 = ((androidx.constraintlayout.motion.widget.d)object0).a;
            arr_v[v] = ((androidx.constraintlayout.motion.widget.d)object0).d * 1000 + v2;
            double f = (double)(((float)v2) / 100.0f);
            this.j[0].getPos(f, this.p);
            this.f.b(f, this.o, this.p, arr_f, v1);
            v1 += 2;
            ++v;
        }
        return v;
    }

    public float getStartHeight() {
        return this.f.i;
    }

    public float getStartWidth() {
        return this.f.h;
    }

    public float getStartX() {
        return this.f.f;
    }

    public float getStartY() {
        return this.f.g;
    }

    public int getTransformPivotTarget() {
        return this.C;
    }

    public View getView() {
        return this.b;
    }

    public static void h(int v, int v1, int v2, Rect rect0, Rect rect1) {
        switch(v) {
            case 1: {
                int v3 = rect0.left + rect0.right;
                rect1.left = (rect0.top + rect0.bottom - rect0.width()) / 2;
                rect1.top = v2 - (rect0.height() + v3) / 2;
                int v4 = rect1.left;
                rect1.right = rect0.width() + v4;
                int v5 = rect1.top;
                rect1.bottom = rect0.height() + v5;
                return;
            }
            case 2: {
                int v6 = rect0.left + rect0.right;
                int v7 = rect0.top + rect0.bottom;
                rect1.left = v1 - (rect0.width() + v7) / 2;
                rect1.top = (v6 - rect0.height()) / 2;
                int v8 = rect1.left;
                rect1.right = rect0.width() + v8;
                int v9 = rect1.top;
                rect1.bottom = rect0.height() + v9;
                return;
            }
            case 3: {
                int v10 = rect0.left + rect0.right;
                rect1.left = rect0.height() / 2 + rect0.top - v10 / 2;
                rect1.top = v2 - (rect0.height() + v10) / 2;
                int v11 = rect1.left;
                rect1.right = rect0.width() + v11;
                int v12 = rect1.top;
                rect1.bottom = rect0.height() + v12;
                return;
            }
            case 4: {
                int v13 = rect0.left + rect0.right;
                int v14 = rect0.bottom + rect0.top;
                rect1.left = v1 - (rect0.width() + v14) / 2;
                rect1.top = (v13 - rect0.height()) / 2;
                int v15 = rect1.left;
                rect1.right = rect0.width() + v15;
                int v16 = rect1.top;
                rect1.bottom = rect0.height() + v16;
            }
        }
    }

    public void remeasure() {
        this.d = true;
    }

    public void setDrawPath(int v) {
        this.f.c = v;
    }

    public void setPathMotionArc(int v) {
        this.B = v;
    }

    public void setStartState(H h0, View view0, int v, int v1, int v2) {
        I i0 = this.f;
        i0.d = 0.0f;
        i0.e = 0.0f;
        Rect rect0 = new Rect();
        switch(v) {
            case 1: {
                int v3 = h0.left + h0.right;
                rect0.left = (h0.top + h0.bottom - h0.width()) / 2;
                rect0.top = v1 - (h0.height() + v3) / 2;
                rect0.right = h0.width() + rect0.left;
                rect0.bottom = h0.height() + rect0.top;
                break;
            }
            case 2: {
                int v4 = h0.left + h0.right;
                rect0.left = v2 - (h0.width() + (h0.top + h0.bottom)) / 2;
                rect0.top = (v4 - h0.height()) / 2;
                rect0.right = h0.width() + rect0.left;
                rect0.bottom = h0.height() + rect0.top;
            }
        }
        i0.d(((float)rect0.left), ((float)rect0.top), ((float)rect0.width()), ((float)rect0.height()));
        this.h.setState(rect0, view0, v, h0.rotation);
    }

    public void setTransformPivotTarget(int v) {
        this.C = v;
        this.D = null;
    }

    public void setView(View view0) {
        this.b = view0;
        this.c = view0.getId();
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 instanceof e) {
            ((e)viewGroup$LayoutParams0).getConstraintTag();
        }
    }

    public void setup(int v, int v1, float f, long v2) {
        I i12;
        String s13;
        String[] arr_s1;
        W w0;
        int v6;
        G g0;
        Iterator iterator3;
        ArrayList arrayList7;
        HashSet hashSet11;
        ArrayList arrayList6;
        s s2;
        HashMap hashMap3;
        HashSet hashSet10;
        HashSet hashSet9;
        q q5;
        ArrayList arrayList5;
        q q4;
        I i4;
        HashSet hashSet8;
        HashSet hashSet7;
        HashMap hashMap2;
        HashSet hashSet6;
        s s1;
        HashSet hashSet5;
        HashSet hashSet4;
        k k1;
        ArrayList arrayList4;
        I i3;
        HashMap hashMap1;
        HashSet hashSet3;
        ArrayList arrayList3;
        q q3;
        float f3;
        q q2;
        s s0 = this;
        ArrayList arrayList0 = s0.u;
        new HashSet();
        HashSet hashSet0 = new HashSet();
        HashSet hashSet1 = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashMap hashMap0 = new HashMap();
        int v3 = s0.B;
        I i0 = s0.f;
        if(v3 != androidx.constraintlayout.motion.widget.d.UNSET) {
            i0.l = v3;
        }
        q q0 = s0.h;
        q q1 = s0.i;
        if(q.a(q0.e, q1.e)) {
            hashSet1.add("alpha");
        }
        if(q.a(q0.f, q1.f)) {
            hashSet1.add("elevation");
        }
        if(q0.c != q1.c && q0.b == 0 && (q0.c == 0 || q1.c == 0)) {
            hashSet1.add("alpha");
        }
        if(q.a(q0.g, q1.g)) {
            hashSet1.add("rotation");
        }
        if(!Float.isNaN(q0.p) || !Float.isNaN(q1.p)) {
            hashSet1.add("transitionPathRotate");
        }
        if(!Float.isNaN(q0.q) || !Float.isNaN(q1.q)) {
            hashSet1.add("progress");
        }
        if(q.a(q0.h, q1.h)) {
            hashSet1.add("rotationX");
        }
        if(q.a(q0.rotationY, q1.rotationY)) {
            hashSet1.add("rotationY");
        }
        if(q.a(q0.k, q1.k)) {
            hashSet1.add("transformPivotX");
        }
        if(q.a(q0.l, q1.l)) {
            hashSet1.add("transformPivotY");
        }
        if(q.a(q0.i, q1.i)) {
            hashSet1.add("scaleX");
        }
        if(q.a(q0.j, q1.j)) {
            hashSet1.add("scaleY");
        }
        if(q.a(q0.m, q1.m)) {
            hashSet1.add("translationX");
        }
        if(q.a(q0.n, q1.n)) {
            hashSet1.add("translationY");
        }
        if(q.a(q0.o, q1.o)) {
            hashSet1.add("translationZ");
        }
        ArrayList arrayList1 = s0.w;
        I i1 = s0.g;
        if(arrayList1 == null) {
            i4 = i0;
            q4 = q1;
            arrayList5 = null;
            q5 = q0;
            hashSet9 = hashSet0;
            hashSet10 = hashSet2;
            hashMap3 = hashMap0;
            s2 = s0;
            arrayList6 = arrayList0;
            hashSet11 = hashSet1;
            arrayList7 = null;
        }
        else {
            ArrayList arrayList2 = null;
            for(Object object0: arrayList1) {
                androidx.constraintlayout.motion.widget.d d0 = (androidx.constraintlayout.motion.widget.d)object0;
                if(d0 instanceof k) {
                    k k0 = (k)d0;
                    I i2 = new I();  // 初始化器: Ljava/lang/Object;-><init>()V
                    i2.c = 0;
                    i2.j = NaNf;
                    i2.k = NaNf;
                    i2.l = androidx.constraintlayout.motion.widget.d.UNSET;
                    i2.m = androidx.constraintlayout.motion.widget.d.UNSET;
                    i2.n = NaNf;
                    i2.o = null;
                    i2.p = new LinkedHashMap();
                    i2.q = 0;
                    i2.r = new double[18];
                    i2.s = new double[18];
                    if(i0.m == androidx.constraintlayout.motion.widget.d.UNSET) {
                        q2 = q1;
                        arrayList3 = arrayList1;
                        q3 = q0;
                        hashSet3 = hashSet1;
                        hashMap1 = hashMap0;
                        switch(k0.p) {
                            case 1: {
                                hashSet4 = hashSet0;
                                hashSet5 = hashSet2;
                                float f11 = ((float)k0.a) / 100.0f;
                                i2.d = f11;
                                i2.c = k0.i;
                                float f12 = Float.isNaN(k0.j) ? f11 : k0.j;
                                float f13 = Float.isNaN(k0.k) ? f11 : k0.k;
                                float f14 = i1.h - i0.h;
                                float f15 = i1.i - i0.i;
                                i2.e = i2.d;
                                if(!Float.isNaN(k0.l)) {
                                    f11 = k0.l;
                                }
                                float f16 = i1.h / 2.0f + i1.f - (i0.h / 2.0f + i0.f);
                                float f17 = i1.i / 2.0f + i1.g - (i0.i / 2.0f + i0.g);
                                float f18 = f16 * f11;
                                float f19 = f14 * f12;
                                i2.f = (float)(((int)(i0.f + f18 - f19 / 2.0f)));
                                float f20 = f11 * f17;
                                float f21 = f15 * f13;
                                i2.g = (float)(((int)(i0.g + f20 - f21 / 2.0f)));
                                i2.h = (float)(((int)(i0.h + f19)));
                                i2.i = (float)(((int)(i0.i + f21)));
                                k1 = k0;
                                float f22 = Float.isNaN(k1.m) ? 0.0f : k1.m;
                                i2.q = 1;
                                i3 = i0;
                                i2.f = ((float)(((int)(i3.f + f18 - f19 / 2.0f)))) + -f17 * f22;
                                i2.g = ((float)(((int)(i3.g + f20 - f21 / 2.0f)))) + f16 * f22;
                                i2.m = i2.m;
                                i2.b = g.getInterpolator(k1.g);
                                i2.l = k1.h;
                                arrayList4 = arrayList0;
                                break;
                            }
                            case 2: {
                                hashSet4 = hashSet0;
                                hashSet5 = hashSet2;
                                float f23 = ((float)k0.a) / 100.0f;
                                i2.d = f23;
                                i2.c = k0.i;
                                i2.e = i2.d;
                                float f24 = (i1.h - i0.h) * (Float.isNaN(k0.j) ? f23 : k0.j);
                                i2.f = (float)(((int)((i1.h / 2.0f + i1.f - (i0.h / 2.0f + i0.f)) * f23 + i0.f - f24 / 2.0f)));
                                float f25 = (i1.i - i0.i) * (Float.isNaN(k0.k) ? f23 : k0.k);
                                i2.g = (float)(((int)((i1.i / 2.0f + i1.g - (i0.i / 2.0f + i0.g)) * f23 + i0.g - f25 / 2.0f)));
                                i2.h = (float)(((int)(i0.h + f24)));
                                i2.i = (float)(((int)(i0.i + f25)));
                                i2.q = 2;
                                if(!Float.isNaN(k0.l)) {
                                    i2.f = (float)(((int)(k0.l * ((float)(v - ((int)i2.h))))));
                                }
                                if(!Float.isNaN(k0.m)) {
                                    i2.g = (float)(((int)(k0.m * ((float)(v1 - ((int)i2.i))))));
                                }
                                i2.m = i2.m;
                                i2.b = g.getInterpolator(k0.g);
                                i2.l = k0.h;
                                k1 = k0;
                                arrayList4 = arrayList0;
                                i3 = i0;
                                break;
                            }
                            case 3: {
                                hashSet4 = hashSet0;
                                hashSet5 = hashSet2;
                                float f26 = ((float)k0.a) / 100.0f;
                                i2.d = f26;
                                i2.c = k0.i;
                                float f27 = Float.isNaN(k0.j) ? f26 : k0.j;
                                float f28 = Float.isNaN(k0.k) ? f26 : k0.k;
                                float f29 = i0.h;
                                float f30 = i1.h - f29;
                                float f31 = i0.i;
                                float f32 = i1.i - f31;
                                i2.e = i2.d;
                                float f33 = i0.f;
                                float f34 = f29 / 2.0f + f33;
                                float f35 = i0.g;
                                float f36 = f31 / 2.0f + f35;
                                float f37 = i1.h / 2.0f + i1.f;
                                float f38 = i1.i / 2.0f + i1.g;
                                if(f34 > f37) {
                                    float f39 = f34;
                                    f34 = f37;
                                    f37 = f39;
                                }
                                if(f36 <= f38) {
                                    float f40 = f36;
                                    f36 = f38;
                                    f38 = f40;
                                }
                                float f41 = f37 - f34;
                                float f42 = f36 - f38;
                                float f43 = f30 * f27;
                                i2.f = (float)(((int)(f41 * f26 + f33 - f43 / 2.0f)));
                                float f44 = f32 * f28;
                                i2.g = (float)(((int)(f42 * f26 + f35 - f44 / 2.0f)));
                                i2.h = (float)(((int)(f29 + f43)));
                                i2.i = (float)(((int)(f31 + f44)));
                                float f45 = Float.isNaN(k0.l) ? f26 : k0.l;
                                float f46 = Float.isNaN(k0.o) ? 0.0f : k0.o;
                                if(!Float.isNaN(k0.m)) {
                                    f26 = k0.m;
                                }
                                i2.q = 0;
                                i2.f = (float)(((int)((Float.isNaN(k0.n) ? 0.0f : k0.n) * f42 + (f45 * f41 + i0.f) - f43 / 2.0f)));
                                i2.g = (float)(((int)(f42 * f26 + (f41 * f46 + i0.g) - f44 / 2.0f)));
                                i2.b = g.getInterpolator(k0.g);
                                i2.l = k0.h;
                                i3 = i0;
                                k1 = k0;
                                arrayList4 = arrayList0;
                                break;
                            }
                            default: {
                                float f4 = ((float)k0.a) / 100.0f;
                                i2.d = f4;
                                i2.c = k0.i;
                                hashSet4 = hashSet0;
                                i2.e = i2.d;
                                hashSet5 = hashSet2;
                                float f5 = i1.h / 2.0f + i1.f - (i0.h / 2.0f + i0.f);
                                float f6 = i1.i / 2.0f + i1.g - (i0.i / 2.0f + i0.g);
                                float f7 = (i1.h - i0.h) * (Float.isNaN(k0.j) ? f4 : k0.j);
                                i2.f = (float)(((int)(f5 * f4 + i0.f - f7 / 2.0f)));
                                float f8 = (i1.i - i0.i) * (Float.isNaN(k0.k) ? f4 : k0.k);
                                i2.g = (float)(((int)(f6 * f4 + i0.g - f8 / 2.0f)));
                                i2.h = (float)(((int)(i0.h + f7)));
                                i2.i = (float)(((int)(i0.i + f8)));
                                float f9 = Float.isNaN(k0.l) ? f4 : k0.l;
                                float f10 = Float.isNaN(k0.o) ? 0.0f : k0.o;
                                if(!Float.isNaN(k0.m)) {
                                    f4 = k0.m;
                                }
                                i2.q = 0;
                                i2.f = (float)(((int)((Float.isNaN(k0.n) ? 0.0f : k0.n) * f6 + (f9 * f5 + i0.f) - f7 / 2.0f)));
                                i2.g = (float)(((int)(f6 * f4 + (f5 * f10 + i0.g) - f8 / 2.0f)));
                                i2.b = g.getInterpolator(k0.g);
                                i2.l = k0.h;
                                i3 = i0;
                                arrayList4 = arrayList0;
                                k1 = k0;
                            }
                        }
                    }
                    else {
                        float f1 = ((float)k0.a) / 100.0f;
                        i2.d = f1;
                        i2.c = k0.i;
                        i2.q = k0.p;
                        float f2 = Float.isNaN(k0.j) ? f1 : k0.j;
                        if(Float.isNaN(k0.k)) {
                            q2 = q1;
                            f3 = f1;
                        }
                        else {
                            f3 = k0.k;
                            q2 = q1;
                        }
                        q3 = q0;
                        arrayList3 = arrayList1;
                        hashSet3 = hashSet1;
                        hashMap1 = hashMap0;
                        i2.e = i2.d;
                        i2.h = (float)(((int)((i1.h - i0.h) * f2 + i0.h)));
                        i2.i = (float)(((int)((i1.i - i0.i) * f3 + i0.i)));
                        if(k0.p == 2) {
                            i2.f = Float.isNaN(k0.l) ? (i1.f - i0.f) * f1 + i0.f : k0.l * Math.min(f3, f2);
                            i2.g = Float.isNaN(k0.m) ? (i1.g - i0.g) * f1 + i0.g : k0.m;
                        }
                        else {
                            i2.f = (i1.f - i0.f) * (Float.isNaN(k0.l) ? f1 : k0.l) + i0.f;
                            if(!Float.isNaN(k0.m)) {
                                f1 = k0.m;
                            }
                            i2.g = (i1.g - i0.g) * f1 + i0.g;
                        }
                        i2.m = i0.m;
                        i2.b = g.getInterpolator(k0.g);
                        i2.l = k0.h;
                        i3 = i0;
                        arrayList4 = arrayList0;
                        k1 = k0;
                        hashSet4 = hashSet0;
                        hashSet5 = hashSet2;
                    }
                    int v4 = Collections.binarySearch(arrayList4, i2);
                    if(v4 == 0) {
                        Log.e("MotionController", " KeyPath position \"" + i2.e + "\" outside of range");
                    }
                    arrayList4.add(-v4 - 1, i2);
                    int v5 = k1.f;
                    if(v5 == androidx.constraintlayout.motion.widget.d.UNSET) {
                        s1 = this;
                    }
                    else {
                        s1 = this;
                        s1.e = v5;
                    }
                    hashSet6 = hashSet3;
                    hashMap2 = hashMap1;
                    hashSet7 = hashSet4;
                    hashSet8 = hashSet5;
                }
                else {
                    i3 = i0;
                    q2 = q1;
                    arrayList3 = arrayList1;
                    q3 = q0;
                    s1 = s0;
                    arrayList4 = arrayList0;
                    if(d0 instanceof h) {
                        hashSet8 = hashSet2;
                        d0.getAttributeNames(hashSet8);
                        hashSet6 = hashSet1;
                        hashMap2 = hashMap0;
                        hashSet7 = hashSet0;
                    }
                    else {
                        hashSet8 = hashSet2;
                        if(d0 instanceof n) {
                            hashSet7 = hashSet0;
                            d0.getAttributeNames(hashSet7);
                            hashSet6 = hashSet1;
                            hashMap2 = hashMap0;
                        }
                        else {
                            hashSet7 = hashSet0;
                            if(d0 instanceof p) {
                                if(arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(((p)d0));
                                hashSet6 = hashSet1;
                                hashMap2 = hashMap0;
                            }
                            else {
                                hashMap2 = hashMap0;
                                d0.setInterpolation(hashMap2);
                                hashSet6 = hashSet1;
                                d0.getAttributeNames(hashSet6);
                            }
                        }
                    }
                }
                hashSet2 = hashSet8;
                hashSet0 = hashSet7;
                hashMap0 = hashMap2;
                i0 = i3;
                hashSet1 = hashSet6;
                q0 = q3;
                arrayList1 = arrayList3;
                arrayList0 = arrayList4;
                s0 = s1;
                q1 = q2;
            }
            i4 = i0;
            q4 = q1;
            arrayList5 = arrayList1;
            q5 = q0;
            hashSet9 = hashSet0;
            hashSet10 = hashSet2;
            hashMap3 = hashMap0;
            s2 = s0;
            arrayList6 = arrayList0;
            hashSet11 = hashSet1;
            arrayList7 = arrayList2;
        }
        if(arrayList7 != null) {
            s2.A = (p[])arrayList7.toArray(new p[0]);
        }
        if(!hashSet11.isEmpty()) {
            s2.y = new HashMap();
            for(Iterator iterator1 = hashSet11.iterator(); iterator1.hasNext(); iterator1 = iterator3) {
                Object object1 = iterator1.next();
                String s3 = (String)object1;
                if(s3.startsWith("CUSTOM,")) {
                    SparseArray sparseArray0 = new SparseArray();
                    String s4 = s3.split(",")[1];
                    for(Object object2: arrayList5) {
                        androidx.constraintlayout.motion.widget.d d1 = (androidx.constraintlayout.motion.widget.d)object2;
                        HashMap hashMap4 = d1.e;
                        if(hashMap4 != null) {
                            a a0 = (a)hashMap4.get(s4);
                            if(a0 != null) {
                                sparseArray0.append(d1.a, a0);
                            }
                        }
                    }
                    iterator3 = iterator1;
                    g0 = G.makeCustomSpline(s3, sparseArray0);
                }
                else {
                    iterator3 = iterator1;
                    g0 = G.makeSpline(s3);
                }
                if(g0 != null) {
                    g0.setType(s3);
                    s2.y.put(s3, g0);
                }
            }
            if(arrayList5 != null) {
                for(Object object3: arrayList5) {
                    androidx.constraintlayout.motion.widget.d d2 = (androidx.constraintlayout.motion.widget.d)object3;
                    if(d2 instanceof f) {
                        d2.addValues(s2.y);
                    }
                }
            }
            q5.addValues(s2.y, 0);
            q4.addValues(s2.y, 100);
            for(Object object4: s2.y.keySet()) {
                String s5 = (String)object4;
                if(hashMap3.containsKey(s5)) {
                    Integer integer0 = (Integer)hashMap3.get(s5);
                    if(integer0 != null) {
                        v6 = (int)integer0;
                    }
                }
                else {
                    v6 = 0;
                }
                A a1 = (A)s2.y.get(s5);
                if(a1 != null) {
                    a1.setup(v6);
                }
            }
        }
        if(!hashSet9.isEmpty()) {
            if(s2.x == null) {
                s2.x = new HashMap();
            }
            for(Object object5: hashSet9) {
                String s6 = (String)object5;
                if(!s2.x.containsKey(s6)) {
                    if(s6.startsWith("CUSTOM,")) {
                        SparseArray sparseArray1 = new SparseArray();
                        String s7 = s6.split(",")[1];
                        for(Object object6: arrayList5) {
                            androidx.constraintlayout.motion.widget.d d3 = (androidx.constraintlayout.motion.widget.d)object6;
                            HashMap hashMap5 = d3.e;
                            if(hashMap5 != null) {
                                a a2 = (a)hashMap5.get(s7);
                                if(a2 != null) {
                                    sparseArray1.append(d3.a, a2);
                                }
                            }
                        }
                        w0 = W.makeCustomSpline(s6, sparseArray1);
                    }
                    else {
                        w0 = W.makeSpline(s6, v2);
                    }
                    if(w0 != null) {
                        w0.setType(s6);
                        s2.x.put(s6, w0);
                    }
                }
            }
            if(arrayList5 != null) {
                for(Object object7: arrayList5) {
                    androidx.constraintlayout.motion.widget.d d4 = (androidx.constraintlayout.motion.widget.d)object7;
                    if(d4 instanceof n) {
                        ((n)d4).addTimeValues(s2.x);
                    }
                }
            }
            for(Object object8: s2.x.keySet()) {
                String s8 = (String)object8;
                int v7 = hashMap3.containsKey(s8) ? ((int)(((Integer)hashMap3.get(s8)))) : 0;
                ((W)s2.x.get(s8)).setup(v7);
            }
        }
        int v8 = arrayList6.size();
        I[] arr_i = new I[v8 + 2];
        arr_i[0] = i4;
        arr_i[v8 + 1] = i1;
        if(arrayList6.size() > 0 && s2.e == -1) {
            s2.e = 0;
        }
        int v9 = 1;
        for(Object object9: arrayList6) {
            arr_i[v9] = (I)object9;
            ++v9;
        }
        HashSet hashSet12 = new HashSet();
        for(Object object10: i1.p.keySet()) {
            String s9 = (String)object10;
            if(i4.p.containsKey(s9) && !hashSet11.contains("CUSTOM," + s9)) {
                hashSet12.add(s9);
            }
        }
        String[] arr_s = (String[])hashSet12.toArray(new String[0]);
        s2.r = arr_s;
        s2.s = new int[arr_s.length];
        for(int v10 = 0; true; ++v10) {
            arr_s1 = s2.r;
            if(v10 >= arr_s1.length) {
                break;
            }
            String s10 = arr_s1[v10];
            s2.s[v10] = 0;
            for(int v11 = 0; v11 < v8 + 2; ++v11) {
                if(arr_i[v11].p.containsKey(s10)) {
                    a a3 = (a)arr_i[v11].p.get(s10);
                    if(a3 != null) {
                        s2.s[v10] = a3.numberOfInterpolatedValues() + s2.s[v10];
                        break;
                    }
                }
            }
        }
        int v12 = arr_i[0].l == androidx.constraintlayout.motion.widget.d.UNSET ? 0 : 1;
        int v13 = arr_s1.length + 18;
        boolean[] arr_z = new boolean[v13];
        for(int v14 = 1; v14 < v8 + 2; ++v14) {
            I i5 = arr_i[v14];
            I i6 = arr_i[v14 - 1];
            boolean z = I.a(i5.f, i6.f);
            boolean z1 = I.a(i5.g, i6.g);
            arr_z[0] |= I.a(i5.e, i6.e);
            int v15 = z | z1 | v12;
            arr_z[1] |= v15;
            arr_z[2] |= v15;
            arr_z[3] |= I.a(i5.h, i6.h);
            arr_z[4] |= I.a(i5.i, i6.i);
        }
        int v17 = 0;
        for(int v16 = 1; v16 < v13; ++v16) {
            if(arr_z[v16]) {
                ++v17;
            }
        }
        s2.o = new int[v17];
        int v18 = Math.max(2, v17);
        s2.p = new double[v18];
        s2.q = new double[v18];
        int v20 = 0;
        for(int v19 = 1; v19 < v13; ++v19) {
            if(arr_z[v19]) {
                s2.o[v20] = v19;
                ++v20;
            }
        }
        double[][] arr2_f = new double[v8 + 2][s2.o.length];
        double[] arr_f = new double[v8 + 2];
        for(int v21 = 0; v21 < v8 + 2; ++v21) {
            I i7 = arr_i[v21];
            double[] arr_f1 = arr2_f[v21];
            int[] arr_v = s2.o;
            float[] arr_f2 = {i7.e, i7.f, i7.g, i7.h, i7.i, i7.j};
            int v23 = 0;
            for(int v22 = 0; v22 < arr_v.length; ++v22) {
                int v24 = arr_v[v22];
                if(v24 < 6) {
                    arr_f1[v23] = (double)arr_f2[v24];
                    ++v23;
                }
            }
            arr_f[v21] = (double)arr_i[v21].d;
        }
        I i8 = i4;
        for(int v25 = 0; true; ++v25) {
            int[] arr_v1 = s2.o;
            if(v25 >= arr_v1.length) {
                break;
            }
            if(arr_v1[v25] < 6) {
                String s11 = j0.r(new StringBuilder(), I.t[s2.o[v25]], " [");
                for(int v26 = 0; v26 < v8 + 2; ++v26) {
                    StringBuilder stringBuilder0 = j0.s(s11);
                    stringBuilder0.append(arr2_f[v26][v25]);
                    s11 = stringBuilder0.toString();
                }
            }
        }
        s2.j = new d[s2.r.length + 1];
        int v27 = 0;
        while(true) {
            String[] arr_s2 = s2.r;
            if(v27 >= arr_s2.length) {
                break;
            }
            String s12 = arr_s2[v27];
            int v28 = 0;
            int v29 = 0;
            double[] arr_f3 = null;
            Object[] arr_object = null;
            while(v28 < v8 + 2) {
                if(arr_i[v28].p.containsKey(s12)) {
                    if(arr_object == null) {
                        arr_f3 = new double[v8 + 2];
                        a a4 = (a)arr_i[v28].p.get(s12);
                        int v30 = a4 == null ? 0 : a4.numberOfInterpolatedValues();
                        arr_object = new double[v8 + 2][v30];
                    }
                    I i9 = arr_i[v28];
                    arr_f3[v29] = (double)i9.d;
                    Object object11 = arr_object[v29];
                    a a5 = (a)i9.p.get(s12);
                    if(a5 != null) {
                        if(a5.numberOfInterpolatedValues() == 1) {
                            object11[0] = (double)a5.getValueToInterpolate();
                        }
                        else {
                            int v31 = a5.numberOfInterpolatedValues();
                            float[] arr_f4 = new float[v31];
                            a5.getValuesToInterpolate(arr_f4);
                            int v32 = 0;
                            for(int v33 = 0; v32 < v31; ++v33) {
                                object11[v33] = (double)arr_f4[v32];
                                ++v32;
                            }
                        }
                    }
                    s13 = s12;
                    ++v29;
                }
                else {
                    s13 = s12;
                }
                ++v28;
                s12 = s13;
            }
            double[] arr_f5 = Arrays.copyOf(arr_f3, v29);
            double[][] arr2_f1 = (double[][])Arrays.copyOf(arr_object, v29);
            d[] arr_d = s2.j;
            ++v27;
            arr_d[v27] = d.get(s2.e, arr_f5, arr2_f1);
        }
        d[] arr_d1 = s2.j;
        arr_d1[0] = d.get(s2.e, arr_f, arr2_f);
        if(arr_i[0].l != androidx.constraintlayout.motion.widget.d.UNSET) {
            int[] arr_v2 = new int[v8 + 2];
            double[] arr_f6 = new double[v8 + 2];
            double[][] arr2_f2 = new double[v8 + 2][2];
            for(int v34 = 0; v34 < v8 + 2; ++v34) {
                I i10 = arr_i[v34];
                arr_v2[v34] = i10.l;
                arr_f6[v34] = (double)i10.d;
                double[] arr_f7 = arr2_f2[v34];
                arr_f7[0] = (double)i10.f;
                arr_f7[1] = (double)i10.g;
            }
            s2.k = d.getArc(arr_v2, arr_f6, arr2_f2);
        }
        s2.z = new HashMap();
        if(arrayList5 != null) {
            float f47 = NaNf;
            for(Object object12: hashSet10) {
                String s14 = (String)object12;
                o0.q q6 = o0.q.makeSpline(s14);
                if(q6 != null) {
                    if(!q6.variesByPath() || !Float.isNaN(f47)) {
                        i12 = i8;
                    }
                    else {
                        float[] arr_f8 = new float[2];
                        double f48 = 0.0;
                        float f50 = 0.0f;
                        int v35 = 0;
                        for(double f49 = 0.0; v35 < 100; f49 = (double)arr_f8[1]) {
                            float f51 = ((float)v35) * 0.010101f;
                            double f52 = (double)f51;
                            g g1 = i8.b;
                            float f53 = NaNf;
                            float f54 = 0.0f;
                            for(Object object13: arrayList6) {
                                I i11 = (I)object13;
                                g g2 = i11.b;
                                if(g2 != null) {
                                    float f55 = i11.d;
                                    if(f55 < f51) {
                                        g1 = g2;
                                        f54 = f55;
                                    }
                                    else if(Float.isNaN(f53)) {
                                        f53 = i11.d;
                                    }
                                }
                            }
                            if(g1 != null) {
                                if(Float.isNaN(f53)) {
                                    f53 = 1.0f;
                                }
                                f52 = (double)(((float)g1.get(((double)((f51 - f54) / (f53 - f54))))) * (f53 - f54) + f54);
                            }
                            s2.j[0].getPos(f52, s2.p);
                            s2.f.b(f52, s2.o, s2.p, arr_f8, 0);
                            if(v35 > 0) {
                                f50 += (float)Math.hypot(f49 - ((double)arr_f8[1]), f48 - ((double)arr_f8[0]));
                            }
                            ++v35;
                            f48 = (double)arr_f8[0];
                        }
                        i12 = i8;
                        f47 = f50;
                    }
                    q6.setType(s14);
                    s2.z.put(s14, q6);
                    i8 = i12;
                }
            }
            for(Object object14: arrayList5) {
                androidx.constraintlayout.motion.widget.d d5 = (androidx.constraintlayout.motion.widget.d)object14;
                if(d5 instanceof h) {
                    ((h)d5).addCycleValues(s2.z);
                }
            }
            for(Object object15: s2.z.values()) {
                ((o0.q)object15).setup(f47);
            }
        }
    }

    public void setupRelative(s s0) {
        this.f.setupRelative(s0, s0.f);
        this.g.setupRelative(s0, s0.g);
    }

    @Override
    public String toString() {
        return " start: x: " + this.f.f + " y: " + this.f.g + " end: x: " + this.g.f + " y: " + this.g.g;
    }
}

