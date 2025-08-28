package net.daum.android.cafe.util;

import X7.g;
import androidx.fragment.app.J;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class i implements g {
    public static final int $stable = 8;
    public final J a;
    public Object b;

    public i(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        super();
        this.a = j0;
        j0.getLifecycle().addObserver(new h(this));
    }

    public static final void access$set_value$p(i i0, Object object0) {
        i0.b = object0;
    }

    public final J getFragment() {
        return this.a;
    }

    public Object getValue(J j0, z z0) {
        A.checkNotNullParameter(j0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        Object object0 = this.b;
        if(object0 == null) {
            throw new IllegalStateException("should never call auto-cleared-value get when it might not be available");
        }
        return object0;
    }

    @Override  // X7.g
    public Object getValue(Object object0, z z0) {
        return this.getValue(((J)object0), z0);
    }

    public void setValue(J j0, z z0, Object object0) {
        A.checkNotNullParameter(j0, "thisRef");
        A.checkNotNullParameter(z0, "property");
        A.checkNotNullParameter(object0, "value");
        this.b = object0;
    }

    @Override  // X7.g
    public void setValue(Object object0, z z0, Object object1) {
        this.setValue(((J)object0), z0, object1);
    }
}

