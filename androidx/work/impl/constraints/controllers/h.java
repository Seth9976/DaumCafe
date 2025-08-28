package androidx.work.impl.constraints.controllers;

import androidx.work.NetworkType;
import androidx.work.impl.constraints.e;
import androidx.work.impl.model.K;
import androidx.work.z;
import kotlin.jvm.internal.A;

public final class h extends ConstraintController {
    public static final g Companion;
    public final int b;

    static {
        h.Companion = new g(null);
        A.checkNotNullExpressionValue(z.tagWithPrefix("NetworkNotRoamingCtrlr"), "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
    }

    public h(U1.h h0) {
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
        return k0.constraints.getRequiredNetworkType() == NetworkType.NOT_ROAMING;
    }

    public boolean isConstrained(e e0) {
        A.checkNotNullParameter(e0, "value");
        return !e0.isConnected() || !e0.isNotRoaming();
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean isConstrained(Object object0) {
        return this.isConstrained(((e)object0));
    }
}

