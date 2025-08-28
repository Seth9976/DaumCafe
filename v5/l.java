package v5;

import G0.g;
import G0.u;
import O4.e;
import O4.j;
import Va.b;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.text.Editable;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.G0;
import com.google.android.material.textfield.TextInputLayout;
import gb.m;
import k5.o;
import kotlin.jvm.internal.z;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;

public final class l extends r {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final a i;
    public final b j;
    public final d k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public l(q q0) {
        super(q0);
        this.i = new a(this, 1);
        this.j = new b(this, 8);
        this.k = new d(this, 9);
        this.o = 0x7FFFFFFFFFFFFFFFL;
        this.f = o.resolveThemeDuration(q0.getContext(), O4.b.motionDurationShort3, 67);
        this.e = o.resolveThemeDuration(q0.getContext(), O4.b.motionDurationShort3, 50);
        this.g = o.resolveThemeInterpolator(q0.getContext(), O4.b.motionEasingLinearInterpolator, P4.a.LINEAR_INTERPOLATOR);
    }

    @Override  // v5.r
    public void afterEditTextChanged(Editable editable0) {
        if(this.p.isTouchExplorationEnabled() && z.u(this.h) && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new m(this, 23));
    }

    @Override  // v5.r
    public final int b() {
        return j.exposed_dropdown_menu_content_description;
    }

    @Override  // v5.r
    public final int c() {
        return e.mtrl_dropdown_arrow;
    }

    @Override  // v5.r
    public final View.OnFocusChangeListener d() {
        return this.j;
    }

    @Override  // v5.r
    public final View.OnClickListener e() {
        return this.i;
    }

    @Override  // v5.r
    public final boolean g(int v) {
        return v != 0;
    }

    @Override  // v5.r
    public g getTouchExplorationStateChangeListener() {
        return this.k;
    }

    @Override  // v5.r
    public final boolean h() {
        return this.l;
    }

    @Override  // v5.r
    public final boolean j() {
        return this.n;
    }

    @Override  // v5.r
    public final void m() {
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator0.setInterpolator(this.g);
        valueAnimator0.setDuration(((long)this.f));
        valueAnimator0.addUpdateListener(new X4.b(this, 7));
        this.r = valueAnimator0;
        ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        valueAnimator1.setInterpolator(this.g);
        valueAnimator1.setDuration(((long)this.e));
        valueAnimator1.addUpdateListener(new X4.b(this, 7));
        this.q = valueAnimator1;
        valueAnimator1.addListener(new k(this));
        this.p = (AccessibilityManager)this.c.getSystemService("accessibility");
    }

    @Override  // v5.r
    public final void n() {
        AutoCompleteTextView autoCompleteTextView0 = this.h;
        if(autoCompleteTextView0 != null) {
            autoCompleteTextView0.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void o(boolean z) {
        if(this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    @Override  // v5.r
    public void onEditTextAttached(EditText editText0) {
        if(!(editText0 instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        this.h = (AutoCompleteTextView)editText0;
        ((AutoCompleteTextView)editText0).setOnTouchListener(new F9.r(this, 5));
        this.h.setOnDismissListener(new v5.j(this));
        this.h.setThreshold(0);
        TextInputLayout textInputLayout0 = this.a;
        textInputLayout0.setErrorIconDrawable(null);
        if(!z.u(editText0) && this.p.isTouchExplorationEnabled()) {
            G0.setImportantForAccessibility(this.d, 2);
        }
        textInputLayout0.setEndIconVisible(true);
    }

    @Override  // v5.r
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        if(!z.u(this.h)) {
            u0.setClassName(Spinner.class.getName());
        }
        if(u0.isShowingHintText()) {
            u0.setHintText(null);
        }
    }

    @Override  // v5.r
    @SuppressLint({"WrongConstant"})
    public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        if(this.p.isEnabled() && !z.u(this.h)) {
            boolean z = accessibilityEvent0.getEventType() == 0x8000 && this.n && !this.h.isPopupShowing();
            if(accessibilityEvent0.getEventType() == 1 || z) {
                this.p();
                this.m = true;
                this.o = System.currentTimeMillis();
            }
        }
    }

    public final void p() {
        if(this.h == null) {
            return;
        }
        long v = System.currentTimeMillis() - this.o;
        if(Long.compare(v, 0L) < 0 || v > 300L) {
            this.m = false;
        }
        if(!this.m) {
            this.o(!this.n);
            if(this.n) {
                this.h.requestFocus();
                this.h.showDropDown();
                return;
            }
            this.h.dismissDropDown();
            return;
        }
        this.m = false;
    }
}

