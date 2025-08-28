package s5;

import O4.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.G0;
import com.google.android.material.internal.V;
import d5.b;
import m5.d;
import q5.j;
import q5.p;
import x5.a;
import y0.c;

public abstract class u extends FrameLayout {
    public v b;
    public final p c;
    public int d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public Rect k;
    public boolean l;
    public static final t m;

    static {
        u.m = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public u(Context context0, AttributeSet attributeSet0) {
        super(a.wrap(context0, attributeSet0, 0, 0), attributeSet0);
        Drawable drawable0;
        j j0;
        Context context1 = this.getContext();
        TypedArray typedArray0 = context1.obtainStyledAttributes(attributeSet0, l.SnackbarLayout);
        if(typedArray0.hasValue(l.SnackbarLayout_elevation)) {
            G0.setElevation(this, ((float)typedArray0.getDimensionPixelSize(l.SnackbarLayout_elevation, 0)));
        }
        this.d = typedArray0.getInt(l.SnackbarLayout_animationMode, 0);
        if(typedArray0.hasValue(l.SnackbarLayout_shapeAppearance) || typedArray0.hasValue(l.SnackbarLayout_shapeAppearanceOverlay)) {
            this.c = p.builder(context1, attributeSet0, 0, 0).build();
        }
        this.e = typedArray0.getFloat(l.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
        this.setBackgroundTintList(d.getColorStateList(context1, typedArray0, l.SnackbarLayout_backgroundTint));
        this.setBackgroundTintMode(V.parseTintMode(typedArray0.getInt(l.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
        this.f = typedArray0.getFloat(l.SnackbarLayout_actionTextColorAlpha, 1.0f);
        this.g = typedArray0.getDimensionPixelSize(l.SnackbarLayout_android_maxWidth, -1);
        this.h = typedArray0.getDimensionPixelSize(l.SnackbarLayout_maxActionInlineWidth, -1);
        typedArray0.recycle();
        this.setOnTouchListener(u.m);
        this.setFocusable(true);
        if(this.getBackground() == null) {
            int v = b.layer(this, O4.b.colorSurface, O4.b.colorOnSurface, this.getBackgroundOverlayColorAlpha());
            p p0 = this.c;
            if(p0 == null) {
                float f = this.getResources().getDimension(O4.d.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable0 = new GradientDrawable();
                gradientDrawable0.setShape(0);
                gradientDrawable0.setCornerRadius(f);
                gradientDrawable0.setColor(v);
                j0 = gradientDrawable0;
            }
            else {
                j0 = new j(p0);
                j0.setFillColor(ColorStateList.valueOf(v));
            }
            if(this.i == null) {
                drawable0 = j0;
            }
            else {
                drawable0 = j0;
                c.setTintList(drawable0, this.i);
            }
            G0.setBackground(this, drawable0);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f;
    }

    public int getAnimationMode() {
        return this.d;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.e;
    }

    public int getMaxInlineActionWidth() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.g;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v v0 = this.b;
        if(v0 != null && Build.VERSION.SDK_INT >= 29) {
            WindowInsets windowInsets0 = v0.i.getRootWindowInsets();
            if(windowInsets0 != null) {
                v0.t = windowInsets0.getMandatorySystemGestureInsets().bottom;
                v0.e();
            }
        }
        G0.requestApplyInsets(this);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v v0 = this.b;
        if(v0 != null && v0.isShownOrQueued()) {
            m m0 = new m(v0);
            v.D.post(m0);
        }
    }

    @Override  // android.widget.FrameLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        v v4 = this.b;
        if(v4 != null && v4.v) {
            v4.d();
            v4.v = false;
        }
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = this.g;
        if(v2 > 0 && this.getMeasuredWidth() > v2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(v2, 0x40000000), v1);
        }
    }

    public void setAnimationMode(int v) {
        this.d = v;
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
        this.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        if(drawable0 != null && this.i != null) {
            drawable0 = c.wrap(drawable0.mutate());
            c.setTintList(drawable0, this.i);
            c.setTintMode(drawable0, this.j);
        }
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
        this.i = colorStateList0;
        if(this.getBackground() != null) {
            Drawable drawable0 = c.wrap(this.getBackground().mutate());
            c.setTintList(drawable0, colorStateList0);
            c.setTintMode(drawable0, this.j);
            if(drawable0 != this.getBackground()) {
                super.setBackgroundDrawable(drawable0);
            }
        }
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.j = porterDuff$Mode0;
        if(this.getBackground() != null) {
            Drawable drawable0 = c.wrap(this.getBackground().mutate());
            c.setTintMode(drawable0, porterDuff$Mode0);
            if(drawable0 != this.getBackground()) {
                super.setBackgroundDrawable(drawable0);
            }
        }
    }

    private void setBaseTransientBottomBar(v v0) {
        this.b = v0;
    }

    @Override  // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.setLayoutParams(viewGroup$LayoutParams0);
        if(!this.l && viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
            this.k = new Rect(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin, ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin, ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin, ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin);
            v v0 = this.b;
            if(v0 != null) {
                v0.e();
            }
        }
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.setOnTouchListener((view$OnClickListener0 == null ? u.m : null));
        super.setOnClickListener(view$OnClickListener0);
    }
}

