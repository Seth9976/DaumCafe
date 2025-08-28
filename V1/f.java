package v1;

import kotlin.jvm.internal.A;

public final class f {
    public final a a;

    public f(a a0) {
        A.checkNotNullParameter(a0, "customAudience");
        super();
        this.a = a0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final a getCustomAudience() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "JoinCustomAudience: customAudience=" + this.a;
    }
}

