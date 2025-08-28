package androidx.work.impl.constraints.controllers;

import androidx.work.impl.constraints.a;
import androidx.work.impl.constraints.b;
import kotlinx.coroutines.channels.y;

public final class c implements a {
    public final ConstraintController a;
    public final y b;

    public c(ConstraintController constraintController0, y y0) {
        super();
        this.a = constraintController0;
        this.b = y0;
    }

    @Override  // androidx.work.impl.constraints.a
    public void onConstraintChanged(Object object0) {
        ConstraintController constraintController0 = this.a;
        androidx.work.impl.constraints.c c0 = constraintController0.isConstrained(object0) ? new androidx.work.impl.constraints.c(constraintController0.getReason()) : b.INSTANCE;
        this.b.getChannel().trySend-JP2dKIU(c0);
    }
}

