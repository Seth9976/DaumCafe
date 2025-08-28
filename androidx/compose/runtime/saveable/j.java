package androidx.compose.runtime.saveable;

import U7.l;
import U7.p;

public final class j implements i {
    public final p a;
    public final l b;

    public j(p p0, l l0) {
        super();
        this.a = p0;
        this.b = l0;
    }

    @Override  // androidx.compose.runtime.saveable.i
    public Object restore(Object object0) {
        return this.b.invoke(object0);
    }

    @Override  // androidx.compose.runtime.saveable.i
    public Object save(androidx.compose.runtime.saveable.l l0, Object object0) {
        return this.a.invoke(l0, object0);
    }
}

