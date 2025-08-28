package net.daum.android.cafe.v5.di.components.homemain;

import I7.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.t;
import net.daum.android.cafe.v5.di.M0;
import net.daum.android.cafe.v;
import r7.b;

public final class c implements b {
    public static final int $stable = 8;
    public final a b;
    public net.daum.android.cafe.v5.di.components.homemain.b c;

    public c(a a0) {
        A.checkNotNullParameter(a0, "componentProvider");
        super();
        this.b = a0;
        this.c = ((t)(((net.daum.android.cafe.v5.di.components.homemain.a)a0.get()))).build();
    }

    public final void clear() {
        Object object0 = i7.a.get(this, M0.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        ((v)(((M0)object0))).viewModelStoreOwner().clear();
    }

    @Override  // r7.b
    public Object generatedComponent() {
        return this.generatedComponent();
    }

    public net.daum.android.cafe.v5.di.components.homemain.b generatedComponent() {
        return this.c;
    }

    public final void rebuildComponent() {
        this.clear();
        this.c = ((t)(((net.daum.android.cafe.v5.di.components.homemain.a)this.b.get()))).build();
    }

    public final d viewModelStoreOwner() {
        Object object0 = i7.a.get(this, M0.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return ((v)(((M0)object0))).viewModelStoreOwner();
    }
}

