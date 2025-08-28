package net.daum.android.cafe.activity.image;

import androidx.lifecycle.Y;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;

public final class i implements Y, v {
    public final o b;

    public i(o o0) {
        A.checkNotNullParameter(o0, "function");
        super();
        this.b = o0;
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

