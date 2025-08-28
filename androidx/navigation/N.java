package androidx.navigation;

import kotlin.jvm.internal.A;

public final class n {
    public final l a;
    public t0 b;
    public boolean c;
    public Object d;
    public boolean e;

    public n() {
        super();
        this.a = new l();
    }

    public final m build() {
        return this.a.build();
    }

    public final Object getDefaultValue() {
        return this.d;
    }

    public final boolean getNullable() {
        return this.c;
    }

    public final t0 getType() {
        t0 t00 = this.b;
        if(t00 == null) {
            throw new IllegalStateException("NavType has not been set on this builder.");
        }
        return t00;
    }

    public final boolean getUnknownDefaultValuePresent$navigation_common_release() {
        return this.e;
    }

    public final void setDefaultValue(Object object0) {
        this.d = object0;
        this.a.setDefaultValue(object0);
    }

    public final void setNullable(boolean z) {
        this.c = z;
        this.a.setIsNullable(z);
    }

    public final void setType(t0 t00) {
        A.checkNotNullParameter(t00, "value");
        this.b = t00;
        this.a.setType(t00);
    }

    public final void setUnknownDefaultValuePresent$navigation_common_release(boolean z) {
        this.e = z;
        this.a.setUnknownDefaultValuePresent$navigation_common_release(z);
    }
}

