package me.saket.telephoto.subsamplingimage.internal;

import java.util.Map;
import kotlin.jvm.internal.A;

public final class j {
    public static final i Companion;
    public final h a;
    public final Map b;

    static {
        j.Companion = new i(null);
    }

    public j(h h0, Map map0) {
        A.checkNotNullParameter(h0, "base");
        A.checkNotNullParameter(map0, "foreground");
        super();
        this.a = h0;
        this.b = map0;
    }

    public final h component1() {
        return this.a;
    }

    public final Map component2() {
        return this.b;
    }

    public final j copy(h h0, Map map0) {
        A.checkNotNullParameter(h0, "base");
        A.checkNotNullParameter(map0, "foreground");
        return new j(h0, map0);
    }

    public static j copy$default(j j0, h h0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = j0.a;
        }
        if((v & 2) != 0) {
            map0 = j0.b;
        }
        return j0.copy(h0, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.a, ((j)object0).a) ? A.areEqual(this.b, ((j)object0).b) : false;
    }

    public final h getBase() {
        return this.a;
    }

    public final Map getForeground() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "BitmapRegionTileGrid(base=" + this.a + ", foreground=" + this.b + ")";
    }
}

