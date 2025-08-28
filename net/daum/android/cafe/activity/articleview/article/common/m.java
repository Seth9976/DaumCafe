package net.daum.android.cafe.activity.articleview.article.common;

import U7.l;
import androidx.lifecycle.Y;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;

public final class m implements Y, v {
    public final l b;

    public m(l l0) {
        A.checkNotNullParameter(l0, "function");
        super();
        this.b = l0;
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

