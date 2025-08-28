package r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.core.view.l0;
import androidx.core.widget.O;

public final class t0 extends ToggleButton implements l0, O, I0 {
    public final A b;
    public final k0 c;
    public I d;

    public t0(Context context0) {
        this(context0, null);
    }

    public t0(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0x101004B);
    }

    public t0(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        O1.checkAppCompatTheme(this, this.getContext());
        A a0 = new A(this);
        this.b = a0;
        a0.d(attributeSet0, v);
        k0 k00 = new k0(this);
        this.c = k00;
        k00.f(attributeSet0, v);
        this.getEmojiTextViewHelper().a(attributeSet0, v);
    }

    @Override  // android.widget.ToggleButton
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

    @Override  // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        this.getEmojiTextViewHelper().b(z);
    }

    @Override  // android.widget.ToggleButton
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
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawables(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.c;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawablesRelative(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.c;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // r.I0
    public void setEmojiCompatEnabled(boolean z) {
        this.getEmojiTextViewHelper().c(z);
    }

    @Override  // android.widget.TextView
    public void setFilters(InputFilter[] arr_inputFilter) {
        super.setFilters(this.getEmojiTextViewHelper().b.getFilters(arr_inputFilter));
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
}

