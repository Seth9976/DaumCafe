package androidx.work.impl.constraints.controllers;

import U1.h;
import androidx.work.impl.model.K;
import kotlin.jvm.internal.A;

public final class j extends ConstraintController {
    public final int b;

    public j(h h0) {
        A.checkNotNullParameter(h0, "tracker");
        super(h0);
        this.b = 9;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public int getReason() {
        return this.b;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean hasConstraint(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        return k0.constraints.requiresStorageNotLow();
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean isConstrained(Object object0) {
        return this.isConstrained(((Boolean)object0).booleanValue());
    }

    public boolean isConstrained(boolean z) {
        return !z;
    }
}

