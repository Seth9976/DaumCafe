package r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.core.view.l0;
import androidx.core.widget.O;
import k.a;
import kotlin.jvm.internal.z;

public final class K extends MultiAutoCompleteTextView implements l0, O, I0 {
    public final A b;
    public final k0 c;
    public final H d;
    public static final int[] e;

    static {
        K.e = new int[]{0x1010176};
    }

    public K(Context context0) {
        this(context0, null);
    }

    public K(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.autoCompleteTextViewStyle);
    }

    public K(Context context0, AttributeSet attributeSet0, int v) {
        super(P1.wrap(context0), attributeSet0, v);
        O1.checkAppCompatTheme(this, this.getContext());
        T1 t10 = T1.obtainStyledAttributes(this.getContext(), attributeSet0, K.e, v, 0);
        if(t10.hasValue(0)) {
            this.setDropDownBackgroundDrawable(t10.getDrawable(0));
        }
        t10.recycle();
        A a0 = new A(this);
        this.b = a0;
        a0.d(attributeSet0, v);
        k0 k00 = new k0(this);
        this.c = k00;
        k00.f(attributeSet0, v);
        k00.b();
        H h0 = new H(this);
        this.d = h0;
        h0.b(attributeSet0, v);
        KeyListener keyListener0 = this.getKeyListener();
        if(!(keyListener0 instanceof NumberKeyListener)) {
            boolean z = this.isFocusable();
            boolean z1 = this.isClickable();
            boolean z2 = this.isLongClickable();
            int v1 = this.getInputType();
            KeyListener keyListener1 = h0.a(keyListener0);
            if(keyListener1 != keyListener0) {
                super.setKeyListener(keyListener1);
                this.setRawInputType(v1);
                this.setFocusable(z);
                this.setClickable(z1);
                this.setLongClickable(z2);
            }
        }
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
        return this.d.b.isEnabled();
    }

    @Override  // android.widget.TextView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        InputConnection inputConnection0 = super.onCreateInputConnection(editorInfo0);
        z.v(inputConnection0, editorInfo0, this);
        return this.d.b.onCreateInputConnection(inputConnection0, editorInfo0);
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

    @Override  // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int v) {
        this.setDropDownBackgroundDrawable(m.a.getDrawable(this.getContext(), v));
    }

    @Override  // r.I0
    public void setEmojiCompatEnabled(boolean z) {
        this.d.b.setEnabled(z);
    }

    @Override  // android.widget.TextView
    public void setKeyListener(KeyListener keyListener0) {
        super.setKeyListener(this.d.a(keyListener0));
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
}

