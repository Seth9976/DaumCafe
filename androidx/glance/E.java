package androidx.glance;

import U7.l;
import U7.p;
import androidx.glance.layout.j;
import kotlin.jvm.internal.s;

public final class e implements f {
    public static final int $stable;
    public final B a;
    public final int b;
    public final k c;

    public e(B b0, int v, k k0, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = j.Companion.getFillBounds-Ae3V0ko();
        }
        if((v1 & 4) != 0) {
            k0 = null;
        }
        this(b0, v, k0, null);
    }

    public e(B b0, int v, k k0, s s0) {
        super();
        this.a = b0;
        this.b = v;
        this.c = k0;
    }

    @Override  // androidx.glance.f
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.glance.f
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.glance.f
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.glance.f
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final k getColorFilter() {
        return this.c;
    }

    public final int getContentScale-Ae3V0ko() {
        return this.b;
    }

    public final B getImageProvider() {
        return this.a;
    }

    @Override  // androidx.glance.f
    public y then(y y0) {
        return super.then(y0);
    }

    @Override
    public String toString() {
        return "BackgroundModifier(colorFilter=" + this.c + ", imageProvider=" + this.a + ", contentScale=" + j.toString-impl(this.b) + ')';
    }
}

