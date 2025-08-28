package androidx.datastore.preferences.core;

import kotlin.jvm.internal.A;

public final class c {
    public final String a;

    public c(String s) {
        A.checkNotNullParameter(s, "name");
        super();
        this.a = s;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof c ? A.areEqual(this.a, ((c)object0).a) : false;
    }

    public final String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final d to(Object object0) {
        return new d(this, object0);
    }

    @Override
    public String toString() {
        return this.a;
    }
}

