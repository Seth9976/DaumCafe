package v5;

import O4.e;
import O4.j;
import android.text.method.PasswordTransformationMethod;
import android.view.View.OnClickListener;
import android.widget.EditText;

public final class y extends r {
    public final int e;
    public EditText f;
    public final a g;

    public y(q q0, int v) {
        super(q0);
        this.e = e.design_password_eye;
        this.g = new a(this, 2);
        if(v != 0) {
            this.e = v;
        }
    }

    @Override  // v5.r
    public final void a() {
        this.l();
    }

    @Override  // v5.r
    public final int b() {
        return j.password_toggle_content_description;
    }

    @Override  // v5.r
    public final int c() {
        return this.e;
    }

    @Override  // v5.r
    public final View.OnClickListener e() {
        return this.g;
    }

    @Override  // v5.r
    public final boolean i() {
        return true;
    }

    @Override  // v5.r
    public final boolean j() {
        return this.f == null || !(this.f.getTransformationMethod() instanceof PasswordTransformationMethod) ? 1 : 0;
    }

    @Override  // v5.r
    public final void m() {
        EditText editText0 = this.f;
        if(editText0 != null) {
            switch(editText0.getInputType()) {
                case 16: 
                case 0x80: 
                case 0x90: 
                case 0xE0: {
                    this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    break;
                }
            }
        }
    }

    @Override  // v5.r
    public final void n() {
        EditText editText0 = this.f;
        if(editText0 != null) {
            editText0.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override  // v5.r
    public final void onEditTextAttached(EditText editText0) {
        this.f = editText0;
        this.l();
    }
}

