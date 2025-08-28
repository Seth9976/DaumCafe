package com.google.android.material.button;

import O4.k;
import O4.l;
import V4.b;
import V4.c;
import V4.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.Layout.Alignment;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.G0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m5.d;
import q5.F;
import q5.p;

public class MaterialButton extends AppCompatButton implements Checkable, F {
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public boolean c;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            if(classLoader0 == null) {
                this.getClass().getClassLoader();
            }
            this.c = parcel0.readInt() == 1;
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(((int)this.c));
        }
    }

    public static final int ICON_GRAVITY_END = 3;
    public static final int ICON_GRAVITY_START = 1;
    public static final int ICON_GRAVITY_TEXT_END = 4;
    public static final int ICON_GRAVITY_TEXT_START = 2;
    public static final int ICON_GRAVITY_TEXT_TOP = 0x20;
    public static final int ICON_GRAVITY_TOP = 16;
    public final c e;
    public final LinkedHashSet f;
    public b g;
    public PorterDuff.Mode h;
    public ColorStateList i;
    public Drawable j;
    public String k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean q;
    public int r;
    public static final int[] s;
    public static final int[] t;
    public static final int u;

    static {
        MaterialButton.s = new int[]{0x101009F};
        MaterialButton.t = new int[]{0x10100A0};
        MaterialButton.u = k.Widget_MaterialComponents_Button;
    }

    public MaterialButton(Context context0) {
        this(context0, null);
    }

    public MaterialButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.materialButtonStyle);
    }

    public MaterialButton(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, MaterialButton.u), attributeSet0, v);
        this.f = new LinkedHashSet();
        boolean z = false;
        this.p = false;
        this.q = false;
        Context context1 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.MaterialButton, v, MaterialButton.u, new int[0]);
        this.o = typedArray0.getDimensionPixelSize(l.MaterialButton_iconPadding, 0);
        int v1 = typedArray0.getInt(l.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode porterDuff$Mode0 = PorterDuff.Mode.SRC_IN;
        this.h = V.parseTintMode(v1, porterDuff$Mode0);
        this.i = d.getColorStateList(this.getContext(), typedArray0, l.MaterialButton_iconTint);
        this.j = d.getDrawable(this.getContext(), typedArray0, l.MaterialButton_icon);
        this.r = typedArray0.getInteger(l.MaterialButton_iconGravity, 1);
        this.l = typedArray0.getDimensionPixelSize(l.MaterialButton_iconSize, 0);
        c c0 = new c(this, p.builder(context1, attributeSet0, v, MaterialButton.u).build());
        this.e = c0;
        c0.c = typedArray0.getDimensionPixelOffset(l.MaterialButton_android_insetLeft, 0);
        c0.d = typedArray0.getDimensionPixelOffset(l.MaterialButton_android_insetRight, 0);
        c0.e = typedArray0.getDimensionPixelOffset(l.MaterialButton_android_insetTop, 0);
        c0.f = typedArray0.getDimensionPixelOffset(l.MaterialButton_android_insetBottom, 0);
        if(typedArray0.hasValue(l.MaterialButton_cornerRadius)) {
            int v2 = typedArray0.getDimensionPixelSize(l.MaterialButton_cornerRadius, -1);
            c0.g = v2;
            c0.b(c0.b.withCornerSize(((float)v2)));
            c0.p = true;
        }
        c0.h = typedArray0.getDimensionPixelSize(l.MaterialButton_strokeWidth, 0);
        c0.i = V.parseTintMode(typedArray0.getInt(l.MaterialButton_backgroundTintMode, -1), porterDuff$Mode0);
        c0.j = d.getColorStateList(this.getContext(), typedArray0, l.MaterialButton_backgroundTint);
        c0.k = d.getColorStateList(this.getContext(), typedArray0, l.MaterialButton_strokeColor);
        c0.l = d.getColorStateList(this.getContext(), typedArray0, l.MaterialButton_rippleColor);
        c0.q = typedArray0.getBoolean(l.MaterialButton_android_checkable, false);
        c0.t = typedArray0.getDimensionPixelSize(l.MaterialButton_elevation, 0);
        c0.r = typedArray0.getBoolean(l.MaterialButton_toggleCheckedStateOnClick, true);
        int v3 = G0.getPaddingStart(this);
        int v4 = this.getPaddingTop();
        int v5 = G0.getPaddingEnd(this);
        int v6 = this.getPaddingBottom();
        if(typedArray0.hasValue(l.MaterialButton_android_background)) {
            c0.o = true;
            this.setSupportBackgroundTintList(c0.j);
            this.setSupportBackgroundTintMode(c0.i);
        }
        else {
            c0.d();
        }
        G0.setPaddingRelative(this, v3 + c0.c, v4 + c0.e, v5 + c0.d, v6 + c0.f);
        typedArray0.recycle();
        this.setCompoundDrawablePadding(this.o);
        if(this.j != null) {
            z = true;
        }
        this.c(z);
    }

    public final boolean a() {
        return this.e != null && !this.e.o;
    }

    public void addOnCheckedChangeListener(V4.a a0) {
        this.f.add(a0);
    }

    public final void b() {
        int v = this.r;
        if(v == 1 || v == 2) {
            androidx.core.widget.K.setCompoundDrawablesRelative(this, this.j, null, null, null);
            return;
        }
        switch(v) {
            case 3: 
            case 4: {
                androidx.core.widget.K.setCompoundDrawablesRelative(this, null, null, this.j, null);
                return;
            }
            case 16: 
            case 0x20: {
                androidx.core.widget.K.setCompoundDrawablesRelative(this, null, this.j, null, null);
            }
        }
    }

    public final void c(boolean z) {
        Drawable drawable0 = this.j;
        if(drawable0 != null) {
            Drawable drawable1 = drawable0.mutate();
            this.j = drawable1;
            y0.c.setTintList(drawable1, this.i);
            PorterDuff.Mode porterDuff$Mode0 = this.h;
            if(porterDuff$Mode0 != null) {
                y0.c.setTintMode(this.j, porterDuff$Mode0);
            }
            int v = this.l == 0 ? this.j.getIntrinsicWidth() : this.l;
            int v1 = this.l == 0 ? this.j.getIntrinsicHeight() : this.l;
            this.j.setBounds(this.m, this.n, v + this.m, v1 + this.n);
            this.j.setVisible(true, z);
        }
        if(z) {
            this.b();
            return;
        }
        Drawable[] arr_drawable = androidx.core.widget.K.getCompoundDrawablesRelative(this);
        if((this.r == 1 || this.r == 2) && arr_drawable[0] != this.j || (this.r == 3 || this.r == 4) && arr_drawable[2] != this.j || (this.r == 16 || this.r == 0x20) && arr_drawable[1] != this.j) {
            this.b();
        }
    }

    public void clearOnCheckedChangeListeners() {
        this.f.clear();
    }

    public final void d(int v, int v1) {
        if(this.j != null && this.getLayout() != null) {
            int v2 = this.r;
            int v3 = 1;
            if(v2 != 1 && v2 != 2 && (v2 != 3 && v2 != 4)) {
                if(v2 != 16 && v2 != 0x20) {
                    return;
                }
                this.m = 0;
                if(v2 == 16) {
                    this.n = 0;
                    this.c(false);
                    return;
                }
                int v4 = this.l == 0 ? this.j.getIntrinsicHeight() : this.l;
                int v5 = Math.max(0, (v1 - this.getTextHeight() - this.getPaddingTop() - v4 - this.o - this.getPaddingBottom()) / 2);
                if(this.n == v5) {
                    return;
                }
                this.n = v5;
                this.c(false);
                return;
            }
            this.n = 0;
            Layout.Alignment layout$Alignment0 = this.getActualTextAlignment();
            int v6 = this.r;
            switch(v6) {
                case 2: {
                    if(layout$Alignment0 != Layout.Alignment.ALIGN_NORMAL) {
                    label_22:
                        if(v6 != 4 || layout$Alignment0 != Layout.Alignment.ALIGN_OPPOSITE) {
                            int v7 = this.l == 0 ? this.j.getIntrinsicWidth() : this.l;
                            int v8 = v - this.getTextLayoutWidth() - G0.getPaddingEnd(this) - v7 - this.o - G0.getPaddingStart(this);
                            if(layout$Alignment0 == Layout.Alignment.ALIGN_CENTER) {
                                v8 /= 2;
                            }
                            int v9 = G0.getLayoutDirection(this) == 1 ? 1 : 0;
                            if(this.r != 4) {
                                v3 = 0;
                            }
                            if(v9 != v3) {
                                v8 = -v8;
                            }
                            if(this.m != v8) {
                                this.m = v8;
                                this.c(false);
                            }
                            return;
                        }
                    }
                    break;
                }
                case 1: 
                case 3: {
                    break;
                }
                default: {
                    goto label_22;
                }
            }
            this.m = 0;
            this.c(false);
        }
    }

    public String getA11yClassName() {
        if(!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        return this.isCheckable() ? CompoundButton.class.getName() : Button.class.getName();
    }

    private Layout.Alignment getActualTextAlignment() {
        switch(this.getTextAlignment()) {
            case 1: {
                return this.getGravityTextAlignment();
            }
            case 4: {
                return Layout.Alignment.ALIGN_CENTER;
            }
            case 3: 
            case 6: {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            default: {
                return Layout.Alignment.ALIGN_NORMAL;
            }
        }
    }

    @Override  // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.getSupportBackgroundTintList();
    }

    @Override  // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.getSupportBackgroundTintMode();
    }

    // 去混淆评级： 低(20)
    public int getCornerRadius() {
        return this.a() ? this.e.g : 0;
    }

    private Layout.Alignment getGravityTextAlignment() {
        switch(this.getGravity() & 0x800007) {
            case 1: {
                return Layout.Alignment.ALIGN_CENTER;
            }
            case 5: 
            case 0x800005: {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            default: {
                return Layout.Alignment.ALIGN_NORMAL;
            }
        }
    }

    public Drawable getIcon() {
        return this.j;
    }

    public int getIconGravity() {
        return this.r;
    }

    public int getIconPadding() {
        return this.o;
    }

    public int getIconSize() {
        return this.l;
    }

    public ColorStateList getIconTint() {
        return this.i;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.h;
    }

    public int getInsetBottom() {
        return this.e.getInsetBottom();
    }

    public int getInsetTop() {
        return this.e.getInsetTop();
    }

    // 去混淆评级： 低(20)
    public ColorStateList getRippleColor() {
        return this.a() ? this.e.l : null;
    }

    @Override  // q5.F
    public p getShapeAppearanceModel() {
        if(!this.a()) {
            throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        }
        return this.e.b;
    }

    // 去混淆评级： 低(20)
    public ColorStateList getStrokeColor() {
        return this.a() ? this.e.k : null;
    }

    // 去混淆评级： 低(20)
    public int getStrokeWidth() {
        return this.a() ? this.e.h : 0;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return this.a() ? this.e.j : super.getSupportBackgroundTintList();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.a() ? this.e.i : super.getSupportBackgroundTintMode();
    }

    private int getTextHeight() {
        if(this.getLineCount() > 1) {
            return this.getLayout().getHeight();
        }
        TextPaint textPaint0 = this.getPaint();
        String s = this.getText().toString();
        if(this.getTransformationMethod() != null) {
            s = this.getTransformationMethod().getTransformation(s, this).toString();
        }
        Rect rect0 = new Rect();
        textPaint0.getTextBounds(s, 0, s.length(), rect0);
        return Math.min(rect0.height(), this.getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int v = this.getLineCount();
        float f = 0.0f;
        for(int v1 = 0; v1 < v; ++v1) {
            f = Math.max(f, this.getLayout().getLineWidth(v1));
        }
        return (int)Math.ceil(f);
    }

    public boolean isCheckable() {
        return this.e != null && this.e.q;
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
        return this.p;
    }

    public boolean isToggleCheckedStateOnClick() {
        return this.e.r;
    }

    @Override  // android.widget.TextView
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.a()) {
            q5.k.setParentAbsoluteElevation(this, this.e.a(false));
        }
    }

    @Override  // android.widget.TextView
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 2);
        if(this.isCheckable()) {
            View.mergeDrawableStates(arr_v, MaterialButton.s);
        }
        if(this.isChecked()) {
            View.mergeDrawableStates(arr_v, MaterialButton.t);
        }
        return arr_v;
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName(this.getA11yClassName());
        accessibilityEvent0.setChecked(this.isChecked());
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName(this.getA11yClassName());
        accessibilityNodeInfo0.setCheckable(this.isCheckable());
        accessibilityNodeInfo0.setChecked(this.isChecked());
        accessibilityNodeInfo0.setClickable(this.isClickable());
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.d(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    @Override  // android.widget.TextView
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.setChecked(((SavedState)parcelable0).c);
    }

    @Override  // android.widget.TextView
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        parcelable0.c = this.p;
        return parcelable0;
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public final void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        super.onTextChanged(charSequence0, v, v1, v2);
        this.d(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    @Override  // android.view.View
    public boolean performClick() {
        if(this.e.r) {
            this.toggle();
        }
        return super.performClick();
    }

    @Override  // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if(this.j != null) {
            int[] arr_v = this.getDrawableState();
            if(this.j.setState(arr_v)) {
                this.invalidate();
            }
        }
    }

    public void removeOnCheckedChangeListener(V4.a a0) {
        this.f.remove(a0);
    }

    public void setA11yClassName(String s) {
        this.k = s;
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
        this.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.a(false) != null) {
                c0.a(false).setTint(v);
            }
        }
        else {
            super.setBackgroundColor(v);
        }
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setBackgroundDrawable(Drawable drawable0) {
        if(this.a()) {
            if(drawable0 != this.getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.e.o = true;
                this.e.a.setSupportBackgroundTintList(this.e.j);
                this.e.a.setSupportBackgroundTintMode(this.e.i);
                super.setBackgroundDrawable(drawable0);
                return;
            }
            this.getBackground().setState(drawable0.getState());
            return;
        }
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setBackgroundResource(int v) {
        this.setBackgroundDrawable((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
        this.setSupportBackgroundTintList(colorStateList0);
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.setSupportBackgroundTintMode(porterDuff$Mode0);
    }

    public void setCheckable(boolean z) {
        if(this.a()) {
            this.e.q = z;
        }
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        if(this.isCheckable() && this.isEnabled() && this.p != z) {
            this.p = z;
            this.refreshDrawableState();
            if(this.getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup0 = (MaterialButtonToggleGroup)this.getParent();
                boolean z1 = this.p;
                if(!materialButtonToggleGroup0.g) {
                    materialButtonToggleGroup0.b(this.getId(), z1);
                }
            }
            if(this.q) {
                return;
            }
            this.q = true;
            Iterator iterator0 = this.f.iterator();
            if(!iterator0.hasNext()) {
                this.q = false;
                return;
            }
            Object object0 = iterator0.next();
            object0.getClass();
            throw new ClassCastException();
        }
    }

    public void setCornerRadius(int v) {
        if(this.a()) {
            c c0 = this.e;
            if(!c0.p || c0.g != v) {
                c0.g = v;
                c0.p = true;
                c0.b(c0.b.withCornerSize(((float)v)));
            }
        }
    }

    public void setCornerRadiusResource(int v) {
        if(this.a()) {
            this.setCornerRadius(this.getResources().getDimensionPixelSize(v));
        }
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if(this.a()) {
            this.e.a(false).setElevation(f);
        }
    }

    public void setIcon(Drawable drawable0) {
        if(this.j != drawable0) {
            this.j = drawable0;
            this.c(true);
            this.d(this.getMeasuredWidth(), this.getMeasuredHeight());
        }
    }

    public void setIconGravity(int v) {
        if(this.r != v) {
            this.r = v;
            this.d(this.getMeasuredWidth(), this.getMeasuredHeight());
        }
    }

    public void setIconPadding(int v) {
        if(this.o != v) {
            this.o = v;
            this.setCompoundDrawablePadding(v);
        }
    }

    public void setIconResource(int v) {
        this.setIcon((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    public void setIconSize(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if(this.l != v) {
            this.l = v;
            this.c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList0) {
        if(this.i != colorStateList0) {
            this.i = colorStateList0;
            this.c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        if(this.h != porterDuff$Mode0) {
            this.h = porterDuff$Mode0;
            this.c(false);
        }
    }

    public void setIconTintResource(int v) {
        this.setIconTint(m.a.getColorStateList(this.getContext(), v));
    }

    public void setInsetBottom(int v) {
        this.e.setInsetBottom(v);
    }

    public void setInsetTop(int v) {
        this.e.setInsetTop(v);
    }

    public void setInternalBackground(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
    }

    public void setOnPressedChangeListenerInternal(b b0) {
        this.g = b0;
    }

    @Override  // android.view.View
    public void setPressed(boolean z) {
        b b0 = this.g;
        if(b0 != null) {
            ((h)b0).onPressedChanged(this, z);
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList0) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.l != colorStateList0) {
                c0.l = colorStateList0;
                MaterialButton materialButton0 = c0.a;
                if(materialButton0.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable)materialButton0.getBackground()).setColor(n5.b.sanitizeRippleDrawableColor(colorStateList0));
                }
            }
        }
    }

    public void setRippleColorResource(int v) {
        if(this.a()) {
            this.setRippleColor(m.a.getColorStateList(this.getContext(), v));
        }
    }

    @Override  // q5.F
    public void setShapeAppearanceModel(p p0) {
        if(!this.a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.e.b(p0);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if(this.a()) {
            this.e.n = z;
            this.e.e();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList0) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.k != colorStateList0) {
                c0.k = colorStateList0;
                c0.e();
            }
        }
    }

    public void setStrokeColorResource(int v) {
        if(this.a()) {
            this.setStrokeColor(m.a.getColorStateList(this.getContext(), v));
        }
    }

    public void setStrokeWidth(int v) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.h != v) {
                c0.h = v;
                c0.e();
            }
        }
    }

    public void setStrokeWidthResource(int v) {
        if(this.a()) {
            this.setStrokeWidth(this.getResources().getDimensionPixelSize(v));
        }
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.j != colorStateList0) {
                c0.j = colorStateList0;
                if(c0.a(false) != null) {
                    y0.c.setTintList(c0.a(false), c0.j);
                }
            }
        }
        else {
            super.setSupportBackgroundTintList(colorStateList0);
        }
    }

    @Override  // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        if(this.a()) {
            c c0 = this.e;
            if(c0.i != porterDuff$Mode0) {
                c0.i = porterDuff$Mode0;
                if(c0.a(false) != null && c0.i != null) {
                    y0.c.setTintMode(c0.a(false), c0.i);
                }
            }
        }
        else {
            super.setSupportBackgroundTintMode(porterDuff$Mode0);
        }
    }

    @Override  // android.view.View
    public void setTextAlignment(int v) {
        super.setTextAlignment(v);
        this.d(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.e.r = z;
    }

    @Override  // android.widget.Checkable
    public void toggle() {
        this.setChecked(!this.p);
    }
}

