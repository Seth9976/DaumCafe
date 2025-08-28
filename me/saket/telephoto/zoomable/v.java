package me.saket.telephoto.zoomable;

import kotlin.jvm.internal.A;
import me.saket.telephoto.subsamplingimage.e;
import me.saket.telephoto.subsamplingimage.m;

public final class v implements s {
    public static final int $stable;
    public final m a;
    public final e b;

    public v(m m0, e e0) {
        A.checkNotNullParameter(m0, "source");
        A.checkNotNullParameter(e0, "imageOptions");
        super();
        this.a = m0;
        this.b = e0;
    }

    public v(m m0, e e0, int v, kotlin.jvm.internal.s s0) {
        if((v & 2) != 0) {
            e0 = e.Companion.getDefault();
        }
        this(m0, e0);
    }

    public final m component1() {
        return this.a;
    }

    public final e component2() {
        return this.b;
    }

    public final v copy(m m0, e e0) {
        A.checkNotNullParameter(m0, "source");
        A.checkNotNullParameter(e0, "imageOptions");
        return new v(m0, e0);
    }

    public static v copy$default(v v0, m m0, e e0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            m0 = v0.a;
        }
        if((v1 & 2) != 0) {
            e0 = v0.b;
        }
        return v0.copy(m0, e0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return A.areEqual(this.a, ((v)object0).a) ? A.areEqual(this.b, ((v)object0).b) : false;
    }

    public final e getImageOptions() {
        return this.b;
    }

    public final m getSource() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "SubSamplingDelegate(source=" + this.a + ", imageOptions=" + this.b + ")";
    }
}

