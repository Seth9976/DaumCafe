package com.kakao.adfit.n;

import U7.l;
import X7.e;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class u extends e {
    private final l a;

    public u(boolean z, l l0) {
        A.checkNotNullParameter(l0, "onChanged");
        super(Boolean.valueOf(z));
        this.a = l0;
    }

    public void a(z z0, boolean z1, boolean z2) {
        A.checkNotNullParameter(z0, "property");
        this.a.invoke(Boolean.valueOf(z2));
    }

    @Override  // X7.e
    public void afterChange(z z0, Object object0, Object object1) {
        this.a(z0, ((Boolean)object0).booleanValue(), ((Boolean)object1).booleanValue());
    }

    public boolean b(z z0, boolean z1, boolean z2) {
        A.checkNotNullParameter(z0, "property");
        return z1 != z2;
    }

    @Override  // X7.e
    public boolean beforeChange(z z0, Object object0, Object object1) {
        return this.b(z0, ((Boolean)object0).booleanValue(), ((Boolean)object1).booleanValue());
    }
}

