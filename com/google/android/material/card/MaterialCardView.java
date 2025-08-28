package com.google.android.material.card;

import O4.b;
import O4.k;
import O4.l;
import X4.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.K;
import q5.F;
import q5.j;
import q5.p;
import x5.a;
import y0.c;

public class MaterialCardView extends CardView implements Checkable, F {
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_END = 0x800055;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_START = 0x800053;
    public static final int CHECKED_ICON_GRAVITY_TOP_END = 0x800035;
    public static final int CHECKED_ICON_GRAVITY_TOP_START = 0x800033;
    public final d k;
    public final boolean l;
    public boolean m;
    public boolean n;
    public static final int[] o;
    public static final int[] p;
    public static final int[] q;
    public static final int r;

    static {
        MaterialCardView.o = new int[]{0x101009F};
        MaterialCardView.p = new int[]{0x10100A0};
        MaterialCardView.q = new int[]{b.state_dragged};
        MaterialCardView.r = k.Widget_MaterialComponents_CardView;
    }

    public MaterialCardView(Context context0) {
        this(context0, null);
    }

    public MaterialCardView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.materialCardViewStyle);
    }

    public MaterialCardView(Context context0, AttributeSet attributeSet0, int v) {
        super(a.wrap(context0, attributeSet0, v, MaterialCardView.r), attributeSet0, v);
        this.m = false;
        this.n = false;
        this.l = true;
        TypedArray typedArray0 = K.obtainStyledAttributes(this.getContext(), attributeSet0, l.MaterialCardView, v, MaterialCardView.r, new int[0]);
        d d0 = new d(this, attributeSet0, v, MaterialCardView.r);
        this.k = d0;
        ColorStateList colorStateList0 = super.getCardBackgroundColor();
        j j0 = d0.c;
        j0.setFillColor(colorStateList0);
        int v1 = super.getContentPaddingLeft();
        int v2 = super.getContentPaddingTop();
        int v3 = super.getContentPaddingRight();
        int v4 = super.getContentPaddingBottom();
        d0.b.set(v1, v2, v3, v4);
        d0.k();
        MaterialCardView materialCardView0 = d0.a;
        ColorStateList colorStateList1 = m5.d.getColorStateList(materialCardView0.getContext(), typedArray0, l.MaterialCardView_strokeColor);
        d0.n = colorStateList1;
        if(colorStateList1 == null) {
            d0.n = ColorStateList.valueOf(-1);
        }
        d0.h = typedArray0.getDimensionPixelSize(l.MaterialCardView_strokeWidth, 0);
        boolean z = typedArray0.getBoolean(l.MaterialCardView_android_checkable, false);
        d0.t = z;
        materialCardView0.setLongClickable(z);
        d0.l = m5.d.getColorStateList(materialCardView0.getContext(), typedArray0, l.MaterialCardView_checkedIconTint);
        d0.f(m5.d.getDrawable(materialCardView0.getContext(), typedArray0, l.MaterialCardView_checkedIcon));
        d0.f = typedArray0.getDimensionPixelSize(l.MaterialCardView_checkedIconSize, 0);
        d0.e = typedArray0.getDimensionPixelSize(l.MaterialCardView_checkedIconMargin, 0);
        d0.g = typedArray0.getInteger(l.MaterialCardView_checkedIconGravity, 0x800035);
        ColorStateList colorStateList2 = m5.d.getColorStateList(materialCardView0.getContext(), typedArray0, l.MaterialCardView_rippleColor);
        d0.k = colorStateList2;
        if(colorStateList2 == null) {
            d0.k = ColorStateList.valueOf(d5.b.getColor(materialCardView0, b.colorControlHighlight));
        }
        ColorStateList colorStateList3 = m5.d.getColorStateList(materialCardView0.getContext(), typedArray0, l.MaterialCardView_cardForegroundColor);
        j j1 = d0.d;
        if(colorStateList3 == null) {
            colorStateList3 = ColorStateList.valueOf(0);
        }
        j1.setFillColor(colorStateList3);
        if(n5.b.USE_FRAMEWORK_RIPPLE) {
            Drawable drawable0 = d0.o;
            if(drawable0 != null) {
                ((RippleDrawable)drawable0).setColor(d0.k);
                goto label_47;
            }
            goto label_44;
        }
        else {
        label_44:
            j j2 = d0.q;
            if(j2 != null) {
                j2.setFillColor(d0.k);
            }
        }
    label_47:
        j0.setElevation(materialCardView0.getCardElevation());
        j1.setStroke(((float)d0.h), d0.n);
        materialCardView0.setBackgroundInternal(d0.d(j0));
        if(d0.i()) {
            j1 = d0.c();
        }
        d0.i = j1;
        materialCardView0.setForeground(d0.d(j1));
        typedArray0.recycle();
    }

    public final void d() {
        d d0 = this.k;
        Drawable drawable0 = d0.o;
        if(drawable0 != null) {
            Rect rect0 = drawable0.getBounds();
            int v = rect0.bottom;
            d0.o.setBounds(rect0.left, rect0.top, rect0.right, v - 1);
            d0.o.setBounds(rect0.left, rect0.top, rect0.right, v);
        }
    }

    public final void e(int v, int v1, int v2, int v3) {
        super.setContentPadding(v, v1, v2, v3);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF0 = new RectF();
        rectF0.set(this.k.c.getBounds());
        return rectF0;
    }

    @Override  // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.k.c.getFillColor();
    }

    public ColorStateList getCardForegroundColor() {
        return this.k.d.getFillColor();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.k.j;
    }

    public int getCheckedIconGravity() {
        return this.k.g;
    }

    public int getCheckedIconMargin() {
        return this.k.e;
    }

    public int getCheckedIconSize() {
        return this.k.f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.k.l;
    }

    @Override  // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.k.b.bottom;
    }

    @Override  // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.k.b.left;
    }

    @Override  // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.k.b.right;
    }

    @Override  // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.k.b.top;
    }

    public float getProgress() {
        return this.k.c.getInterpolation();
    }

    @Override  // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.k.c.getTopLeftCornerResolvedSize();
    }

    public ColorStateList getRippleColor() {
        return this.k.k;
    }

    @Override  // q5.F
    public p getShapeAppearanceModel() {
        return this.k.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList0 = this.k.n;
        return colorStateList0 == null ? -1 : colorStateList0.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.k.n;
    }

    public int getStrokeWidth() {
        return this.k.h;
    }

    public boolean isCheckable() {
        return this.k != null && this.k.t;
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
        return this.m;
    }

    public boolean isDragged() {
        return this.n;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k.j();
        q5.k.setParentAbsoluteElevation(this, this.k.c);
    }

    @Override  // android.view.ViewGroup
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 3);
        if(this.isCheckable()) {
            View.mergeDrawableStates(arr_v, MaterialCardView.o);
        }
        if(this.isChecked()) {
            View.mergeDrawableStates(arr_v, MaterialCardView.p);
        }
        if(this.isDragged()) {
            View.mergeDrawableStates(arr_v, MaterialCardView.q);
        }
        return arr_v;
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent0.setChecked(this.isChecked());
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo0.setCheckable(this.isCheckable());
        accessibilityNodeInfo0.setClickable(this.isClickable());
        accessibilityNodeInfo0.setChecked(this.isChecked());
    }

    @Override  // androidx.cardview.widget.CardView
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = this.getMeasuredWidth();
        int v3 = this.getMeasuredHeight();
        this.k.e(v2, v3);
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
        this.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        if(this.l) {
            d d0 = this.k;
            if(!d0.s) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                d0.s = true;
            }
            super.setBackgroundDrawable(drawable0);
        }
    }

    public void setBackgroundInternal(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int v) {
        ColorStateList colorStateList0 = ColorStateList.valueOf(v);
        this.k.c.setFillColor(colorStateList0);
    }

    @Override  // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList0) {
        this.k.c.setFillColor(colorStateList0);
    }

    @Override  // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        float f1 = this.k.a.getCardElevation();
        this.k.c.setElevation(f1);
    }

    public void setCardForegroundColor(ColorStateList colorStateList0) {
        j j0 = this.k.d;
        if(colorStateList0 == null) {
            colorStateList0 = ColorStateList.valueOf(0);
        }
        j0.setFillColor(colorStateList0);
    }

    public void setCheckable(boolean z) {
        this.k.t = z;
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        if(this.m != z) {
            this.toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable0) {
        this.k.f(drawable0);
    }

    public void setCheckedIconGravity(int v) {
        d d0 = this.k;
        if(d0.g != v) {
            d0.g = v;
            d0.e(d0.a.getMeasuredWidth(), d0.a.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int v) {
        this.k.e = v;
    }

    public void setCheckedIconMarginResource(int v) {
        if(v != -1) {
            this.k.e = this.getResources().getDimensionPixelSize(v);
        }
    }

    public void setCheckedIconResource(int v) {
        Drawable drawable0 = m.a.getDrawable(this.getContext(), v);
        this.k.f(drawable0);
    }

    public void setCheckedIconSize(int v) {
        this.k.f = v;
    }

    public void setCheckedIconSizeResource(int v) {
        if(v != 0) {
            this.k.f = this.getResources().getDimensionPixelSize(v);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList0) {
        this.k.l = colorStateList0;
        Drawable drawable0 = this.k.j;
        if(drawable0 != null) {
            c.setTintList(drawable0, colorStateList0);
        }
    }

    @Override  // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        d d0 = this.k;
        if(d0 != null) {
            d0.j();
        }
    }

    @Override  // androidx.cardview.widget.CardView
    public void setContentPadding(int v, int v1, int v2, int v3) {
        this.k.b.set(v, v1, v2, v3);
        this.k.k();
    }

    public void setDragged(boolean z) {
        if(this.n != z) {
            this.n = z;
            this.refreshDrawableState();
            this.d();
            this.invalidate();
        }
    }

    @Override  // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.k.l();
    }

    public void setOnCheckedChangeListener(X4.a a0) {
    }

    @Override  // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.k.l();
        this.k.k();
    }

    public void setProgress(float f) {
        d d0 = this.k;
        d0.c.setInterpolation(f);
        j j0 = d0.d;
        if(j0 != null) {
            j0.setInterpolation(f);
        }
        j j1 = d0.r;
        if(j1 != null) {
            j1.setInterpolation(f);
        }
    }

    @Override  // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        d d0 = this.k;
        d0.g(d0.m.withCornerSize(f));
        d0.i.invalidateSelf();
        if(d0.h() || d0.a.getPreventCornerOverlap() && !d0.c.isRoundRect()) {
            d0.k();
        }
        if(d0.h()) {
            d0.l();
        }
    }

    public void setRippleColor(ColorStateList colorStateList0) {
        d d0 = this.k;
        d0.k = colorStateList0;
        if(n5.b.USE_FRAMEWORK_RIPPLE) {
            Drawable drawable0 = d0.o;
            if(drawable0 != null) {
                ((RippleDrawable)drawable0).setColor(colorStateList0);
                return;
            }
        }
        j j0 = d0.q;
        if(j0 != null) {
            j0.setFillColor(colorStateList0);
        }
    }

    public void setRippleColorResource(int v) {
        ColorStateList colorStateList0 = m.a.getColorStateList(this.getContext(), v);
        d d0 = this.k;
        d0.k = colorStateList0;
        if(n5.b.USE_FRAMEWORK_RIPPLE) {
            Drawable drawable0 = d0.o;
            if(drawable0 != null) {
                ((RippleDrawable)drawable0).setColor(colorStateList0);
                return;
            }
        }
        j j0 = d0.q;
        if(j0 != null) {
            j0.setFillColor(colorStateList0);
        }
    }

    @Override  // q5.F
    public void setShapeAppearanceModel(p p0) {
        this.setClipToOutline(p0.isRoundRect(this.getBoundsAsRectF()));
        this.k.g(p0);
    }

    public void setStrokeColor(int v) {
        this.setStrokeColor(ColorStateList.valueOf(v));
    }

    public void setStrokeColor(ColorStateList colorStateList0) {
        d d0 = this.k;
        if(d0.n != colorStateList0) {
            d0.n = colorStateList0;
            d0.d.setStroke(((float)d0.h), colorStateList0);
        }
        this.invalidate();
    }

    public void setStrokeWidth(int v) {
        d d0 = this.k;
        if(v != d0.h) {
            d0.h = v;
            d0.d.setStroke(((float)v), d0.n);
        }
        this.invalidate();
    }

    @Override  // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.k.l();
        this.k.k();
    }

    @Override  // android.widget.Checkable
    public void toggle() {
        if(this.isCheckable() && this.isEnabled()) {
            this.m = !this.m;
            this.refreshDrawableState();
            this.d();
            this.k.setChecked(this.m, true);
        }
    }
}

