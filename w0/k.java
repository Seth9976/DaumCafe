package W0;

import V0.u;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

public final class k extends j {
    public final i a;

    public k(TextView textView0) {
        super();
        this.a = new i(textView0);
    }

    @Override  // W0.j
    public final InputFilter[] a(InputFilter[] arr_inputFilter) {
        return u.isConfigured() ? this.a.a(arr_inputFilter) : arr_inputFilter;
    }

    @Override  // W0.j
    public final void b(boolean z) {
        if(!u.isConfigured()) {
            return;
        }
        this.a.b(z);
    }

    @Override  // W0.j
    public final void c(boolean z) {
        i i0 = this.a;
        if(!u.isConfigured()) {
            i0.c = z;
            return;
        }
        i0.c(z);
    }

    @Override  // W0.j
    public final void d() {
        if(!u.isConfigured()) {
            return;
        }
        this.a.d();
    }

    @Override  // W0.j
    public final TransformationMethod e(TransformationMethod transformationMethod0) {
        return u.isConfigured() ? this.a.e(transformationMethod0) : transformationMethod0;
    }

    @Override  // W0.j
    public boolean isEnabled() {
        return this.a.isEnabled();
    }
}

