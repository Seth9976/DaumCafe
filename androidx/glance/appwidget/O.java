package androidx.glance.appwidget;

import androidx.glance.layout.c;
import androidx.glance.layout.e;
import kotlin.jvm.internal.s;

public final class o {
    public static final int $stable;
    public final LayoutType a;
    public final int b;
    public final int c;

    public o(LayoutType layoutType0, int v, int v1, s s0) {
        super();
        this.a = layoutType0;
        this.b = v;
        this.c = v1;
    }

    public final LayoutType component1() {
        return this.a;
    }

    public final int component2-PGIyAqw() {
        return this.b;
    }

    public final int component3-mnfRV0w() {
        return this.c;
    }

    public final o copy-vmlqhMs(LayoutType layoutType0, int v, int v1) {
        return new o(layoutType0, v, v1, null);
    }

    public static o copy-vmlqhMs$default(o o0, LayoutType layoutType0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            layoutType0 = o0.a;
        }
        if((v2 & 2) != 0) {
            v = o0.b;
        }
        if((v2 & 4) != 0) {
            v1 = o0.c;
        }
        return o0.copy-vmlqhMs(layoutType0, v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(this.a != ((o)object0).a) {
            return false;
        }
        return c.equals-impl0(this.b, ((o)object0).b) ? e.equals-impl0(this.c, ((o)object0).c) : false;
    }

    public final int getHorizontalAlignment-PGIyAqw() {
        return this.b;
    }

    public final LayoutType getType() {
        return this.a;
    }

    public final int getVerticalAlignment-mnfRV0w() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.c) + (c.hashCode-impl(this.b) + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "BoxChildSelector(type=" + this.a + ", horizontalAlignment=" + c.toString-impl(this.b) + ", verticalAlignment=" + e.toString-impl(this.c) + ')';
    }
}

