package androidx.compose.foundation.text.selection;

import O.i;
import U7.a;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;

public final class w implements k, v {
    public final a b;

    public w(a a0) {
        super();
        this.b = a0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof k) || !(object0 instanceof v) ? false : A.areEqual(this.getFunctionDelegate(), ((v)object0).getFunctionDelegate());
    }

    @Override  // kotlin.jvm.internal.v
    public final h getFunctionDelegate() {
        return this.b;
    }

    @Override
    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }

    @Override  // androidx.compose.foundation.text.selection.k
    public final long provide-F1C5BW0() {
        return ((i)this.b.invoke()).unbox-impl();
    }
}

