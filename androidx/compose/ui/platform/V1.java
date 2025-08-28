package androidx.compose.ui.platform;

import kotlin.jvm.internal.A;

public final class v1 {
    public static final int $stable = 8;
    public final String a;
    public final Object b;

    public v1(String s, Object object0) {
        super();
        this.a = s;
        this.b = object0;
    }

    public final String component1() {
        return this.a;
    }

    public final Object component2() {
        return this.b;
    }

    public final v1 copy(String s, Object object0) {
        return new v1(s, object0);
    }

    public static v1 copy$default(v1 v10, String s, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            s = v10.a;
        }
        if((v & 2) != 0) {
            object0 = v10.b;
        }
        return v10.copy(s, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v1)) {
            return false;
        }
        return A.areEqual(this.a, ((v1)object0).a) ? A.areEqual(this.b, ((v1)object0).b) : false;
    }

    public final String getName() {
        return this.a;
    }

    public final Object getValue() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    @Override
    public String toString() {
        return "ValueElement(name=" + this.a + ", value=" + this.b + ')';
    }
}

