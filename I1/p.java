package I1;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;
import w0.d;
import w0.w;
import x0.l;

public final class p extends s {
    public d d;
    public float e;
    public d f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public Paint.Cap l;
    public Paint.Join m;
    public float n;

    @Override  // I1.s
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // I1.s
    public boolean canApplyTheme() {
        return false;
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f.getColor();
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.d.getColor();
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.i;
    }

    public void inflate(Resources resources0, AttributeSet attributeSet0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) {
        TypedArray typedArray0 = w.obtainAttributes(resources0, resources$Theme0, attributeSet0, a.c);
        if(w.hasAttribute(xmlPullParser0, "pathData")) {
            String s = typedArray0.getString(0);
            if(s != null) {
                this.b = s;
            }
            String s1 = typedArray0.getString(2);
            if(s1 != null) {
                this.a = l.createNodesFromPathData(s1);
            }
            this.f = w.getNamedComplexColor(typedArray0, xmlPullParser0, resources$Theme0, "fillColor", 1, 0);
            this.h = w.getNamedFloat(typedArray0, xmlPullParser0, "fillAlpha", 12, this.h);
            int v = w.getNamedInt(typedArray0, xmlPullParser0, "strokeLineCap", 8, -1);
            Paint.Cap paint$Cap0 = this.l;
            switch(v) {
                case 0: {
                    paint$Cap0 = Paint.Cap.BUTT;
                    break;
                }
                case 1: {
                    paint$Cap0 = Paint.Cap.ROUND;
                    break;
                }
                case 2: {
                    paint$Cap0 = Paint.Cap.SQUARE;
                }
            }
            this.l = paint$Cap0;
            int v1 = w.getNamedInt(typedArray0, xmlPullParser0, "strokeLineJoin", 9, -1);
            Paint.Join paint$Join0 = this.m;
            switch(v1) {
                case 0: {
                    paint$Join0 = Paint.Join.MITER;
                    break;
                }
                case 1: {
                    paint$Join0 = Paint.Join.ROUND;
                    break;
                }
                case 2: {
                    paint$Join0 = Paint.Join.BEVEL;
                }
            }
            this.m = paint$Join0;
            this.n = w.getNamedFloat(typedArray0, xmlPullParser0, "strokeMiterLimit", 10, this.n);
            this.d = w.getNamedComplexColor(typedArray0, xmlPullParser0, resources$Theme0, "strokeColor", 3, 0);
            this.g = w.getNamedFloat(typedArray0, xmlPullParser0, "strokeAlpha", 11, this.g);
            this.e = w.getNamedFloat(typedArray0, xmlPullParser0, "strokeWidth", 4, this.e);
            this.j = w.getNamedFloat(typedArray0, xmlPullParser0, "trimPathEnd", 6, this.j);
            this.k = w.getNamedFloat(typedArray0, xmlPullParser0, "trimPathOffset", 7, this.k);
            this.i = w.getNamedFloat(typedArray0, xmlPullParser0, "trimPathStart", 5, this.i);
            this.c = w.getNamedInt(typedArray0, xmlPullParser0, "fillType", 13, this.c);
        }
        typedArray0.recycle();
    }

    // 去混淆评级： 低(20)
    @Override  // I1.r
    public boolean isStateful() {
        return this.f.isStateful() || this.d.isStateful();
    }

    @Override  // I1.r
    public boolean onStateChanged(int[] arr_v) {
        boolean z = this.f.onStateChanged(arr_v);
        return this.d.onStateChanged(arr_v) | z;
    }

    public void setFillAlpha(float f) {
        this.h = f;
    }

    public void setFillColor(int v) {
        this.f.setColor(v);
    }

    public void setStrokeAlpha(float f) {
        this.g = f;
    }

    public void setStrokeColor(int v) {
        this.d.setColor(v);
    }

    public void setStrokeWidth(float f) {
        this.e = f;
    }

    public void setTrimPathEnd(float f) {
        this.j = f;
    }

    public void setTrimPathOffset(float f) {
        this.k = f;
    }

    public void setTrimPathStart(float f) {
        this.i = f;
    }
}

