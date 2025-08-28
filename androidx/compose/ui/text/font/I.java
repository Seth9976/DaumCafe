package androidx.compose.ui.text.font;

import kotlin.jvm.internal.A;

public final class i {
    public static final int $stable = 8;
    public final q a;
    public final Object b;

    public i(q q0, Object object0) {
        super();
        this.a = q0;
        this.b = object0;
    }

    public final q component1() {
        return this.a;
    }

    public final Object component2() {
        return this.b;
    }

    public final i copy(q q0, Object object0) {
        return new i(q0, object0);
    }

    public static i copy$default(i i0, q q0, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            q0 = i0.a;
        }
        if((v & 2) != 0) {
            object0 = i0.b;
        }
        return i0.copy(q0, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return A.areEqual(this.a, ((i)object0).a) ? A.areEqual(this.b, ((i)object0).b) : false;
    }

    public final q getFont() {
        return this.a;
    }

    public final Object getLoaderKey() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    @Override
    public String toString() {
        return "Key(font=" + this.a + ", loaderKey=" + this.b + ')';
    }
}

