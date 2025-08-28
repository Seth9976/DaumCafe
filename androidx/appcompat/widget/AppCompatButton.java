package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.view.l0;
import androidx.core.widget.K;
import androidx.core.widget.O;
import androidx.core.widget.d;
import k.a;
import r.A;
import r.I0;
import r.I;
import r.O1;
import r.P1;
import r.k0;

public class AppCompatButton extends Button implements l0, O, d, I0 {
    public final A b;
    public final k0 c;
    public I d;

    public AppCompatButton(Context context0) {
        this(context0, null);
    }

    public AppCompatButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.buttonStyle);
    }

    public AppCompatButton(Context context0, AttributeSet attributeSet0, int v) {
        super(P1.wrap(context0), attributeSet0, v);
        O1.checkAppCompatTheme(this, this.getContext());
        A a0 = new A(this);
        this.b = a0;
        a0.d(attributeSet0, v);
        k0 k00 = new k0(this);
        this.c = k00;
        k00.f(attributeSet0, v);
        k00.b();
        this.getEmojiTextViewHelper().a(attributeSet0, v);
    }

    @Override  // android.widget.TextView
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        A a0 = this.b;
        if(a0 != null) {
            a0.a();
        }
        k0 k00 = this.c;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override  // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return K.unwrapCustomSelectionActionModeCallback(super.getCustomSelectionActionModeCallback());
    }

    private I getEmojiTextViewHelper() {
        if(this.d == null) {
            this.d = new I(this);
        }
        return this.d;
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.b == null ? null : this.b.b();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.b == null ? null : this.b.c();
    }

    @Override  // androidx.core.widget.O
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    @Override  // androidx.core.widget.O
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override  // r.I0
    public boolean isEmojiCompatEnabled() {
        return this.getEmojiTextViewHelper().isEnabled();
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName(Button.class.getName());
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName(Button.class.getName());
    }

    @Override  // android.widget.TextView
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        k0 k00 = this.c;
        if(k00 != null) {
            k00.getClass();
        }
    }

    @Override  // android.widget.TextView
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        super.onTextChanged(charSequence0, v, v1, v2);
    }

    @Override  // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        this.getEmojiTextViewHelper().b(z);
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) {
        super.setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) {
        super.setAutoSizeTextTypeUniformWithPresetSizes(arr_v, v);
    }

    @Override  // androidx.core.widget.d, android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int v) {
        super.setAutoSizeTextTypeWithDefaults(v);
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        A a0 = this.b;
        if(a0 != null) {
            a0.e();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        A a0 = this.b;
        if(a0 != null) {
            a0.f(v);
        }
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
        super.setCustomSelectionActionModeCallback(actionMode$Callback0);
    }

    @Override  // r.I0
    public void setEmojiCompatEnabled(boolean z) {
        this.getEmojiTextViewHelper().c(z);
    }

    @Override  // android.widget.TextView
    public void setFilters(InputFilter[] arr_inputFilter) {
        super.setFilters(this.getEmojiTextViewHelper().b.getFilters(arr_inputFilter));
    }

    public void setSupportAllCaps(boolean z) {
        k0 k00 = this.c;
        if(k00 != null) {
            k00.a.setAllCaps(z);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.h(colorStateList0);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.i(porterDuff$Mode0);
        }
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList0) {
        this.c.h(colorStateList0);
        this.c.b();
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.c.i(porterDuff$Mode0);
        this.c.b();
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
        super.setTextAppearance(context0, v);
        k0 k00 = this.c;
        if(k00 != null) {
            k00.g(context0, v);
        }
    }

    @Override  // android.widget.TextView
    public void setTextSize(int v, float f) {
        super.setTextSize(v, f);
    }
}

