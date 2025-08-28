package androidx.work.impl.constraints.controllers;

import U1.h;
import androidx.work.NetworkType;
import androidx.work.impl.model.K;
import androidx.work.z;
import kotlin.jvm.internal.A;

public final class f extends ConstraintController {
    public static final e Companion;
    public final int b;

    static {
        f.Companion = new e(null);
        A.checkNotNullExpressionValue(z.tagWithPrefix("NetworkMeteredCtrlr"), "tagWithPrefix(\"NetworkMeteredCtrlr\")");
    }

    public f(h h0) {
        A.checkNotNullParameter(h0, "tracker");
        super(h0);
        this.b = 7;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public int getReason() {
        return this.b;
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean hasConstraint(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        return k0.constraints.getRequiredNetworkType() == NetworkType.METERED;
    }

    public boolean isConstrained(androidx.work.impl.constraints.e e0) {
        A.checkNotNullParameter(e0, "value");
        return !e0.isConnected() || !e0.isMetered();
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean isConstrained(Object object0) {
        return this.isConstrained(((androidx.work.impl.constraints.e)object0));
    }
}

