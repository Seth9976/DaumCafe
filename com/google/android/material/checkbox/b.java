package com.google.android.material.checkbox;

import I1.i;
import O4.e;
import O4.f;
import O4.j;
import O4.k;
import O4.l;
import Z4.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton.OnCheckedChangeListener;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.h;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import com.google.common.base.z;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m5.d;
import r.T1;
import y0.c;

public final class b extends AppCompatCheckBox {
    public static final int[] A = null;
    public static final int[] B = null;
    public static final int[][] C = null;
    public static final int D = 0;
    public static final int STATE_CHECKED = 1;
    public static final int STATE_INDETERMINATE = 2;
    public static final int STATE_UNCHECKED;
    public final LinkedHashSet f;
    public final LinkedHashSet g;
    public ColorStateList h;
    public boolean i;
    public boolean j;
    public boolean k;
    public CharSequence l;
    public Drawable m;
    public Drawable n;
    public boolean o;
    public ColorStateList p;
    public ColorStateList q;
    public PorterDuff.Mode r;
    public int s;
    public int[] t;
    public boolean u;
    public CharSequence v;
    public CompoundButton.OnCheckedChangeListener w;
    public final i x;
    public final a y;
    public static final int z;

    static {
        b.z = k.Widget_MaterialComponents_CompoundButton_CheckBox;
        b.A = new int[]{O4.b.state_indeterminate};
        b.B = new int[]{O4.b.state_error};
        b.C = new int[][]{new int[]{0x101009E, O4.b.state_error}, new int[]{0x101009E, 0x10100A0}, new int[]{0x101009E, 0xFEFEFF60}, new int[]{0xFEFEFF62, 0x10100A0}, new int[]{0xFEFEFF62, 0xFEFEFF60}};
        b.D = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public b(Context context0) {
        this(context0, null);
    }

    public b(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.checkboxStyle);
    }

    public b(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, b.z), attributeSet0, v);
        this.f = new LinkedHashSet();
        this.g = new LinkedHashSet();
        this.x = i.create(this.getContext(), e.mtrl_checkbox_button_checked_unchecked);
        this.y = new a(this);
        Context context1 = this.getContext();
        this.m = h.getButtonDrawable(this);
        this.p = this.getSuperButtonTintList();
        this.setSupportButtonTintList(null);
        T1 t10 = K.obtainTintedStyledAttributes(context1, attributeSet0, l.MaterialCheckBox, v, b.z, new int[0]);
        this.n = t10.getDrawable(l.MaterialCheckBox_buttonIcon);
        if(this.m != null && K.isMaterial3Theme(context1)) {
            int v1 = t10.getResourceId(l.MaterialCheckBox_android_button, 0);
            int v2 = t10.getResourceId(l.MaterialCheckBox_buttonCompat, 0);
            if(v1 == b.D && v2 == 0) {
                super.setButtonDrawable(null);
                this.m = m.a.getDrawable(context1, e.mtrl_checkbox_button);
                this.o = true;
                if(this.n == null) {
                    this.n = m.a.getDrawable(context1, e.mtrl_checkbox_button_icon);
                }
            }
        }
        this.q = d.getColorStateList(context1, t10, l.MaterialCheckBox_buttonIconTint);
        this.r = V.parseTintMode(t10.getInt(l.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.i = t10.getBoolean(l.MaterialCheckBox_useMaterialThemeColors, false);
        this.j = t10.getBoolean(l.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.k = t10.getBoolean(l.MaterialCheckBox_errorShown, false);
        this.l = t10.getText(l.MaterialCheckBox_errorAccessibilityLabel);
        if(t10.hasValue(l.MaterialCheckBox_checkedState)) {
            this.setCheckedState(t10.getInt(l.MaterialCheckBox_checkedState, 0));
        }
        t10.recycle();
        this.a();
    }

    public final void a() {
        this.m = f5.a.createTintableMutatedDrawableIfNeeded(this.m, this.p, h.getButtonTintMode(this));
        this.n = f5.a.createTintableMutatedDrawableIfNeeded(this.n, this.q, this.r);
        if(this.o) {
            i i0 = this.x;
            if(i0 != null) {
                i0.unregisterAnimationCallback(this.y);
                i0.registerAnimationCallback(this.y);
            }
            Drawable drawable0 = this.m;
            if(drawable0 instanceof AnimatedStateListDrawable && i0 != null) {
                ((AnimatedStateListDrawable)drawable0).addTransition(f.checked, f.unchecked, i0, false);
                ((AnimatedStateListDrawable)this.m).addTransition(f.indeterminate, f.unchecked, i0, false);
            }
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            ColorStateList colorStateList0 = this.p;
            if(colorStateList0 != null) {
                c.setTintList(drawable1, colorStateList0);
            }
        }
        Drawable drawable2 = this.n;
        if(drawable2 != null) {
            ColorStateList colorStateList1 = this.q;
            if(colorStateList1 != null) {
                c.setTintList(drawable2, colorStateList1);
            }
        }
        super.setButtonDrawable(f5.a.compositeTwoLayeredDrawable(this.m, this.n));
        this.refreshDrawableState();
    }

    public void addOnCheckedStateChangedListener(Z4.b b0) {
        this.g.add(b0);
    }

    public void addOnErrorChangedListener(Z4.c c0) {
        this.f.add(c0);
    }

    public void clearOnCheckedStateChangedListeners() {
        this.g.clear();
    }

    public void clearOnErrorChangedListeners() {
        this.f.clear();
    }

    @Override  // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.m;
    }

    public Drawable getButtonIconDrawable() {
        return this.n;
    }

    public ColorStateList getButtonIconTintList() {
        return this.q;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.r;
    }

    private String getButtonStateDescription() {
        int v = this.s;
        if(v == 1) {
            return this.getResources().getString(j.mtrl_checkbox_state_description_checked);
        }
        return v == 0 ? this.getResources().getString(j.mtrl_checkbox_state_description_unchecked) : this.getResources().getString(j.mtrl_checkbox_state_description_indeterminate);
    }

    @Override  // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.p;
    }

    public int getCheckedState() {
        return this.s;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.l;
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if(this.h == null) {
            int v = d5.b.getColor(this, O4.b.colorControlActivated);
            int v1 = d5.b.getColor(this, O4.b.colorError);
            int v2 = d5.b.getColor(this, O4.b.colorSurface);
            int v3 = d5.b.getColor(this, O4.b.colorOnSurface);
            int[] arr_v = {d5.b.layer(v2, v1, 1.0f), d5.b.layer(v2, v, 1.0f), d5.b.layer(v2, v3, 0.54f), d5.b.layer(v2, v3, 0.38f), d5.b.layer(v2, v3, 0.38f)};
            this.h = new ColorStateList(b.C, arr_v);
        }
        return this.h;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList0 = this.p;
        if(colorStateList0 != null) {
            return colorStateList0;
        }
        return super.getButtonTintList() == null ? this.getSupportButtonTintList() : super.getButtonTintList();
    }

    public boolean isCenterIfNoTextEnabled() {
        return this.j;
    }

    @Override  // android.widget.CompoundButton
    public boolean isChecked() {
        return this.s == 1;
    }

    public boolean isErrorShown() {
        return this.k;
    }

    public boolean isUseMaterialThemeColors() {
        return this.i;
    }

    @Override  // android.widget.TextView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.i && this.p == null && this.q == null) {
            this.setUseMaterialThemeColors(true);
        }
    }

    @Override  // android.widget.CompoundButton
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 2);
        if(this.getCheckedState() == 2) {
            View.mergeDrawableStates(arr_v, b.A);
        }
        if(this.isErrorShown()) {
            View.mergeDrawableStates(arr_v, b.B);
        }
        this.t = f5.a.getCheckedState(arr_v);
        return arr_v;
    }

    @Override  // android.widget.CompoundButton
    public final void onDraw(Canvas canvas0) {
        if(this.j && TextUtils.isEmpty(this.getText())) {
            Drawable drawable0 = h.getButtonDrawable(this);
            if(drawable0 != null) {
                int v = V.isLayoutRtl(this) ? -1 : 1;
                int v1 = (this.getWidth() - drawable0.getIntrinsicWidth()) / 2 * v;
                int v2 = canvas0.save();
                canvas0.translate(((float)v1), 0.0f);
                super.onDraw(canvas0);
                canvas0.restoreToCount(v2);
                if(this.getBackground() != null) {
                    Rect rect0 = drawable0.getBounds();
                    c.setHotspotBounds(this.getBackground(), rect0.left + v1, rect0.top, rect0.right + v1, rect0.bottom);
                }
                return;
            }
        }
        super.onDraw(canvas0);
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        if(accessibilityNodeInfo0 == null) {
            return;
        }
        if(this.isErrorShown()) {
            accessibilityNodeInfo0.setText(accessibilityNodeInfo0.getText() + ", " + this.l);
        }
    }

    @Override  // android.widget.CompoundButton
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof MaterialCheckBox.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((MaterialCheckBox.SavedState)parcelable0).getSuperState());
        this.setCheckedState(((MaterialCheckBox.SavedState)parcelable0).b);
    }

    @Override  // android.widget.CompoundButton
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new MaterialCheckBox.SavedState(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.b = this.getCheckedState();
        return parcelable0;
    }

    public void removeOnCheckedStateChangedListener(Z4.b b0) {
        this.g.remove(b0);
    }

    public void removeOnErrorChangedListener(Z4.c c0) {
        this.f.remove(c0);
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setButtonDrawable(int v) {
        this.setButtonDrawable(m.a.getDrawable(this.getContext(), v));
    }

    @Override  // androidx.appcompat.widget.AppCompatCheckBox
    public void setButtonDrawable(Drawable drawable0) {
        this.m = drawable0;
        this.o = false;
        this.a();
    }

    public void setButtonIconDrawable(Drawable drawable0) {
        this.n = drawable0;
        this.a();
    }

    public void setButtonIconDrawableResource(int v) {
        this.setButtonIconDrawable(m.a.getDrawable(this.getContext(), v));
    }

    public void setButtonIconTintList(ColorStateList colorStateList0) {
        if(this.q == colorStateList0) {
            return;
        }
        this.q = colorStateList0;
        this.a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        if(this.r == porterDuff$Mode0) {
            return;
        }
        this.r = porterDuff$Mode0;
        this.a();
    }

    @Override  // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList0) {
        if(this.p == colorStateList0) {
            return;
        }
        this.p = colorStateList0;
        this.a();
    }

    @Override  // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.setSupportButtonTintMode(porterDuff$Mode0);
        this.a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.j = z;
    }

    @Override  // android.widget.CompoundButton
    public void setChecked(boolean z) {
        this.setCheckedState(((int)z));
    }

    public void setCheckedState(int v) {
        if(this.s != v) {
            this.s = v;
            super.setChecked(v == 1);
            this.refreshDrawableState();
            if(Build.VERSION.SDK_INT >= 30 && this.v == null) {
                super.setStateDescription(this.getButtonStateDescription());
            }
            if(this.u) {
                return;
            }
            this.u = true;
            LinkedHashSet linkedHashSet0 = this.g;
            if(linkedHashSet0 != null) {
                Iterator iterator0 = linkedHashSet0.iterator();
                if(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    object0.getClass();
                    throw new ClassCastException();
                }
            }
            if(this.s != 2) {
                CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0 = this.w;
                if(compoundButton$OnCheckedChangeListener0 != null) {
                    compoundButton$OnCheckedChangeListener0.onCheckedChanged(this, this.isChecked());
                }
            }
            AutofillManager autofillManager0 = (AutofillManager)this.getContext().getSystemService(AutofillManager.class);
            if(autofillManager0 != null) {
                autofillManager0.notifyValueChanged(this);
            }
            this.u = false;
        }
    }

    @Override  // android.widget.TextView
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence0) {
        this.l = charSequence0;
    }

    public void setErrorAccessibilityLabelResource(int v) {
        this.setErrorAccessibilityLabel((v == 0 ? null : this.getResources().getText(v)));
    }

    public void setErrorShown(boolean z) {
        if(this.k == z) {
            return;
        }
        this.k = z;
        this.refreshDrawableState();
        Iterator iterator0 = this.f.iterator();
        if(!iterator0.hasNext()) {
            return;
        }
        Object object0 = iterator0.next();
        z.y(object0);
        throw null;
    }

    @Override  // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
        this.w = compoundButton$OnCheckedChangeListener0;
    }

    @Override  // android.widget.CompoundButton
    public void setStateDescription(CharSequence charSequence0) {
        this.v = charSequence0;
        if(charSequence0 != null) {
            super.setStateDescription(charSequence0);
        }
        else if(Build.VERSION.SDK_INT >= 30) {
            super.setStateDescription(this.getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.i = z;
        if(z) {
            h.setButtonTintList(this, this.getMaterialThemeColorsTintList());
            return;
        }
        h.setButtonTintList(this, null);
    }

    @Override  // android.widget.CompoundButton
    public void toggle() {
        this.setChecked(!this.isChecked());
    }
}

