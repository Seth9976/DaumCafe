package v5;

import G0.g;
import G0.u;
import android.content.Context;
import android.text.Editable;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

public abstract class r {
    public final TextInputLayout a;
    public final q b;
    public final Context c;
    public final CheckableImageButton d;

    public r(q q0) {
        super();
        this.a = q0.b;
        this.b = q0;
        this.c = q0.getContext();
        this.d = q0.h;
    }

    public void a() {
    }

    public void afterEditTextChanged(Editable editable0) {
    }

    public int b() {
        return 0;
    }

    public int c() {
        return 0;
    }

    public View.OnFocusChangeListener d() {
        return null;
    }

    public View.OnClickListener e() {
        return null;
    }

    public View.OnFocusChangeListener f() {
        return null;
    }

    public boolean g(int v) {
        return true;
    }

    public g getTouchExplorationStateChangeListener() {
        return null;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return this instanceof l;
    }

    public boolean j() {
        return false;
    }

    public void k(boolean z) {
    }

    public final void l() {
        this.b.f(false);
    }

    public void m() {
    }

    public void n() {
    }

    public void onEditTextAttached(EditText editText0) {
    }

    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
    }

    public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }
}

