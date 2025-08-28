package v;

import androidx.lifecycle.Y;

public final class m implements Y {
    public final z b;

    public m(z z0) {
        super();
        this.b = z0;
    }

    public void onChanged(Boolean boolean0) {
        if(boolean0.booleanValue()) {
            z z0 = this.b;
            if(z0.h()) {
                z0.j();
            }
            else {
                Q q0 = z0.c;
                CharSequence charSequence0 = q0.l;
                if(charSequence0 == null) {
                    charSequence0 = q0.g == null ? null : q0.g.getNegativeButtonText();
                }
                if(charSequence0 == null) {
                    charSequence0 = z0.getString(m0.default_error_msg);
                }
                z0.k(13, charSequence0);
                z0.f(2);
            }
            z0.c.e(false);
        }
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((Boolean)object0));
    }
}

