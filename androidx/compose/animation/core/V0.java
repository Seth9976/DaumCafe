package androidx.compose.animation.core;

import kotlin.jvm.internal.A;

public final class v0 implements u0 {
    public final Object a;
    public final Object b;

    public v0(Object object0, Object object1) {
        super();
        this.a = object0;
        this.b = object1;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof u0 && A.areEqual(this.getInitialState(), ((u0)object0).getInitialState()) && A.areEqual(this.getTargetState(), ((u0)object0).getTargetState());
    }

    @Override  // androidx.compose.animation.core.u0
    public Object getInitialState() {
        return this.a;
    }

    @Override  // androidx.compose.animation.core.u0
    public Object getTargetState() {
        return this.b;
    }

    @Override
    public int hashCode() {
        Object object0 = this.getInitialState();
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        Object object1 = this.getTargetState();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override  // androidx.compose.animation.core.u0
    public boolean isTransitioningTo(Object object0, Object object1) {
        return u0.super.isTransitioningTo(object0, object1);
    }
}

