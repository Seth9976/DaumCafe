package androidx.glance.semantics;

import U7.l;
import androidx.glance.y;

public abstract class b {
    public static final y semantics(y y0, l l0) {
        SemanticsConfiguration semanticsConfiguration0 = new SemanticsConfiguration();
        l0.invoke(semanticsConfiguration0);
        return y0.then(new a(semanticsConfiguration0));
    }
}

