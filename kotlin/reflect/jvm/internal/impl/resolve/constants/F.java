package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class f {
    public final c a;
    public final int b;

    public f(c c0, int v) {
        A.checkNotNullParameter(c0, "classId");
        super();
        this.a = c0;
        this.b = v;
    }

    public final c component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return A.areEqual(this.a, ((f)object0).a) ? this.b == ((f)object0).b : false;
    }

    public final int getArrayNestedness() {
        return this.b;
    }

    public final c getClassId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v1 = 0; true; ++v1) {
            int v2 = this.b;
            if(v1 >= v2) {
                break;
            }
            stringBuilder0.append("kotlin/Array<");
        }
        stringBuilder0.append(this.a);
        for(int v = 0; v < v2; ++v) {
            stringBuilder0.append(">");
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }
}

