package q5;

import android.content.res.ColorStateList;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import g5.a;

public class i extends Drawable.ConstantState {
    public p a;
    public a b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public Paint.Style u;

    public i(i i0) {
        super();
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 0xFF;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = i0.a;
        this.b = i0.b;
        this.k = i0.k;
        this.c = i0.c;
        this.d = i0.d;
        this.g = i0.g;
        this.f = i0.f;
        this.l = i0.l;
        this.i = i0.i;
        this.r = i0.r;
        this.p = i0.p;
        this.t = i0.t;
        this.j = i0.j;
        this.m = i0.m;
        this.n = i0.n;
        this.o = i0.o;
        this.q = i0.q;
        this.s = i0.s;
        this.e = i0.e;
        this.u = i0.u;
        if(i0.h != null) {
            this.h = new Rect(i0.h);
        }
    }

    public i(p p0, a a0) {
        super();
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 0xFF;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = p0;
        this.b = a0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        Drawable drawable0 = new j(this);
        drawable0.f = true;
        return drawable0;
    }
}

