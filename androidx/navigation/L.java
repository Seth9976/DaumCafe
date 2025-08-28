package androidx.navigation;

import kotlin.jvm.internal.A;

public final class l {
    public t0 a;
    public boolean b;
    public Object c;
    public boolean d;
    public boolean e;

    public l() {
        super();
    }

    public final m build() {
        t0 t00 = this.a;
        if(t00 == null) {
            t00 = t0.Companion.inferFromValueType(this.c);
            A.checkNotNull(t00, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        }
        return new m(t00, this.b, this.c, this.d, this.e);
    }

    public final l setDefaultValue(Object object0) {
        this.c = object0;
        this.d = true;
        return this;
    }

    public final l setIsNullable(boolean z) {
        this.b = z;
        return this;
    }

    public final l setType(t0 t00) {
        A.checkNotNullParameter(t00, "type");
        this.a = t00;
        return this;
    }

    public final l setUnknownDefaultValuePresent$navigation_common_release(boolean z) {
        this.e = z;
        return this;
    }
}

