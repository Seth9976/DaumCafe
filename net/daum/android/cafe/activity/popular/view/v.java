package net.daum.android.cafe.activity.popular.view;

import U7.l;
import androidx.lifecycle.Y;
import kotlin.h;
import kotlin.jvm.internal.A;

public final class v implements Y, kotlin.jvm.internal.v {
    public final l b;

    public v(l l0) {
        A.checkNotNullParameter(l0, "function");
        super();
        this.b = l0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof Y) || !(object0 instanceof kotlin.jvm.internal.v) ? false : A.areEqual(this.getFunctionDelegate(), ((kotlin.jvm.internal.v)object0).getFunctionDelegate());
    }

    @Override  // kotlin.jvm.internal.v
    public final h getFunctionDelegate() {
        return this.b;
    }

    @Override
    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        this.b.invoke(object0);
    }
}

