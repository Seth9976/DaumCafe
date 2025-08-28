package androidx.glance.appwidget;

import U7.l;
import U7.p;
import androidx.glance.layout.f;
import androidx.glance.x;
import androidx.glance.y;

public final class a implements x {
    public static final int $stable;
    public final f a;

    public a(f f0) {
        super();
        this.a = f0;
    }

    @Override  // androidx.glance.x
    public boolean all(l l0) {
        return x.super.all(l0);
    }

    @Override  // androidx.glance.x
    public boolean any(l l0) {
        return x.super.any(l0);
    }

    @Override  // androidx.glance.x
    public Object foldIn(Object object0, p p0) {
        return x.super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.x
    public Object foldOut(Object object0, p p0) {
        return x.super.foldOut(object0, p0);
    }

    public final f getAlignment() {
        return this.a;
    }

    @Override  // androidx.glance.x
    public y then(y y0) {
        return super.then(y0);
    }
}

