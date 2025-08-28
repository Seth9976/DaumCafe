package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.view.l0;
import androidx.core.widget.N;
import androidx.core.widget.O;
import k.a;
import r.A;
import r.C;
import r.I0;
import r.I;
import r.O1;
import r.P1;
import r.k0;

public class AppCompatCheckBox extends CheckBox implements l0, N, O, I0 {
    public final C b;
    public final A c;
    public final k0 d;
    public I e;

    public AppCompatCheckBox(Context context0) {
        this(context0, null);
    }

    public AppCompatCheckBox(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.checkboxStyle);
    }

    public AppCompatCheckBox(Context context0, AttributeSet attributeSet0, int v) {
        super(P1.wrap(context0), attributeSet0, v);
        O1.checkAppCompatTheme(this, this.getContext());
        C c0 = new C(this);
        this.b = c0;
        c0.c(attributeSet0, v);
        A a0 = new A(this);
        this.c = a0;
        a0.d(attributeSet0, v);
        k0 k00 = new k0(this);
        this.d = k00;
        k00.f(attributeSet0, v);
        this.getEmojiTextViewHelper().a(attributeSet0, v);
    }

    @Override  // android.widget.CompoundButton
    public void drawableStateChanged() {
        super.drawableStateChanged();
        A a0 = this.c;
        if(a0 != null) {
            a0.a();
        }
        k0 k00 = this.d;
        if(k00 != null) {
            k00.b();
        }
    }

    private I getEmojiTextViewHelper() {
        if(this.e == null) {
            this.e = new I(this);
        }
        return this.e;
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.c == null ? null : this.c.b();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.c == null ? null : this.c.c();
    }

    @Override  // androidx.core.widget.N
    public ColorStateList getSupportButtonTintList() {
        return this.b == null ? null : this.b.a;
    }

    @Override  // androidx.core.widget.N
    public PorterDuff.Mode getSupportButtonTintMode() {
        return this.b == null ? null : this.b.b;
    }

    @Override  // androidx.core.widget.O
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    @Override  // androidx.core.widget.O
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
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

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        A a0 = this.c;
        if(a0 != null) {
            a0.e();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        A a0 = this.c;
        if(a0 != null) {
            a0.f(v);
        }
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(int v) {
        this.setButtonDrawable(m.a.getDrawable(this.getContext(), v));
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable0) {
        super.setButtonDrawable(drawable0);
        C c0 = this.b;
        if(c0 != null) {
            if(c0.e) {
                c0.e = false;
                return;
            }
            c0.e = true;
            c0.a();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawables(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.d;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawablesRelative(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.d;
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
        A a0 = this.c;
        if(a0 != null) {
            a0.h(colorStateList0);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        A a0 = this.c;
        if(a0 != null) {
            a0.i(porterDuff$Mode0);
        }
    }

    @Override  // androidx.core.widget.N
    public void setSupportButtonTintList(ColorStateList colorStateList0) {
        C c0 = this.b;
        if(c0 != null) {
            c0.a = colorStateList0;
            c0.c = true;
            c0.a();
        }
    }

    @Override  // androidx.core.widget.N
    public void setSupportButtonTintMode(PorterDuff.Mode porterDuff$Mode0) {
        C c0 = this.b;
        if(c0 != null) {
            c0.b = porterDuff$Mode0;
            c0.d = true;
            c0.a();
        }
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList0) {
        this.d.h(colorStateList0);
        this.d.b();
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.d.i(porterDuff$Mode0);
        this.d.b();
    }
}

