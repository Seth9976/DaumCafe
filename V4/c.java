package V4;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.G0;
import com.google.android.material.button.MaterialButton;
import d5.b;
import q5.F;
import q5.j;
import q5.p;

public final class c {
    public final MaterialButton a;
    public p b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public j m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public RippleDrawable s;
    public int t;

    public c(MaterialButton materialButton0, p p0) {
        super();
        this.n = false;
        this.o = false;
        this.p = false;
        this.r = true;
        this.a = materialButton0;
        this.b = p0;
    }

    public final j a(boolean z) {
        return this.s == null || this.s.getNumberOfLayers() <= 0 ? null : ((j)((LayerDrawable)((InsetDrawable)this.s.getDrawable(0)).getDrawable()).getDrawable(!z));
    }

    public final void b(p p0) {
        this.b = p0;
        if(this.a(false) != null) {
            this.a(false).setShapeAppearanceModel(p0);
        }
        if(this.a(true) != null) {
            this.a(true).setShapeAppearanceModel(p0);
        }
        if(this.getMaskDrawable() != null) {
            this.getMaskDrawable().setShapeAppearanceModel(p0);
        }
    }

    public final void c(int v, int v1) {
        MaterialButton materialButton0 = this.a;
        int v2 = G0.getPaddingStart(materialButton0);
        int v3 = materialButton0.getPaddingTop();
        int v4 = G0.getPaddingEnd(materialButton0);
        int v5 = materialButton0.getPaddingBottom();
        int v6 = this.e;
        int v7 = this.f;
        this.f = v1;
        this.e = v;
        if(!this.o) {
            this.d();
        }
        G0.setPaddingRelative(materialButton0, v2, v3 + v - v6, v4, v5 + v1 - v7);
    }

    public final void d() {
        j j0 = new j(this.b);
        MaterialButton materialButton0 = this.a;
        j0.initializeElevationOverlay(materialButton0.getContext());
        y0.c.setTintList(j0, this.j);
        PorterDuff.Mode porterDuff$Mode0 = this.i;
        if(porterDuff$Mode0 != null) {
            y0.c.setTintMode(j0, porterDuff$Mode0);
        }
        j0.setStroke(((float)this.h), this.k);
        j j1 = new j(this.b);
        j1.setTint(0);
        j1.setStroke(((float)this.h), (this.n ? b.getColor(materialButton0, O4.b.colorSurface) : 0));
        j j2 = new j(this.b);
        this.m = j2;
        y0.c.setTint(j2, -1);
        RippleDrawable rippleDrawable0 = new RippleDrawable(n5.b.sanitizeRippleDrawableColor(this.l), new InsetDrawable(new LayerDrawable(new Drawable[]{j1, j0}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable0;
        materialButton0.setInternalBackground(rippleDrawable0);
        j j3 = this.a(false);
        if(j3 != null) {
            j3.setElevation(((float)this.t));
            j3.setState(materialButton0.getDrawableState());
        }
    }

    public final void e() {
        int v = 0;
        j j0 = this.a(false);
        j j1 = this.a(true);
        if(j0 != null) {
            j0.setStroke(((float)this.h), this.k);
            if(j1 != null) {
                float f = (float)this.h;
                if(this.n) {
                    v = b.getColor(this.a, O4.b.colorSurface);
                }
                j1.setStroke(f, v);
            }
        }
    }

    public int getInsetBottom() {
        return this.f;
    }

    public int getInsetTop() {
        return this.e;
    }

    public F getMaskDrawable() {
        if(this.s != null && this.s.getNumberOfLayers() > 1) {
            return this.s.getNumberOfLayers() <= 2 ? ((F)this.s.getDrawable(1)) : ((F)this.s.getDrawable(2));
        }
        return null;
    }

    public void setInsetBottom(int v) {
        this.c(this.e, v);
    }

    public void setInsetTop(int v) {
        this.c(v, this.f);
    }
}

