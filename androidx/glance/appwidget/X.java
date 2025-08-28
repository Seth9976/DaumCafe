package androidx.glance.appwidget;

import androidx.compose.animation.j0;
import androidx.glance.layout.c;
import androidx.glance.layout.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class x {
    public static final int $stable;
    public final LayoutType a;
    public final int b;
    public final c c;
    public final e d;

    public x(LayoutType layoutType0, int v, c c0, e e0, int v1, s s0) {
        this(layoutType0, v, ((v1 & 4) == 0 ? c0 : null), ((v1 & 8) == 0 ? e0 : null), null);
    }

    public x(LayoutType layoutType0, int v, c c0, e e0, s s0) {
        super();
        this.a = layoutType0;
        this.b = v;
        this.c = c0;
        this.d = e0;
    }

    public final LayoutType component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final c component3-Y9TK7ig() {
        return this.c;
    }

    public final e component4-TcxAxEM() {
        return this.d;
    }

    public final x copy-4Me4wgM(LayoutType layoutType0, int v, c c0, e e0) {
        return new x(layoutType0, v, c0, e0, null);
    }

    public static x copy-4Me4wgM$default(x x0, LayoutType layoutType0, int v, c c0, e e0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            layoutType0 = x0.a;
        }
        if((v1 & 2) != 0) {
            v = x0.b;
        }
        if((v1 & 4) != 0) {
            c0 = x0.c;
        }
        if((v1 & 8) != 0) {
            e0 = x0.d;
        }
        return x0.copy-4Me4wgM(layoutType0, v, c0, e0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(this.a != ((x)object0).a) {
            return false;
        }
        if(this.b != ((x)object0).b) {
            return false;
        }
        return A.areEqual(this.c, ((x)object0).c) ? A.areEqual(this.d, ((x)object0).d) : false;
    }

    public final c getHorizontalAlignment-Y9TK7ig() {
        return this.c;
    }

    public final int getNumChildren() {
        return this.b;
    }

    public final LayoutType getType() {
        return this.a;
    }

    public final e getVerticalAlignment-TcxAxEM() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F);
        int v1 = 0;
        int v2 = this.c == null ? 0 : c.hashCode-impl(this.c.unbox-impl());
        e e0 = this.d;
        if(e0 != null) {
            v1 = e.hashCode-impl(e0.unbox-impl());
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "ContainerSelector(type=" + this.a + ", numChildren=" + this.b + ", horizontalAlignment=" + this.c + ", verticalAlignment=" + this.d + ')';
    }
}

