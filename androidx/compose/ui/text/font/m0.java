package androidx.compose.ui.text.font;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m0 {
    public static final int $stable = 8;
    public final t a;
    public final T b;
    public final int c;
    public final int d;
    public final Object e;

    public m0(t t0, T t1, int v, int v1, Object object0, s s0) {
        super();
        this.a = t0;
        this.b = t1;
        this.c = v;
        this.d = v1;
        this.e = object0;
    }

    public final t component1() {
        return this.a;
    }

    public final T component2() {
        return this.b;
    }

    public final int component3-_-LCdwA() {
        return this.c;
    }

    public final int component4-GVVA2EU() {
        return this.d;
    }

    public final Object component5() {
        return this.e;
    }

    public final m0 copy-e1PVR60(t t0, T t1, int v, int v1, Object object0) {
        return new m0(t0, t1, v, v1, object0, null);
    }

    public static m0 copy-e1PVR60$default(m0 m00, t t0, T t1, int v, int v1, Object object0, int v2, Object object1) {
        if((v2 & 1) != 0) {
            t0 = m00.a;
        }
        if((v2 & 2) != 0) {
            t1 = m00.b;
        }
        if((v2 & 4) != 0) {
            v = m00.c;
        }
        if((v2 & 8) != 0) {
            v1 = m00.d;
        }
        if((v2 & 16) != 0) {
            object0 = m00.e;
        }
        return m00.copy-e1PVR60(t0, t1, v, v1, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((m0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((m0)object0).b)) {
            return false;
        }
        if(!H.equals-impl0(this.c, ((m0)object0).c)) {
            return false;
        }
        return J.equals-impl0(this.d, ((m0)object0).d) ? A.areEqual(this.e, ((m0)object0).e) : false;
    }

    public final t getFontFamily() {
        return this.a;
    }

    public final int getFontStyle-_-LCdwA() {
        return this.c;
    }

    public final int getFontSynthesis-GVVA2EU() {
        return this.d;
    }

    public final T getFontWeight() {
        return this.b;
    }

    public final Object getResourceLoaderCacheKey() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b.hashCode();
        int v3 = H.hashCode-impl(this.c);
        int v4 = J.hashCode-impl(this.d);
        Object object0 = this.e;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return (v4 + (v3 + (v2 + v1 * 0x1F) * 0x1F) * 0x1F) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.a + ", fontWeight=" + this.b + ", fontStyle=" + H.toString-impl(this.c) + ", fontSynthesis=" + J.toString-impl(this.d) + ", resourceLoaderCacheKey=" + this.e + ')';
    }
}

