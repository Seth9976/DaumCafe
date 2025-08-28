package net.daum.android.cafe.activity.cafe.home.edit;

import Ac.c;
import androidx.lifecycle.Y;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;

public final class j implements Y, v {
    public final c b;

    public j(c c0) {
        A.checkNotNullParameter(c0, "function");
        super();
        this.b = c0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof Y) || !(object0 instanceof v) ? false : A.areEqual(this.getFunctionDelegate(), ((v)object0).getFunctionDelegate());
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

