package androidx.work.impl.constraints.controllers;

import U1.c;
import androidx.work.impl.model.K;
import kotlin.jvm.internal.A;

public final class b extends ConstraintController {
    public final int b;

    public b(c c0) {
        A.checkNotNullParameter(c0, "tracker");
        super(c0);
        this.b = 5;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public int getReason() {
        return this.b;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean hasConstraint(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        return k0.constraints.requiresBatteryNotLow();
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean isConstrained(Object object0) {
        return this.isConstrained(((Boolean)object0).booleanValue());
    }

    public boolean isConstrained(boolean z) {
        return !z;
    }
}

