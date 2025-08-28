package com.google.android.material.chip;

import G0.r;
import O4.k;
import O4.l;
import P4.h;
import a5.b;
import a5.c;
import a5.d;
import a5.e;
import a5.f;
import a5.m;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.G0;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import com.google.android.material.internal.t;
import com.google.android.material.internal.u;
import m5.g;
import q5.F;
import q5.p;
import x5.a;

public class Chip extends AppCompatCheckBox implements e, u, F {
    public static final int[] A;
    public static final int[] B;
    public f f;
    public InsetDrawable g;
    public RippleDrawable h;
    public View.OnClickListener i;
    public CompoundButton.OnCheckedChangeListener j;
    public t k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public CharSequence s;
    public final d t;
    public boolean u;
    public final Rect v;
    public final RectF w;
    public final b x;
    public static final int y;
    public static final Rect z;

    static {
        Chip.y = k.Widget_MaterialComponents_Chip_Action;
        Chip.z = new Rect();
        Chip.A = new int[]{0x10100A1};
        Chip.B = new int[]{0x101009F};
    }

    public Chip(Context context0) {
        this(context0, null);
    }

    public Chip(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.chipStyle);
    }

    public Chip(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = Chip.y;
        super(a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        this.v = new Rect();
        this.w = new RectF();
        this.x = new b(this);
        Context context1 = this.getContext();
        if(attributeSet0 != null) {
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null || attributeSet0.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if(!attributeSet0.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet0.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet0.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet0.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if(attributeSet0.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 0x800013) != 0x800013) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        f f0 = f.createFromAttributes(context1, attributeSet0, v, v1);
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.Chip, v, v1, new int[0]);
        this.p = typedArray0.getBoolean(l.Chip_ensureMinTouchTargetSize, false);
        float f1 = (float)Math.ceil(V.dpToPx(this.getContext(), 0x30));
        this.r = (int)Math.ceil(typedArray0.getDimension(l.Chip_chipMinTouchTargetSize, f1));
        typedArray0.recycle();
        this.setChipDrawable(f0);
        f0.setElevation(G0.getElevation(this));
        TypedArray typedArray1 = K.obtainStyledAttributes(context1, attributeSet0, l.Chip, v, v1, new int[0]);
        boolean z = typedArray1.hasValue(l.Chip_shapeAppearance);
        typedArray1.recycle();
        this.t = new d(this, this);
        this.d();
        if(!z) {
            this.setOutlineProvider(new c(this));
        }
        this.setChecked(this.l);
        this.setText(f0.getText());
        this.setEllipsize(f0.getEllipsize());
        this.h();
        if(!this.f.F0) {
            this.setLines(1);
            this.setHorizontallyScrolling(true);
        }
        this.setGravity(0x800013);
        this.g();
        if(this.shouldEnsureMinTouchTargetSize()) {
            this.setMinHeight(this.r);
        }
        this.q = G0.getLayoutDirection(this);
        super.setOnCheckedChangeListener(new a5.a(this, 0));
    }

    public static RectF a(Chip chip0) {
        return chip0.getCloseIconTouchBounds();
    }

    public static Rect b(Chip chip0) {
        return chip0.getCloseIconTouchBoundsInt();
    }

    public final boolean c() {
        return this.f != null && this.f.getCloseIcon() != null;
    }

    public final void d() {
        if(this.c() && this.isCloseIconVisible() && this.i != null) {
            G0.setAccessibilityDelegate(this, this.t);
            this.u = true;
            return;
        }
        G0.setAccessibilityDelegate(this, null);
        this.u = false;
    }

    // 去混淆评级： 低(30)
    @Override  // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent0) {
        return this.u ? this.t.dispatchHoverEvent(motionEvent0) || super.dispatchHoverEvent(motionEvent0) : super.dispatchHoverEvent(motionEvent0);
    }

    @Override  // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(!this.u) {
            return super.dispatchKeyEvent(keyEvent0);
        }
        return !this.t.dispatchKeyEvent(keyEvent0) || this.t.getKeyboardFocusedVirtualViewId() == 0x80000000 ? super.dispatchKeyEvent(keyEvent0) : true;
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int v = 0;
        if(this.f != null && this.f.isCloseIconStateful()) {
            f f0 = this.f;
            int v1 = this.isEnabled();
            if(this.o) {
                ++v1;
            }
            if(this.n) {
                ++v1;
            }
            if(this.m) {
                ++v1;
            }
            if(this.isChecked()) {
                ++v1;
            }
            int[] arr_v = new int[v1];
            if(this.isEnabled()) {
                arr_v[0] = 0x101009E;
                v = 1;
            }
            if(this.o) {
                arr_v[v] = 0x101009C;
                ++v;
            }
            if(this.n) {
                arr_v[v] = 0x1010367;
                ++v;
            }
            if(this.m) {
                arr_v[v] = 0x10100A7;
                ++v;
            }
            if(this.isChecked()) {
                arr_v[v] = 0x10100A1;
            }
            v = f0.setCloseIconState(arr_v);
        }
        if(v != 0) {
            this.invalidate();
        }
    }

    public final void e() {
        if(n5.b.USE_FRAMEWORK_RIPPLE) {
            this.f();
            return;
        }
        this.f.setUseCompatRipple(true);
        G0.setBackground(this, this.getBackgroundDrawable());
        this.g();
        if(this.getBackgroundDrawable() == this.g && this.f.getCallback() == null) {
            this.f.setCallback(this.g);
        }
    }

    public boolean ensureAccessibleTouchTarget(int v) {
        this.r = v;
        int v1 = 0;
        if(!this.shouldEnsureMinTouchTargetSize()) {
            if(this.g != null) {
                this.g = null;
                this.setMinWidth(0);
                this.setMinHeight(((int)this.getChipMinHeight()));
                this.e();
                return false;
            }
            this.e();
            return false;
        }
        int v2 = Math.max(0, v - this.f.getIntrinsicHeight());
        int v3 = Math.max(0, v - this.f.getIntrinsicWidth());
        if(v3 <= 0 && v2 <= 0) {
            if(this.g != null) {
                this.g = null;
                this.setMinWidth(0);
                this.setMinHeight(((int)this.getChipMinHeight()));
                this.e();
                return false;
            }
            this.e();
            return false;
        }
        int v4 = v3 <= 0 ? 0 : v3 / 2;
        if(v2 > 0) {
            v1 = v2 / 2;
        }
        if(this.g != null) {
            Rect rect0 = new Rect();
            this.g.getPadding(rect0);
            if(rect0.top == v1 && rect0.bottom == v1 && rect0.left == v4 && rect0.right == v4) {
                this.e();
                return true;
            }
        }
        if(this.getMinHeight() != v) {
            this.setMinHeight(v);
        }
        if(this.getMinWidth() != v) {
            this.setMinWidth(v);
        }
        this.g = new InsetDrawable(this.f, v4, v1, v4, v1);
        this.e();
        return true;
    }

    public final void f() {
        this.h = new RippleDrawable(n5.b.sanitizeRippleDrawableColor(this.f.getRippleColor()), this.getBackgroundDrawable(), null);
        this.f.setUseCompatRipple(false);
        G0.setBackground(this, this.h);
        this.g();
    }

    public final void g() {
        if(!TextUtils.isEmpty(this.getText())) {
            f f0 = this.f;
            if(f0 != null) {
                int v = (int)(this.f.o() + (this.f.getTextEndPadding() + f0.getChipEndPadding()));
                float f1 = this.f.getChipStartPadding();
                float f2 = this.f.getTextStartPadding();
                int v1 = (int)(this.f.n() + (f2 + f1));
                if(this.g != null) {
                    Rect rect0 = new Rect();
                    this.g.getPadding(rect0);
                    v1 += rect0.left;
                    v += rect0.right;
                }
                G0.setPaddingRelative(this, v1, this.getPaddingTop(), v, this.getPaddingBottom());
            }
        }
    }

    @Override  // android.widget.CheckBox
    public CharSequence getAccessibilityClassName() {
        if(!TextUtils.isEmpty(this.s)) {
            return this.s;
        }
        if(this.isCheckable()) {
            ViewParent viewParent0 = this.getParent();
            return !(viewParent0 instanceof m) || !((m)viewParent0).isSingleSelection() ? "android.widget.Button" : "android.widget.RadioButton";
        }
        return this.isClickable() ? "android.widget.Button" : "android.view.View";
    }

    public Drawable getBackgroundDrawable() {
        Drawable drawable0 = this.g;
        return drawable0 == null ? this.f : drawable0;
    }

    public Drawable getCheckedIcon() {
        return this.f == null ? null : this.f.getCheckedIcon();
    }

    public ColorStateList getCheckedIconTint() {
        return this.f == null ? null : this.f.getCheckedIconTint();
    }

    public ColorStateList getChipBackgroundColor() {
        return this.f == null ? null : this.f.getChipBackgroundColor();
    }

    public float getChipCornerRadius() {
        return this.f == null ? 0.0f : Math.max(0.0f, this.f.getChipCornerRadius());
    }

    public Drawable getChipDrawable() {
        return this.f;
    }

    public float getChipEndPadding() {
        return this.f == null ? 0.0f : this.f.getChipEndPadding();
    }

    public Drawable getChipIcon() {
        return this.f == null ? null : this.f.getChipIcon();
    }

    public float getChipIconSize() {
        return this.f == null ? 0.0f : this.f.getChipIconSize();
    }

    public ColorStateList getChipIconTint() {
        return this.f == null ? null : this.f.getChipIconTint();
    }

    public float getChipMinHeight() {
        return this.f == null ? 0.0f : this.f.getChipMinHeight();
    }

    public float getChipStartPadding() {
        return this.f == null ? 0.0f : this.f.getChipStartPadding();
    }

    public ColorStateList getChipStrokeColor() {
        return this.f == null ? null : this.f.getChipStrokeColor();
    }

    public float getChipStrokeWidth() {
        return this.f == null ? 0.0f : this.f.getChipStrokeWidth();
    }

    @Deprecated
    public CharSequence getChipText() {
        return this.getText();
    }

    public Drawable getCloseIcon() {
        return this.f == null ? null : this.f.getCloseIcon();
    }

    public CharSequence getCloseIconContentDescription() {
        return this.f == null ? null : this.f.getCloseIconContentDescription();
    }

    public float getCloseIconEndPadding() {
        return this.f == null ? 0.0f : this.f.getCloseIconEndPadding();
    }

    public float getCloseIconSize() {
        return this.f == null ? 0.0f : this.f.getCloseIconSize();
    }

    public float getCloseIconStartPadding() {
        return this.f == null ? 0.0f : this.f.getCloseIconStartPadding();
    }

    public ColorStateList getCloseIconTint() {
        return this.f == null ? null : this.f.getCloseIconTint();
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF0 = this.w;
        rectF0.setEmpty();
        if(this.c() && this.i != null) {
            this.f.getCloseIconTouchBounds(rectF0);
        }
        return rectF0;
    }

    private Rect getCloseIconTouchBoundsInt() {
        RectF rectF0 = this.getCloseIconTouchBounds();
        this.v.set(((int)rectF0.left), ((int)rectF0.top), ((int)rectF0.right), ((int)rectF0.bottom));
        return this.v;
    }

    @Override  // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        return this.f == null ? null : this.f.getEllipsize();
    }

    @Override  // android.widget.TextView
    public void getFocusedRect(Rect rect0) {
        if(this.u && (this.t.getKeyboardFocusedVirtualViewId() == 1 || this.t.getAccessibilityFocusedVirtualViewId() == 1)) {
            rect0.set(this.getCloseIconTouchBoundsInt());
            return;
        }
        super.getFocusedRect(rect0);
    }

    public h getHideMotionSpec() {
        return this.f == null ? null : this.f.getHideMotionSpec();
    }

    public float getIconEndPadding() {
        return this.f == null ? 0.0f : this.f.getIconEndPadding();
    }

    public float getIconStartPadding() {
        return this.f == null ? 0.0f : this.f.getIconStartPadding();
    }

    public ColorStateList getRippleColor() {
        return this.f == null ? null : this.f.getRippleColor();
    }

    @Override  // q5.F
    public p getShapeAppearanceModel() {
        return this.f.getShapeAppearanceModel();
    }

    public h getShowMotionSpec() {
        return this.f == null ? null : this.f.getShowMotionSpec();
    }

    private g getTextAppearance() {
        return this.f == null ? null : this.f.getTextAppearance();
    }

    public float getTextEndPadding() {
        return this.f == null ? 0.0f : this.f.getTextEndPadding();
    }

    public float getTextStartPadding() {
        return this.f == null ? 0.0f : this.f.getTextStartPadding();
    }

    public final void h() {
        TextPaint textPaint0 = this.getPaint();
        f f0 = this.f;
        if(f0 != null) {
            textPaint0.drawableState = f0.getState();
        }
        g g0 = this.getTextAppearance();
        if(g0 != null) {
            g0.updateDrawState(this.getContext(), textPaint0, this.x);
        }
    }

    public boolean isCheckable() {
        return this.f != null && this.f.isCheckable();
    }

    @Deprecated
    public boolean isCheckedIconEnabled() {
        return this.isCheckedIconVisible();
    }

    public boolean isCheckedIconVisible() {
        return this.f != null && this.f.isCheckedIconVisible();
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return this.isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        return this.f != null && this.f.isChipIconVisible();
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return this.isCloseIconVisible();
    }

    public boolean isCloseIconVisible() {
        return this.f != null && this.f.isCloseIconVisible();
    }

    @Override  // android.widget.TextView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this, this.f);
    }

    @Override  // a5.e
    public void onChipDrawableSizeChange() {
        this.ensureAccessibleTouchTarget(this.r);
        this.requestLayout();
        this.invalidateOutline();
    }

    @Override  // android.widget.CompoundButton
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 2);
        if(this.isChecked()) {
            View.mergeDrawableStates(arr_v, Chip.A);
        }
        if(this.isCheckable()) {
            View.mergeDrawableStates(arr_v, Chip.B);
        }
        return arr_v;
    }

    @Override  // android.widget.TextView
    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        super.onFocusChanged(z, v, rect0);
        if(this.u) {
            this.t.onFocusChanged(z, v, rect0);
        }
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getActionMasked()) {
            case 7: {
                this.setCloseIconHovered(this.getCloseIconTouchBounds().contains(motionEvent0.getX(), motionEvent0.getY()));
                return super.onHoverEvent(motionEvent0);
            }
            case 10: {
                this.setCloseIconHovered(false);
                return super.onHoverEvent(motionEvent0);
            }
            default: {
                return super.onHoverEvent(motionEvent0);
            }
        }
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName(this.getAccessibilityClassName());
        accessibilityNodeInfo0.setCheckable(this.isCheckable());
        accessibilityNodeInfo0.setClickable(this.isClickable());
        if(this.getParent() instanceof m) {
            m m0 = (m)this.getParent();
            G0.u u0 = G0.u.wrap(accessibilityNodeInfo0);
            int v = -1;
            if(m0.isSingleLine()) {
                int v2 = 0;
                for(int v1 = 0; v1 < m0.getChildCount(); ++v1) {
                    View view0 = m0.getChildAt(v1);
                    if(view0 instanceof Chip && m0.getChildAt(v1).getVisibility() == 0) {
                        if(((Chip)view0) == this) {
                            v = v2;
                            break;
                        }
                        ++v2;
                    }
                }
            }
            u0.setCollectionItemInfo(r.obtain(m0.getRowIndex(this), 1, v, 1, false, this.isChecked()));
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.Button
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent0, int v) {
        return !this.getCloseIconTouchBounds().contains(motionEvent0.getX(), motionEvent0.getY()) || !this.isEnabled() ? super.onResolvePointerIcon(motionEvent0, v) : PointerIcon.getSystemIcon(this.getContext(), 1002);
    }

    @Override  // android.widget.TextView
    @TargetApi(17)
    public void onRtlPropertiesChanged(int v) {
        super.onRtlPropertiesChanged(v);
        if(this.q != v) {
            this.q = v;
            this.g();
        }
    }

    @Override  // android.widget.TextView
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z1;
        int v = motionEvent0.getActionMasked();
        boolean z = this.getCloseIconTouchBounds().contains(motionEvent0.getX(), motionEvent0.getY());
        switch(v) {
            case 0: {
                if(!z) {
                    return super.onTouchEvent(motionEvent0);
                }
                this.setCloseIconPressed(true);
                return true;
            }
            case 1: {
                if(this.m) {
                    this.performCloseIconClick();
                    z1 = true;
                }
                else {
                    z1 = false;
                }
                break;
            }
            case 2: {
                if(this.m) {
                    if(!z) {
                        this.setCloseIconPressed(false);
                    }
                    return true;
                }
                return super.onTouchEvent(motionEvent0);
            }
            case 3: {
                z1 = false;
                break;
            }
            default: {
                return super.onTouchEvent(motionEvent0);
            }
        }
        this.setCloseIconPressed(false);
        return z1 || super.onTouchEvent(motionEvent0);
    }

    public boolean performCloseIconClick() {
        boolean z = false;
        this.playSoundEffect(0);
        View.OnClickListener view$OnClickListener0 = this.i;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(this);
            z = true;
        }
        if(this.u) {
            this.t.sendEventForVirtualView(1, 1);
        }
        return z;
    }

    public void setAccessibilityClassName(CharSequence charSequence0) {
        this.s = charSequence0;
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
        if(drawable0 != this.getBackgroundDrawable() && drawable0 != this.h) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            return;
        }
        super.setBackground(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setBackgroundDrawable(Drawable drawable0) {
        if(drawable0 != this.getBackgroundDrawable() && drawable0 != this.h) {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
            return;
        }
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setBackgroundResource(int v) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckable(z);
        }
    }

    public void setCheckableResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckableResource(v);
        }
    }

    @Override  // android.widget.Checkable, android.widget.CompoundButton
    public void setChecked(boolean z) {
        f f0 = this.f;
        if(f0 == null) {
            this.l = z;
            return;
        }
        if(f0.isCheckable()) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIcon(drawable0);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        this.setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int v) {
        this.setCheckedIconVisible(v);
    }

    public void setCheckedIconResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIconResource(v);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIconTint(colorStateList0);
        }
    }

    public void setCheckedIconTintResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIconTintResource(v);
        }
    }

    public void setCheckedIconVisible(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIconVisible(v);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCheckedIconVisible(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipBackgroundColor(colorStateList0);
        }
    }

    public void setChipBackgroundColorResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipBackgroundColorResource(v);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipCornerRadius(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipCornerRadiusResource(v);
        }
    }

    public void setChipDrawable(f f0) {
        f f1 = this.f;
        if(f1 != f0) {
            if(f1 != null) {
                f1.setDelegate(null);
            }
            this.f = f0;
            f0.F0 = false;
            f0.setDelegate(this);
            this.ensureAccessibleTouchTarget(this.r);
        }
    }

    public void setChipEndPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipEndPadding(f);
        }
    }

    public void setChipEndPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipEndPaddingResource(v);
        }
    }

    public void setChipIcon(Drawable drawable0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIcon(drawable0);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        this.setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int v) {
        this.setChipIconVisible(v);
    }

    public void setChipIconResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconResource(v);
        }
    }

    public void setChipIconSize(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipIconSize(f);
        }
    }

    public void setChipIconSizeResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconSizeResource(v);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconTint(colorStateList0);
        }
    }

    public void setChipIconTintResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconTintResource(v);
        }
    }

    public void setChipIconVisible(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconVisible(v);
        }
    }

    public void setChipIconVisible(boolean z) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipIconVisible(z);
        }
    }

    public void setChipMinHeight(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipMinHeight(f);
        }
    }

    public void setChipMinHeightResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipMinHeightResource(v);
        }
    }

    public void setChipStartPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipStartPadding(f);
        }
    }

    public void setChipStartPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipStartPaddingResource(v);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipStrokeColor(colorStateList0);
        }
    }

    public void setChipStrokeColorResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipStrokeColorResource(v);
        }
    }

    public void setChipStrokeWidth(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setChipStrokeWidth(f);
        }
    }

    public void setChipStrokeWidthResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setChipStrokeWidthResource(v);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence0) {
        this.setText(charSequence0);
    }

    @Deprecated
    public void setChipTextResource(int v) {
        this.setText(this.getResources().getString(v));
    }

    public void setCloseIcon(Drawable drawable0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIcon(drawable0);
        }
        this.d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconContentDescription(charSequence0);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        this.setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int v) {
        this.setCloseIconVisible(v);
    }

    public void setCloseIconEndPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setCloseIconEndPadding(f);
        }
    }

    public void setCloseIconEndPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconEndPaddingResource(v);
        }
    }

    private void setCloseIconHovered(boolean z) {
        if(this.n != z) {
            this.n = z;
            this.refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if(this.m != z) {
            this.m = z;
            this.refreshDrawableState();
        }
    }

    public void setCloseIconResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconResource(v);
        }
        this.d();
    }

    public void setCloseIconSize(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setCloseIconSize(f);
        }
    }

    public void setCloseIconSizeResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconSizeResource(v);
        }
    }

    public void setCloseIconStartPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setCloseIconStartPadding(f);
        }
    }

    public void setCloseIconStartPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconStartPaddingResource(v);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconTint(colorStateList0);
        }
    }

    public void setCloseIconTintResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconTintResource(v);
        }
    }

    public void setCloseIconVisible(int v) {
        this.setCloseIconVisible(this.getResources().getBoolean(v));
    }

    public void setCloseIconVisible(boolean z) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setCloseIconVisible(z);
        }
        this.d();
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        if(drawable0 != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if(drawable2 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(null, drawable1, null, drawable3);
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setCompoundDrawablesRelative(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        if(drawable0 != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if(drawable2 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(null, drawable1, null, drawable3);
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int v, int v1, int v2, int v3) {
        if(v != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if(v2 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(0, v1, 0, v3);
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        if(drawable0 != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if(drawable2 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(null, drawable1, null, drawable3);
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int v, int v1, int v2, int v3) {
        if(v != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if(v2 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(0, v1, 0, v3);
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        if(drawable0 != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if(drawable2 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(null, drawable1, null, drawable3);
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        f f1 = this.f;
        if(f1 != null) {
            f1.setElevation(f);
        }
    }

    @Override  // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt textUtils$TruncateAt0) {
        if(this.f == null) {
            return;
        }
        if(textUtils$TruncateAt0 == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(textUtils$TruncateAt0);
        f f0 = this.f;
        if(f0 != null) {
            f0.setEllipsize(textUtils$TruncateAt0);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.p = z;
        this.ensureAccessibleTouchTarget(this.r);
    }

    @Override  // android.widget.TextView
    public void setGravity(int v) {
        if(v != 0x800013) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
            return;
        }
        super.setGravity(0x800013);
    }

    public void setHideMotionSpec(h h0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setHideMotionSpec(h0);
        }
    }

    public void setHideMotionSpecResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setHideMotionSpecResource(v);
        }
    }

    public void setIconEndPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setIconEndPadding(f);
        }
    }

    public void setIconEndPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setIconEndPaddingResource(v);
        }
    }

    public void setIconStartPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setIconStartPadding(f);
        }
    }

    public void setIconStartPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setIconStartPaddingResource(v);
        }
    }

    @Override  // com.google.android.material.internal.u
    public void setInternalOnCheckedChangeListener(t t0) {
        this.k = t0;
    }

    @Override  // android.view.View
    public void setLayoutDirection(int v) {
        if(this.f == null) {
            return;
        }
        super.setLayoutDirection(v);
    }

    @Override  // android.widget.TextView
    public void setLines(int v) {
        if(v > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(v);
    }

    @Override  // android.widget.TextView
    public void setMaxLines(int v) {
        if(v > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(v);
    }

    @Override  // android.widget.TextView
    public void setMaxWidth(int v) {
        super.setMaxWidth(v);
        f f0 = this.f;
        if(f0 != null) {
            f0.setMaxWidth(v);
        }
    }

    @Override  // android.widget.TextView
    public void setMinLines(int v) {
        if(v > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(v);
    }

    @Override  // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        this.j = compoundButton$OnCheckedChangeListener0;
    }

    public void setOnCloseIconClickListener(View.OnClickListener view$OnClickListener0) {
        this.i = view$OnClickListener0;
        this.d();
    }

    public void setRippleColor(ColorStateList colorStateList0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setRippleColor(colorStateList0);
        }
        if(!this.f.getUseCompatRipple()) {
            this.f();
        }
    }

    public void setRippleColorResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setRippleColorResource(v);
            if(!this.f.getUseCompatRipple()) {
                this.f();
            }
        }
    }

    @Override  // q5.F
    public void setShapeAppearanceModel(p p0) {
        this.f.setShapeAppearanceModel(p0);
    }

    public void setShowMotionSpec(h h0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setShowMotionSpec(h0);
        }
    }

    public void setShowMotionSpecResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setShowMotionSpecResource(v);
        }
    }

    @Override  // android.widget.TextView
    public void setSingleLine(boolean z) {
        if(!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(true);
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
        f f0 = this.f;
        if(f0 == null) {
            return;
        }
        if(charSequence0 == null) {
            charSequence0 = "";
        }
        super.setText((f0.F0 ? null : charSequence0), textView$BufferType0);
        f f1 = this.f;
        if(f1 != null) {
            f1.setText(charSequence0);
        }
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(int v) {
        super.setTextAppearance(v);
        f f0 = this.f;
        if(f0 != null) {
            f0.setTextAppearanceResource(v);
        }
        this.h();
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
        super.setTextAppearance(context0, v);
        f f0 = this.f;
        if(f0 != null) {
            f0.setTextAppearanceResource(v);
        }
        this.h();
    }

    public void setTextAppearance(g g0) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setTextAppearance(g0);
        }
        this.h();
    }

    public void setTextAppearanceResource(int v) {
        this.setTextAppearance(this.getContext(), v);
    }

    public void setTextEndPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setTextEndPadding(f);
        }
    }

    public void setTextEndPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setTextEndPaddingResource(v);
        }
    }

    @Override  // android.widget.TextView
    public void setTextSize(int v, float f) {
        super.setTextSize(v, f);
        f f1 = this.f;
        if(f1 != null) {
            f1.setTextSize(TypedValue.applyDimension(v, f, this.getResources().getDisplayMetrics()));
        }
        this.h();
    }

    public void setTextStartPadding(float f) {
        f f1 = this.f;
        if(f1 != null) {
            f1.setTextStartPadding(f);
        }
    }

    public void setTextStartPaddingResource(int v) {
        f f0 = this.f;
        if(f0 != null) {
            f0.setTextStartPaddingResource(v);
        }
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return this.p;
    }
}

