package androidx.databinding;

import androidx.lifecycle.F;
import java.lang.ref.ReferenceQueue;

public final class V extends n implements B {
    public final Z b;

    public V(W w0, int v, ReferenceQueue referenceQueue0) {
        super();
        this.b = new Z(w0, v, this, referenceQueue0);
    }

    public void addListener(o o0) {
        o0.addOnPropertyChangedCallback(this);
    }

    @Override  // androidx.databinding.B
    public void addListener(Object object0) {
        this.addListener(((o)object0));
    }

    @Override  // androidx.databinding.B
    public Z getListener() {
        return this.b;
    }

    @Override  // androidx.databinding.n
    public void onPropertyChanged(o o0, int v) {
        Z z0 = this.b;
        W w0 = z0.a();
        if(w0 == null) {
            return;
        }
        if(((o)z0.getTarget()) != o0) {
            return;
        }
        w0.handleFieldChange(z0.b, o0, v);
    }

    public void removeListener(o o0) {
        o0.removeOnPropertyChangedCallback(this);
    }

    @Override  // androidx.databinding.B
    public void removeListener(Object object0) {
        this.removeListener(((o)object0));
    }

    @Override  // androidx.databinding.B
    public void setLifecycleOwner(F f0) {
    }
}

