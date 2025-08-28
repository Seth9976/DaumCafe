package X4;

import O4.b;
import O4.f;
import O4.k;
import O4.l;
import P4.a;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.G0;
import com.google.android.material.card.MaterialCardView;
import k5.o;
import q5.e;
import q5.j;
import q5.m;
import q5.n;
import q5.p;

public final class d {
    public static final ColorDrawable A = null;
    public static final int DEFAULT_FADE_ANIM_DURATION = 300;
    public final MaterialCardView a;
    public final Rect b;
    public final j c;
    public final j d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Drawable i;
    public Drawable j;
    public ColorStateList k;
    public ColorStateList l;
    public p m;
    public ColorStateList n;
    public Drawable o;
    public LayerDrawable p;
    public j q;
    public j r;
    public boolean s;
    public boolean t;
    public ValueAnimator u;
    public final TimeInterpolator v;
    public final int w;
    public final int x;
    public float y;
    public static final double z;

    static {
        d.z = 0.707107;
        d.A = Build.VERSION.SDK_INT > 28 ? null : new ColorDrawable();
    }

    public d(MaterialCardView materialCardView0, AttributeSet attributeSet0, int v, int v1) {
        super();
        this.b = new Rect();
        this.s = false;
        this.y = 0.0f;
        this.a = materialCardView0;
        j j0 = new j(materialCardView0.getContext(), attributeSet0, v, v1);
        this.c = j0;
        j0.initializeElevationOverlay(materialCardView0.getContext());
        j0.setShadowColor(-12303292);
        n n0 = j0.getShapeAppearanceModel().toBuilder();
        TypedArray typedArray0 = materialCardView0.getContext().obtainStyledAttributes(attributeSet0, l.CardView, v, k.CardView);
        if(typedArray0.hasValue(l.CardView_cardCornerRadius)) {
            n0.setAllCornerSizes(typedArray0.getDimension(l.CardView_cardCornerRadius, 0.0f));
        }
        this.d = new j();
        this.g(n0.build());
        this.v = o.resolveThemeInterpolator(materialCardView0.getContext(), b.motionEasingLinearInterpolator, a.LINEAR_INTERPOLATOR);
        this.w = o.resolveThemeDuration(materialCardView0.getContext(), b.motionDurationShort2, 300);
        this.x = o.resolveThemeDuration(materialCardView0.getContext(), b.motionDurationShort1, 300);
        typedArray0.recycle();
    }

    public final float a() {
        return Math.max(Math.max(d.b(this.m.getTopLeftCorner(), this.c.getTopLeftCornerResolvedSize()), d.b(this.m.getTopRightCorner(), this.c.getTopRightCornerResolvedSize())), Math.max(d.b(this.m.getBottomRightCorner(), this.c.getBottomRightCornerResolvedSize()), d.b(this.m.getBottomLeftCorner(), this.c.getBottomLeftCornerResolvedSize())));
    }

    public void animateCheckedIcon(boolean z) {
        float f = z ? 1.0f - this.y : this.y;
        ValueAnimator valueAnimator0 = this.u;
        if(valueAnimator0 != null) {
            valueAnimator0.cancel();
            this.u = null;
        }
        ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{this.y, (z ? 1.0f : 0.0f)});
        this.u = valueAnimator1;
        valueAnimator1.addUpdateListener(new X4.b(this, 0));
        this.u.setInterpolator(this.v);
        this.u.setDuration(((long)(((float)(z ? this.w : this.x)) * f)));
        this.u.start();
    }

    public static float b(q5.d d0, float f) {
        if(d0 instanceof m) {
            return (float)((1.0 - d.z) * ((double)f));
        }
        return d0 instanceof e ? f / 2.0f : 0.0f;
    }

    public final LayerDrawable c() {
        RippleDrawable rippleDrawable0;
        if(this.o == null) {
            if(n5.b.USE_FRAMEWORK_RIPPLE) {
                this.r = new j(this.m);
                rippleDrawable0 = new RippleDrawable(this.k, null, this.r);
            }
            else {
                rippleDrawable0 = new StateListDrawable();
                j j0 = new j(this.m);
                this.q = j0;
                j0.setFillColor(this.k);
                ((StateListDrawable)rippleDrawable0).addState(new int[]{0x10100A7}, this.q);
            }
            this.o = rippleDrawable0;
        }
        if(this.p == null) {
            LayerDrawable layerDrawable0 = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable0;
            layerDrawable0.setId(2, f.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    public final c d(Drawable drawable0) {
        MaterialCardView materialCardView0 = this.a;
        if(materialCardView0.getUseCompatPadding()) {
            float f = 0.0f;
            int v = (int)Math.ceil(materialCardView0.getMaxCardElevation() * 1.5f + (this.h() ? this.a() : 0.0f));
            float f1 = materialCardView0.getMaxCardElevation();
            if(this.h()) {
                f = this.a();
            }
            int v1 = (int)Math.ceil(f1 + f);
            return new c(drawable0, v1, v, v1, v);  // 初始化器: Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V
        }
        return new c(drawable0, 0, 0, 0, 0);  // 初始化器: Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V
    }

    public final void e(int v, int v1) {
        int v9;
        int v8;
        int v3;
        int v2;
        if(this.p != null) {
            MaterialCardView materialCardView0 = this.a;
            if(materialCardView0.getUseCompatPadding()) {
                float f = 0.0f;
                v2 = (int)Math.ceil((materialCardView0.getMaxCardElevation() * 1.5f + (this.h() ? this.a() : 0.0f)) * 2.0f);
                float f1 = materialCardView0.getMaxCardElevation();
                if(this.h()) {
                    f = this.a();
                }
                v3 = (int)Math.ceil((f1 + f) * 2.0f);
            }
            else {
                v2 = 0;
                v3 = 0;
            }
            int v4 = (this.g & 0x800005) == 0x800005 ? v - this.e - this.f - v3 : this.e;
            int v5 = (this.g & 80) == 80 ? this.e : v1 - this.e - this.f - v2;
            int v6 = (this.g & 0x800005) == 0x800005 ? this.e : v - this.e - this.f - v3;
            int v7 = (this.g & 80) == 80 ? v1 - this.e - this.f - v2 : this.e;
            if(G0.getLayoutDirection(materialCardView0) == 1) {
                v8 = v6;
                v9 = v4;
            }
            else {
                v9 = v6;
                v8 = v4;
            }
            this.p.setLayerInset(2, v8, v7, v9, v5);
        }
    }

    public final void f(Drawable drawable0) {
        if(drawable0 == null) {
            this.j = d.A;
        }
        else {
            Drawable drawable1 = drawable0.mutate();
            this.j = drawable1;
            y0.c.setTintList(drawable1, this.l);
            this.setChecked(this.a.isChecked());
        }
        LayerDrawable layerDrawable0 = this.p;
        if(layerDrawable0 != null) {
            layerDrawable0.setDrawableByLayerId(f.mtrl_card_checked_layer_id, this.j);
        }
    }

    public final void g(p p0) {
        this.m = p0;
        this.c.setShapeAppearanceModel(p0);
        boolean z = this.c.isRoundRect();
        this.c.setShadowBitmapDrawingEnable(!z);
        j j0 = this.d;
        if(j0 != null) {
            j0.setShapeAppearanceModel(p0);
        }
        j j1 = this.r;
        if(j1 != null) {
            j1.setShapeAppearanceModel(p0);
        }
        j j2 = this.q;
        if(j2 != null) {
            j2.setShapeAppearanceModel(p0);
        }
    }

    // 去混淆评级： 低(30)
    public final boolean h() {
        return this.a.getPreventCornerOverlap() && this.c.isRoundRect() && this.a.getUseCompatPadding();
    }

    public final boolean i() {
        View view0 = this.a;
        if(view0.isClickable()) {
            return true;
        }
        while(view0.isDuplicateParentStateEnabled() && view0.getParent() instanceof View) {
            view0 = (View)view0.getParent();
        }
        return view0.isClickable();
    }

    public final void j() {
        Drawable drawable0 = this.i;
        LayerDrawable layerDrawable0 = this.i() ? this.c() : this.d;
        this.i = layerDrawable0;
        if(drawable0 != layerDrawable0) {
            MaterialCardView materialCardView0 = this.a;
            if(materialCardView0.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable)materialCardView0.getForeground()).setDrawable(layerDrawable0);
                return;
            }
            materialCardView0.setForeground(this.d(layerDrawable0));
        }
    }

    public final void k() {
        MaterialCardView materialCardView0 = this.a;
        float f = 0.0f;
        float f1 = materialCardView0.getPreventCornerOverlap() && !this.c.isRoundRect() || this.h() ? this.a() : 0.0f;
        if(materialCardView0.getPreventCornerOverlap() && materialCardView0.getUseCompatPadding()) {
            double f2 = (double)materialCardView0.getCardViewRadius();
            f = (float)((1.0 - d.z) * f2);
        }
        int v = (int)(f1 - f);
        materialCardView0.e(this.b.left + v, this.b.top + v, this.b.right + v, this.b.bottom + v);
    }

    public final void l() {
        MaterialCardView materialCardView0 = this.a;
        if(!this.s) {
            materialCardView0.setBackgroundInternal(this.d(this.c));
        }
        materialCardView0.setForeground(this.d(this.i));
    }

    public void setChecked(boolean z) {
        this.setChecked(z, false);
    }

    public void setChecked(boolean z, boolean z1) {
        Drawable drawable0 = this.j;
        if(drawable0 != null) {
            if(z1) {
                this.animateCheckedIcon(z);
                return;
            }
            drawable0.setAlpha((z ? 0xFF : 0));
            this.y = z ? 1.0f : 0.0f;
        }
    }
}

