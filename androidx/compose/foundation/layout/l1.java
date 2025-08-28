package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;

public final class l1 extends E0 {
    public final p1 c;

    public l1(p1 p10) {
        super(null);
        this.c = p10;
    }

    @Override  // androidx.compose.foundation.layout.E0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.foundation.layout.E0
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.foundation.layout.E0
    public p1 calculateInsets(p1 p10) {
        return t1.union(this.c, p10);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l1 ? A.areEqual(((l1)object0).c, this.c) : false;
    }

    @Override  // androidx.compose.foundation.layout.E0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.foundation.layout.E0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // androidx.compose.foundation.layout.E0
    public w then(w w0) {
        return super.then(w0);
    }
}

