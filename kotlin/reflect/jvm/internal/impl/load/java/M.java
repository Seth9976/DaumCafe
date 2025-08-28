package kotlin.reflect.jvm.internal.impl.load.java;

import i8.g;
import java.util.Arrays;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class m {
    public final c a;
    public final byte[] b;
    public final g c;

    public m(c c0, byte[] arr_b, g g0) {
        A.checkNotNullParameter(c0, "classId");
        super();
        this.a = c0;
        this.b = arr_b;
        this.c = g0;
    }

    public m(c c0, byte[] arr_b, g g0, int v, s s0) {
        if((v & 2) != 0) {
            arr_b = null;
        }
        if((v & 4) != 0) {
            g0 = null;
        }
        this(c0, arr_b, g0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(!A.areEqual(this.a, ((m)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((m)object0).b) ? A.areEqual(this.c, ((m)object0).c) : false;
    }

    public final c getClassId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : Arrays.hashCode(this.b);
        g g0 = this.c;
        if(g0 != null) {
            v1 = g0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "Request(classId=" + this.a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.b) + ", outerClass=" + this.c + ')';
    }
}

