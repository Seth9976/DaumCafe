package I1;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.util.AttributeSet;
import androidx.collection.f;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import w0.w;

public final class q extends r {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public q() {
        super();
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }

    public q(q q0, f f0) {
        super();
        p p0;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix0 = new Matrix();
        this.j = matrix0;
        this.k = null;
        this.c = q0.c;
        this.d = q0.d;
        this.e = q0.e;
        this.f = q0.f;
        this.g = q0.g;
        this.h = q0.h;
        this.i = q0.i;
        String s = q0.k;
        this.k = s;
        if(s != null) {
            f0.put(s, this);
        }
        matrix0.set(q0.j);
        ArrayList arrayList0 = q0.b;
        for(int v = 0; v < arrayList0.size(); ++v) {
            Object object0 = arrayList0.get(v);
            if(object0 instanceof q) {
                q q1 = new q(((q)object0), f0);
                this.b.add(q1);
            }
            else {
                if(object0 instanceof p) {
                    p0 = new p(((p)object0));  // 初始化器: LI1/s;-><init>(LI1/s;)V
                    p0.e = 0.0f;
                    p0.g = 1.0f;
                    p0.h = 1.0f;
                    p0.i = 0.0f;
                    p0.j = 1.0f;
                    p0.k = 0.0f;
                    p0.l = Paint.Cap.BUTT;
                    p0.m = Paint.Join.MITER;
                    p0.n = 4.0f;
                    ((p)object0).getClass();
                    p0.d = ((p)object0).d;
                    p0.e = ((p)object0).e;
                    p0.g = ((p)object0).g;
                    p0.f = ((p)object0).f;
                    p0.c = ((p)object0).c;
                    p0.h = ((p)object0).h;
                    p0.i = ((p)object0).i;
                    p0.j = ((p)object0).j;
                    p0.k = ((p)object0).k;
                    p0.l = ((p)object0).l;
                    p0.m = ((p)object0).m;
                    p0.n = ((p)object0).n;
                }
                else {
                    if(!(object0 instanceof o)) {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    p0 = new o(((o)object0));  // 初始化器: LI1/s;-><init>(LI1/s;)V
                }
                this.b.add(p0);
                String s1 = p0.b;
                if(s1 != null) {
                    f0.put(s1, p0);
                }
            }
        }
    }

    public final void a() {
        this.j.reset();
        this.j.postTranslate(-this.d, -this.e);
        this.j.postScale(this.f, this.g);
        this.j.postRotate(this.c, 0.0f, 0.0f);
        this.j.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void inflate(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
        TypedArray typedArray0 = w.obtainAttributes(resources0, resources$Theme0, attributeSet0, a.b);
        this.c = w.getNamedFloat(typedArray0, xmlPullParser0, "rotation", 5, this.c);
        this.d = typedArray0.getFloat(1, this.d);
        this.e = typedArray0.getFloat(2, this.e);
        this.f = w.getNamedFloat(typedArray0, xmlPullParser0, "scaleX", 3, this.f);
        this.g = w.getNamedFloat(typedArray0, xmlPullParser0, "scaleY", 4, this.g);
        this.h = w.getNamedFloat(typedArray0, xmlPullParser0, "translateX", 6, this.h);
        this.i = w.getNamedFloat(typedArray0, xmlPullParser0, "translateY", 7, this.i);
        String s = typedArray0.getString(0);
        if(s != null) {
            this.k = s;
        }
        this.a();
        typedArray0.recycle();
    }

    @Override  // I1.r
    public boolean isStateful() {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.b;
            if(v >= arrayList0.size()) {
                break;
            }
            if(((r)arrayList0.get(v)).isStateful()) {
                return true;
            }
        }
        return false;
    }

    @Override  // I1.r
    public boolean onStateChanged(int[] arr_v) {
        boolean z = false;
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.b;
            if(v >= arrayList0.size()) {
                break;
            }
            z |= ((r)arrayList0.get(v)).onStateChanged(arr_v);
        }
        return z;
    }

    public void setPivotX(float f) {
        if(f != this.d) {
            this.d = f;
            this.a();
        }
    }

    public void setPivotY(float f) {
        if(f != this.e) {
            this.e = f;
            this.a();
        }
    }

    public void setRotation(float f) {
        if(f != this.c) {
            this.c = f;
            this.a();
        }
    }

    public void setScaleX(float f) {
        if(f != this.f) {
            this.f = f;
            this.a();
        }
    }

    public void setScaleY(float f) {
        if(f != this.g) {
            this.g = f;
            this.a();
        }
    }

    public void setTranslateX(float f) {
        if(f != this.h) {
            this.h = f;
            this.a();
        }
    }

    public void setTranslateY(float f) {
        if(f != this.i) {
            this.i = f;
            this.a();
        }
    }
}

