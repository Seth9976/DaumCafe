package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class b {
    public final d a;
    public final d b;
    public final i c;
    public final d d;

    static {
        new a(null);
        A.checkNotNullExpressionValue(d.topLevel(k.LOCAL), "topLevel(LOCAL_NAME)");
    }

    public b(d d0, d d1, i i0, d d2) {
        A.checkNotNullParameter(d0, "packageName");
        A.checkNotNullParameter(i0, "callableName");
        super();
        this.a = d0;
        this.b = d1;
        this.c = i0;
        this.d = d2;
    }

    public b(d d0, d d1, i i0, d d2, int v, s s0) {
        if((v & 8) != 0) {
            d2 = null;
        }
        this(d0, d1, i0, d2);
    }

    public b(d d0, i i0) {
        A.checkNotNullParameter(d0, "packageName");
        A.checkNotNullParameter(i0, "callableName");
        this(d0, null, i0, null, 8, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(!A.areEqual(this.a, ((b)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((b)object0).c) ? A.areEqual(this.d, ((b)object0).d) : false;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c.hashCode();
        d d0 = this.d;
        if(d0 != null) {
            v1 = d0.hashCode();
        }
        return (v3 + (v * 0x1F + v2) * 0x1F) * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = this.a.asString();
        A.checkNotNullExpressionValue(s, "packageName.asString()");
        stringBuilder0.append(N.replace$default(s, '.', '/', false, 4, null));
        stringBuilder0.append("/");
        d d0 = this.b;
        if(d0 != null) {
            stringBuilder0.append(d0);
            stringBuilder0.append(".");
        }
        stringBuilder0.append(this.c);
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }
}

