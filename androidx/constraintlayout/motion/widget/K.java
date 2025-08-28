package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.x;
import java.util.HashMap;
import m0.g;

public final class k extends l {
    public static final String DRAWPATH = "drawPath";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_AXIS = 3;
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    public String g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public float q;
    public float r;

    public k() {
        super();
        this.f = d.UNSET;
        this.g = null;
        this.h = d.UNSET;
        this.i = 0;
        this.j = NaNf;
        this.k = NaNf;
        this.l = NaNf;
        this.m = NaNf;
        this.n = NaNf;
        this.o = NaNf;
        this.p = 0;
        this.q = NaNf;
        this.r = NaNf;
        this.d = 2;
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void addValues(HashMap hashMap0) {
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d clone() {
        return new k().copy(this);
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public d copy(d d0) {
        super.copy(d0);
        this.g = ((k)d0).g;
        this.h = ((k)d0).h;
        this.i = ((k)d0).i;
        this.j = ((k)d0).j;
        this.k = NaNf;
        this.l = ((k)d0).l;
        this.m = ((k)d0).m;
        this.n = ((k)d0).n;
        this.o = ((k)d0).o;
        this.q = ((k)d0).q;
        this.r = ((k)d0).r;
        return this;
    }

    @Override  // androidx.constraintlayout.motion.widget.l
    public boolean intersects(int v, int v1, RectF rectF0, RectF rectF1, float f, float f1) {
        float f2 = rectF0.centerX();
        float f3 = rectF0.centerY();
        float f4 = rectF1.centerX();
        float f5 = rectF1.centerY();
        switch(this.p) {
            case 1: {
                float f12 = f4 - f2;
                float f13 = f5 - f3;
                this.q = -f13 * this.m + (f12 * this.l + f2);
                this.r = f12 * this.m + (f13 * this.l + f3);
                return Math.abs(f - this.q) < 20.0f && Math.abs(f1 - this.r) < 20.0f;
            }
            case 2: {
                this.q = ((float)v) * this.l + 0.0f;
                this.r = ((float)v1) * this.l + 0.0f;
                return Math.abs(f - this.q) < 20.0f && Math.abs(f1 - this.r) < 20.0f;
            }
            default: {
                float f6 = f4 - f2;
                float f7 = f5 - f3;
                float f8 = 0.0f;
                float f9 = Float.isNaN(this.l) ? 0.0f : this.l;
                float f10 = Float.isNaN(this.o) ? 0.0f : this.o;
                float f11 = Float.isNaN(this.m) ? 0.0f : this.m;
                if(!Float.isNaN(this.n)) {
                    f8 = this.n;
                }
                this.q = (float)(((int)(f8 * f7 + (f9 * f6 + f2))));
                this.r = (float)(((int)(f7 * f11 + (f6 * f10 + f3))));
                return Math.abs(f - this.q) < 20.0f && Math.abs(f1 - this.r) < 20.0f;
            }
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void load(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.KeyPosition);
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = j.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v3 = typedArray0.getResourceId(v2, this.b);
                        this.b = v3;
                        if(v3 == -1) {
                            this.c = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        this.c = typedArray0.getString(v2);
                    }
                    else {
                        this.b = typedArray0.getResourceId(v2, this.b);
                    }
                    break;
                }
                case 2: {
                    this.a = typedArray0.getInt(v2, this.a);
                    break;
                }
                case 3: {
                    if(typedArray0.peekValue(v2).type == 3) {
                        this.g = typedArray0.getString(v2);
                    }
                    else {
                        String[] arr_s = g.NAMED_EASING;
                        this.g = arr_s[typedArray0.getInteger(v2, 0)];
                    }
                    break;
                }
                case 4: {
                    this.f = typedArray0.getInteger(v2, this.f);
                    break;
                }
                case 5: {
                    this.i = typedArray0.getInt(v2, this.i);
                    break;
                }
                case 6: {
                    this.l = typedArray0.getFloat(v2, this.l);
                    break;
                }
                case 7: {
                    this.m = typedArray0.getFloat(v2, this.m);
                    break;
                }
                case 8: {
                    float f = typedArray0.getFloat(v2, this.k);
                    this.j = f;
                    this.k = f;
                    break;
                }
                case 9: {
                    this.p = typedArray0.getInt(v2, this.p);
                    break;
                }
                case 10: {
                    this.h = typedArray0.getInt(v2, this.h);
                    break;
                }
                case 11: {
                    this.j = typedArray0.getFloat(v2, this.j);
                    break;
                }
                case 12: {
                    this.k = typedArray0.getFloat(v2, this.k);
                    break;
                }
                default: {
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
        if(this.a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }

    @Override  // androidx.constraintlayout.motion.widget.l
    public void positionAttributes(View view0, RectF rectF0, RectF rectF1, float f, float f1, String[] arr_s, float[] arr_f) {
        switch(this.p) {
            case 1: {
                float f6 = rectF0.centerX();
                float f7 = rectF0.centerY();
                float f8 = rectF1.centerX() - f6;
                float f9 = rectF1.centerY() - f7;
                float f10 = (float)Math.hypot(f8, f9);
                if(((double)f10) < 0.0001) {
                    System.out.println("distance ~ 0");
                    arr_f[0] = 0.0f;
                    arr_f[1] = 0.0f;
                    return;
                }
                float f11 = f8 / f10;
                float f12 = f9 / f10;
                float f13 = f1 - f7;
                float f14 = f - f6;
                float f15 = (f11 * f13 - f14 * f12) / f10;
                float f16 = (f12 * f13 + f11 * f14) / f10;
                String s1 = arr_s[0];
                if(s1 == null) {
                    arr_s[0] = "percentX";
                    arr_s[1] = "percentY";
                    arr_f[0] = f16;
                    arr_f[1] = f15;
                }
                else if("percentX".equals(s1)) {
                    arr_f[0] = f16;
                    arr_f[1] = f15;
                    return;
                }
                return;
            }
            case 2: {
                rectF0.centerX();
                rectF0.centerY();
                rectF1.centerX();
                rectF1.centerY();
                ViewGroup viewGroup0 = (ViewGroup)view0.getParent();
                int v = viewGroup0.getWidth();
                int v1 = viewGroup0.getHeight();
                String s2 = arr_s[0];
                if(s2 != null) {
                    if("percentX".equals(s2)) {
                        arr_f[0] = f / ((float)v);
                        arr_f[1] = f1 / ((float)v1);
                        return;
                    }
                    arr_f[1] = f / ((float)v);
                    arr_f[0] = f1 / ((float)v1);
                    return;
                }
                arr_s[0] = "percentX";
                arr_f[0] = f / ((float)v);
                arr_s[1] = "percentY";
                arr_f[1] = f1 / ((float)v1);
                return;
            }
            case 3: {
                float f17 = rectF0.centerX();
                float f18 = rectF0.centerY();
                float f19 = rectF1.centerX();
                float f20 = rectF1.centerY();
                if(f17 > f19) {
                    float f21 = f19;
                    f19 = f17;
                    f17 = f21;
                }
                if(f18 <= f20) {
                    float f22 = f20;
                    f20 = f18;
                    f18 = f22;
                }
                float f23 = f19 - f17;
                float f24 = f18 - f20;
                String s3 = arr_s[0];
                if(s3 != null) {
                    if("percentX".equals(s3)) {
                        arr_f[0] = (f - f17) / f23;
                        arr_f[1] = (f1 - f20) / f24;
                        return;
                    }
                    arr_f[1] = (f - f17) / f23;
                    arr_f[0] = (f1 - f20) / f24;
                    return;
                }
                arr_s[0] = "percentX";
                arr_f[0] = (f - f17) / f23;
                arr_s[1] = "percentY";
                arr_f[1] = (f1 - f20) / f24;
                return;
            }
            default: {
                float f2 = rectF0.centerX();
                float f3 = rectF0.centerY();
                float f4 = rectF1.centerX() - f2;
                float f5 = rectF1.centerY() - f3;
                String s = arr_s[0];
                if(s != null) {
                    if("percentX".equals(s)) {
                        arr_f[0] = (f - f2) / f4;
                        arr_f[1] = (f1 - f3) / f5;
                        return;
                    }
                    arr_f[1] = (f - f2) / f4;
                    arr_f[0] = (f1 - f3) / f5;
                    return;
                }
                arr_s[0] = "percentX";
                arr_f[0] = (f - f2) / f4;
                arr_s[1] = "percentY";
                arr_f[1] = (f1 - f3) / f5;
            }
        }
    }

    public void setType(int v) {
        this.p = v;
    }

    @Override  // androidx.constraintlayout.motion.widget.d
    public void setValue(String s, Object object0) {
        s.getClass();
        switch(s) {
            case "drawPath": {
                this.i = d.b(object0);
                return;
            }
            case "percentHeight": {
                this.k = d.a(object0);
                return;
            }
            case "percentWidth": {
                this.j = d.a(object0);
                return;
            }
            case "percentX": {
                this.l = d.a(object0);
                return;
            }
            case "percentY": {
                this.m = d.a(object0);
                return;
            }
            case "sizePercent": {
                float f = d.a(object0);
                this.j = f;
                this.k = f;
                return;
            }
            case "transitionEasing": {
                this.g = object0.toString();
            }
        }
    }
}

