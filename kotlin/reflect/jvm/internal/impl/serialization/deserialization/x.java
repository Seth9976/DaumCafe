package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class x {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final String e;
    public final c f;

    public x(Object object0, Object object1, Object object2, Object object3, String s, c c0) {
        A.checkNotNullParameter(s, "filePath");
        A.checkNotNullParameter(c0, "classId");
        super();
        this.a = object0;
        this.b = object1;
        this.c = object2;
        this.d = object3;
        this.e = s;
        this.f = c0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(!A.areEqual(this.a, ((x)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((x)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((x)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((x)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((x)object0).e) ? A.areEqual(this.f, ((x)object0).f) : false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        Object object0 = this.d;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return this.f.hashCode() + j0.e((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v) * 0x1F, 0x1F, this.e);
    }

    @Override
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.a + ", compilerVersion=" + this.b + ", languageVersion=" + this.c + ", expectedVersion=" + this.d + ", filePath=" + this.e + ", classId=" + this.f + ')';
    }
}

