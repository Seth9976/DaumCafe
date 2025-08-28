package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public final class e {
    public final String a;
    public final Long b;

    public e(String s, Long long0) {
        A.checkNotNullParameter(s, "key");
        super();
        this.a = s;
        this.b = long0;
    }

    public e(String s, boolean z) {
        A.checkNotNullParameter(s, "key");
        this(s, ((long)(z ? 1L : 0L)));
    }

    public final String component1() {
        return this.a;
    }

    public final Long component2() {
        return this.b;
    }

    public final e copy(String s, Long long0) {
        A.checkNotNullParameter(s, "key");
        return new e(s, long0);
    }

    public static e copy$default(e e0, String s, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            s = e0.a;
        }
        if((v & 2) != 0) {
            long0 = e0.b;
        }
        return e0.copy(s, long0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    public final String getKey() {
        return this.a;
    }

    public final Long getValue() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Preference(key=" + this.a + ", value=" + this.b + ')';
    }
}

