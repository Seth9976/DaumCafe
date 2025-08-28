package coil.size;

import kotlin.jvm.internal.A;

public final class j {
    public static final i Companion;
    public static final j ORIGINAL;
    public final e a;
    public final e b;

    static {
        j.Companion = new i(null);
        j.ORIGINAL = new j(d.INSTANCE, d.INSTANCE);
    }

    public j(e e0, e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public final e component1() {
        return this.a;
    }

    public final e component2() {
        return this.b;
    }

    public final j copy(e e0, e e1) {
        return new j(e0, e1);
    }

    public static j copy$default(j j0, e e0, e e1, int v, Object object0) {
        if((v & 1) != 0) {
            e0 = j0.a;
        }
        if((v & 2) != 0) {
            e1 = j0.b;
        }
        return j0.copy(e0, e1);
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

    public final e getHeight() {
        return this.b;
    }

    public final e getWidth() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ')';
    }
}

