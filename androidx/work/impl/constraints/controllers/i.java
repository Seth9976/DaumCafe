package androidx.work.impl.constraints.controllers;

import U1.h;
import android.os.Build.VERSION;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.e;
import androidx.work.impl.model.K;
import kotlin.jvm.internal.A;

public final class i extends ConstraintController {
    public final int b;

    public i(h h0) {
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
        NetworkType networkType0 = k0.constraints.getRequiredNetworkType();
        return networkType0 == NetworkType.UNMETERED || Build.VERSION.SDK_INT >= 30 && networkType0 == NetworkType.TEMPORARILY_UNMETERED;
    }

    public boolean isConstrained(e e0) {
        A.checkNotNullParameter(e0, "value");
        return !e0.isConnected() || e0.isMetered();
    }

    @Override  // androidx.work.impl.constraints.controllers.ConstraintController
    public boolean isConstrained(Object object0) {
        return this.isConstrained(((e)object0));
    }
}

