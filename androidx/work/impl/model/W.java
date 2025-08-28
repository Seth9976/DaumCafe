package androidx.work.impl.model;

import B.e;
import kotlin.jvm.internal.A;

public final class w {
    public final String a;
    public final int b;

    public w(String s, int v) {
        A.checkNotNullParameter(s, "workSpecId");
        super();
        this.a = s;
        this.b = v;
    }

    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final w copy(String s, int v) {
        A.checkNotNullParameter(s, "workSpecId");
        return new w(s, v);
    }

    public static w copy$default(w w0, String s, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = w0.a;
        }
        if((v1 & 2) != 0) {
            v = w0.b;
        }
        return w0.copy(s, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        return A.areEqual(this.a, ((w)object0).a) ? this.b == ((w)object0).b : false;
    }

    public final int getGeneration() {
        return this.b;
    }

    public final String getWorkSpecId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WorkGenerationalId(workSpecId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", generation=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

