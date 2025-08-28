package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class e {
    public final c a;
    public final c b;
    public final c c;

    public e(c c0, c c1, c c2) {
        A.checkNotNullParameter(c0, "javaClass");
        A.checkNotNullParameter(c1, "kotlinReadOnly");
        A.checkNotNullParameter(c2, "kotlinMutable");
        super();
        this.a = c0;
        this.b = c1;
        this.c = c2;
    }

    public final c component1() {
        return this.a;
    }

    public final c component2() {
        return this.b;
    }

    public final c component3() {
        return this.c;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((e)object0).b) ? A.areEqual(this.c, ((e)object0).c) : false;
    }

    public final c getJavaClass() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.a + ", kotlinReadOnly=" + this.b + ", kotlinMutable=" + this.c + ')';
    }
}

