package W1;

import X1.b;
import X1.d;
import androidx.lifecycle.V;
import androidx.lifecycle.Y;
import u.a;

public final class n implements Y {
    public Object b;
    public final b c;
    public final Object d;
    public final a e;
    public final V f;

    public n(b b0, Object object0, a a0, V v0) {
        super();
        this.c = b0;
        this.d = object0;
        this.e = a0;
        this.f = v0;
        this.b = null;
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        m m0 = new m(this, object0);
        ((d)this.c).executeOnTaskThread(m0);
    }
}

