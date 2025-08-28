package v;

import androidx.lifecycle.Y;

public final class k implements Y {
    public final z b;

    public k(z z0) {
        super();
        this.b = z0;
    }

    public void onChanged(CharSequence charSequence0) {
        if(charSequence0 != null) {
            z z0 = this.b;
            if(z0.i()) {
                z0.n(charSequence0);
            }
            z0.c.b(null);
        }
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        this.onChanged(((CharSequence)object0));
    }
}

