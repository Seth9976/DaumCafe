package androidx.glance;

import f1.a;
import kotlin.jvm.internal.A;

public final class h {
    public static final int $stable;
    public final a a;
    public final a b;

    public h(a a0, a a1) {
        super();
        this.a = a0;
        this.b = a1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(h.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.ButtonColors");
        return A.areEqual(this.a, ((h)object0).a) ? A.areEqual(this.b, ((h)object0).b) : false;
    }

    public final a getBackgroundColor() {
        return this.a;
    }

    public final a getContentColor() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }
}

