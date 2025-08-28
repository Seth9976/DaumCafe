package androidx.compose.ui.focus;

import U7.l;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;

public final class s implements x, v {
    public final l b;

    public s(l l0) {
        super();
        this.b = l0;
    }

    @Override  // androidx.compose.ui.focus.x
    public final void apply(FocusProperties focusProperties0) {
        this.b.invoke(focusProperties0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof x) || !(object0 instanceof v) ? false : A.areEqual(this.getFunctionDelegate(), ((v)object0).getFunctionDelegate());
    }

    @Override  // kotlin.jvm.internal.v
    public final h getFunctionDelegate() {
        return this.b;
    }

    @Override
    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }
}

