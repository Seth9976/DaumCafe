package v5;

import G0.g;
import G0.i;
import O4.f;
import O4.j;
import O4.l;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.G0;
import androidx.core.view.G;
import androidx.core.widget.K;
import com.bumptech.glide.h;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.V;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m.a;
import m5.d;
import r.T1;

public final class q extends LinearLayout {
    public final TextInputLayout b;
    public final FrameLayout c;
    public final CheckableImageButton d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public View.OnLongClickListener g;
    public final CheckableImageButton h;
    public final p i;
    public int j;
    public final LinkedHashSet k;
    public ColorStateList l;
    public PorterDuff.Mode m;
    public int n;
    public ImageView.ScaleType o;
    public View.OnLongClickListener p;
    public CharSequence q;
    public final AppCompatTextView r;
    public boolean s;
    public EditText t;
    public final AccessibilityManager u;
    public g v;
    public final m w;

    public q(TextInputLayout textInputLayout0, T1 t10) {
        super(textInputLayout0.getContext());
        this.j = 0;
        this.k = new LinkedHashSet();
        this.w = new m(this);
        n n0 = new n(this);
        this.u = (AccessibilityManager)this.getContext().getSystemService("accessibility");
        this.b = textInputLayout0;
        this.setVisibility(8);
        this.setOrientation(0);
        this.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 0x800005));
        FrameLayout frameLayout0 = new FrameLayout(this.getContext());
        this.c = frameLayout0;
        frameLayout0.setVisibility(8);
        frameLayout0.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflater0 = LayoutInflater.from(this.getContext());
        CheckableImageButton checkableImageButton0 = this.a(this, layoutInflater0, f.text_input_error_icon);
        this.d = checkableImageButton0;
        CheckableImageButton checkableImageButton1 = this.a(frameLayout0, layoutInflater0, f.text_input_end_icon);
        this.h = checkableImageButton1;
        this.i = new p(this, t10);
        AppCompatTextView appCompatTextView0 = new AppCompatTextView(this.getContext());
        this.r = appCompatTextView0;
        if(t10.hasValue(l.TextInputLayout_errorIconTint)) {
            this.e = d.getColorStateList(this.getContext(), t10, l.TextInputLayout_errorIconTint);
        }
        if(t10.hasValue(l.TextInputLayout_errorIconTintMode)) {
            this.f = V.parseTintMode(t10.getInt(l.TextInputLayout_errorIconTintMode, -1), null);
        }
        if(t10.hasValue(l.TextInputLayout_errorIconDrawable)) {
            this.i(t10.getDrawable(l.TextInputLayout_errorIconDrawable));
        }
        checkableImageButton0.setContentDescription(this.getResources().getText(j.error_icon_content_description));
        G0.setImportantForAccessibility(checkableImageButton0, 2);
        checkableImageButton0.setClickable(false);
        checkableImageButton0.setPressable(false);
        checkableImageButton0.setFocusable(false);
        if(!t10.hasValue(l.TextInputLayout_passwordToggleEnabled)) {
            if(t10.hasValue(l.TextInputLayout_endIconTint)) {
                this.l = d.getColorStateList(this.getContext(), t10, l.TextInputLayout_endIconTint);
            }
            if(t10.hasValue(l.TextInputLayout_endIconTintMode)) {
                this.m = V.parseTintMode(t10.getInt(l.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if(t10.hasValue(l.TextInputLayout_endIconMode)) {
            this.g(t10.getInt(l.TextInputLayout_endIconMode, 0));
            if(t10.hasValue(l.TextInputLayout_endIconContentDescription)) {
                CharSequence charSequence0 = t10.getText(l.TextInputLayout_endIconContentDescription);
                if(checkableImageButton1.getContentDescription() != charSequence0) {
                    checkableImageButton1.setContentDescription(charSequence0);
                }
            }
            checkableImageButton1.setCheckable(t10.getBoolean(l.TextInputLayout_endIconCheckable, true));
        }
        else if(t10.hasValue(l.TextInputLayout_passwordToggleEnabled)) {
            if(t10.hasValue(l.TextInputLayout_passwordToggleTint)) {
                this.l = d.getColorStateList(this.getContext(), t10, l.TextInputLayout_passwordToggleTint);
            }
            if(t10.hasValue(l.TextInputLayout_passwordToggleTintMode)) {
                this.m = V.parseTintMode(t10.getInt(l.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            this.g(((int)t10.getBoolean(l.TextInputLayout_passwordToggleEnabled, false)));
            CharSequence charSequence1 = t10.getText(l.TextInputLayout_passwordToggleContentDescription);
            if(checkableImageButton1.getContentDescription() != charSequence1) {
                checkableImageButton1.setContentDescription(charSequence1);
            }
        }
        int v = t10.getDimensionPixelSize(l.TextInputLayout_endIconMinSize, this.getResources().getDimensionPixelSize(O4.d.mtrl_min_touch_target_size));
        if(v < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if(v != this.n) {
            this.n = v;
            checkableImageButton1.setMinimumWidth(v);
            checkableImageButton1.setMinimumHeight(v);
            checkableImageButton0.setMinimumWidth(v);
            checkableImageButton0.setMinimumHeight(v);
        }
        if(t10.hasValue(l.TextInputLayout_endIconScaleType)) {
            ImageView.ScaleType imageView$ScaleType0 = h.u(t10.getInt(l.TextInputLayout_endIconScaleType, -1));
            this.o = imageView$ScaleType0;
            checkableImageButton1.setScaleType(imageView$ScaleType0);
            checkableImageButton0.setScaleType(imageView$ScaleType0);
        }
        appCompatTextView0.setVisibility(8);
        appCompatTextView0.setId(f.textinput_suffix_text);
        appCompatTextView0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        G0.setAccessibilityLiveRegion(appCompatTextView0, 1);
        K.setTextAppearance(appCompatTextView0, t10.getResourceId(l.TextInputLayout_suffixTextAppearance, 0));
        if(t10.hasValue(l.TextInputLayout_suffixTextColor)) {
            appCompatTextView0.setTextColor(t10.getColorStateList(l.TextInputLayout_suffixTextColor));
        }
        CharSequence charSequence2 = t10.getText(l.TextInputLayout_suffixText);
        this.q = TextUtils.isEmpty(charSequence2) ? null : charSequence2;
        appCompatTextView0.setText(charSequence2);
        this.n();
        frameLayout0.addView(checkableImageButton1);
        this.addView(appCompatTextView0);
        this.addView(frameLayout0);
        this.addView(checkableImageButton0);
        textInputLayout0.addOnEditTextAttachedListener(n0);
        this.addOnAttachStateChangeListener(new o(this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup0, LayoutInflater layoutInflater0, int v) {
        CheckableImageButton checkableImageButton0 = (CheckableImageButton)layoutInflater0.inflate(O4.h.design_text_input_end_icon, viewGroup0, false);
        checkableImageButton0.setId(v);
        if(d.isFontScaleAtLeast1_3(this.getContext())) {
            G.setMarginStart(((ViewGroup.MarginLayoutParams)checkableImageButton0.getLayoutParams()), 0);
        }
        return checkableImageButton0;
    }

    public final r b() {
        int v = this.j;
        p p0 = this.i;
        SparseArray sparseArray0 = p0.a;
        r r0 = (r)sparseArray0.get(v);
        if(r0 == null) {
            q q0 = p0.b;
            switch(v) {
                case -1: {
                    r0 = new v5.f(q0, 0);
                    break;
                }
                case 0: {
                    r0 = new v5.f(q0, 1);
                    break;
                }
                case 1: {
                    r0 = new y(q0, p0.d);
                    break;
                }
                case 2: {
                    r0 = new e(q0);
                    break;
                }
                case 3: {
                    r0 = new v5.l(q0);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Invalid end icon mode: " + v);
                }
            }
            sparseArray0.append(v, r0);
        }
        return r0;
    }

    public final int c() {
        int v;
        if(this.d() || this.e()) {
            int v1 = this.h.getMeasuredWidth();
            v = G.getMarginStart(((ViewGroup.MarginLayoutParams)this.h.getLayoutParams())) + v1;
        }
        else {
            v = 0;
        }
        int v2 = G0.getPaddingEnd(this);
        return G0.getPaddingEnd(this.r) + v2 + v;
    }

    public final boolean d() {
        return this.c.getVisibility() == 0 && this.h.getVisibility() == 0;
    }

    public final boolean e() {
        return this.d.getVisibility() == 0;
    }

    public final void f(boolean z) {
        int v1;
        r r0 = this.b();
        CheckableImageButton checkableImageButton0 = this.h;
        int v = 1;
        if(r0.i()) {
            boolean z1 = checkableImageButton0.isChecked();
            if(z1 == r0.j()) {
                v1 = 0;
            }
            else {
                checkableImageButton0.setChecked(!z1);
                v1 = 1;
            }
        }
        else {
            v1 = 0;
        }
        if(r0 instanceof v5.l) {
            boolean z2 = checkableImageButton0.isActivated();
            if(z2 == r0.h()) {
                v = v1;
            }
            else {
                checkableImageButton0.setActivated(!z2);
            }
        }
        else {
            v = v1;
        }
        if(z || v != 0) {
            h.a0(this.b, checkableImageButton0, this.l);
        }
    }

    public final void g(int v) {
        if(this.j == v) {
            return;
        }
        r r0 = this.b();
        g g0 = this.v;
        AccessibilityManager accessibilityManager0 = this.u;
        if(g0 != null && accessibilityManager0 != null) {
            i.removeTouchExplorationStateChangeListener(accessibilityManager0, g0);
        }
        CharSequence charSequence0 = null;
        this.v = null;
        r0.n();
        this.j = v;
        Iterator iterator0 = this.k.iterator();
        if(!iterator0.hasNext()) {
            this.h(v != 0);
            r r1 = this.b();
            int v1 = this.i.c == 0 ? r1.c() : this.i.c;
            Drawable drawable0 = v1 == 0 ? null : a.getDrawable(this.getContext(), v1);
            CheckableImageButton checkableImageButton0 = this.h;
            checkableImageButton0.setImageDrawable(drawable0);
            TextInputLayout textInputLayout0 = this.b;
            if(drawable0 != null) {
                h.d(textInputLayout0, checkableImageButton0, this.l, this.m);
                h.a0(textInputLayout0, checkableImageButton0, this.l);
            }
            int v2 = r1.b();
            if(v2 != 0) {
                charSequence0 = this.getResources().getText(v2);
            }
            if(checkableImageButton0.getContentDescription() != charSequence0) {
                checkableImageButton0.setContentDescription(charSequence0);
            }
            checkableImageButton0.setCheckable(r1.i());
            if(!r1.g(textInputLayout0.getBoxBackgroundMode())) {
                throw new IllegalStateException("The current box background mode " + textInputLayout0.getBoxBackgroundMode() + " is not supported by the end icon mode " + v);
            }
            r1.m();
            g g1 = r1.getTouchExplorationStateChangeListener();
            this.v = g1;
            if(g1 != null && accessibilityManager0 != null && G0.isAttachedToWindow(this)) {
                i.addTouchExplorationStateChangeListener(accessibilityManager0, this.v);
            }
            View.OnLongClickListener view$OnLongClickListener0 = this.p;
            checkableImageButton0.setOnClickListener(r1.e());
            h.b0(checkableImageButton0, view$OnLongClickListener0);
            EditText editText0 = this.t;
            if(editText0 != null) {
                r1.onEditTextAttached(editText0);
                this.j(r1);
            }
            h.d(textInputLayout0, checkableImageButton0, this.l, this.m);
            this.f(true);
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    public final void h(boolean z) {
        if(this.d() != z) {
            this.h.setVisibility((z ? 0 : 8));
            this.k();
            this.m();
            this.b.q();
        }
    }

    public final void i(Drawable drawable0) {
        this.d.setImageDrawable(drawable0);
        this.l();
        h.d(this.b, this.d, this.e, this.f);
    }

    public final void j(r r0) {
        if(this.t == null) {
            return;
        }
        if(r0.d() != null) {
            this.t.setOnFocusChangeListener(r0.d());
        }
        if(r0.f() != null) {
            this.h.setOnFocusChangeListener(r0.f());
        }
    }

    public final void k() {
        int v = 8;
        int v1 = this.h.getVisibility() != 0 || this.e() ? 8 : 0;
        this.c.setVisibility(v1);
        int v2 = this.q == null || this.s ? 8 : 0;
        if(this.d() || this.e() || v2 == 0) {
            v = 0;
        }
        this.setVisibility(v);
    }

    public final void l() {
        Drawable drawable0 = this.d.getDrawable();
        TextInputLayout textInputLayout0 = this.b;
        int v = drawable0 == null || !textInputLayout0.isErrorEnabled() || !textInputLayout0.m() ? 8 : 0;
        this.d.setVisibility(v);
        this.k();
        this.m();
        if(this.j == 0) {
            textInputLayout0.q();
        }
    }

    public final void m() {
        TextInputLayout textInputLayout0 = this.b;
        if(textInputLayout0.e == null) {
            return;
        }
        int v = this.d() || this.e() ? 0 : G0.getPaddingEnd(textInputLayout0.e);
        int v1 = this.getContext().getResources().getDimensionPixelSize(O4.d.material_input_text_to_prefix_suffix_padding);
        int v2 = textInputLayout0.e.getPaddingTop();
        int v3 = textInputLayout0.e.getPaddingBottom();
        G0.setPaddingRelative(this.r, v1, v2, v, v3);
    }

    public final void n() {
        AppCompatTextView appCompatTextView0 = this.r;
        int v = appCompatTextView0.getVisibility();
        boolean z = false;
        int v1 = this.q == null || this.s ? 8 : 0;
        if(v != v1) {
            r r0 = this.b();
            if(v1 == 0) {
                z = true;
            }
            r0.k(z);
        }
        this.k();
        appCompatTextView0.setVisibility(v1);
        this.b.q();
    }
}

