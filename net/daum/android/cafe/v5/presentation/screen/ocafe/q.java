package net.daum.android.cafe.v5.presentation.screen.ocafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableCreationLimitPolicy;

public final class q extends s {
    public static final int $stable = 8;
    public final OtableCreationLimitPolicy a;

    public q(OtableCreationLimitPolicy otableCreationLimitPolicy0) {
        A.checkNotNullParameter(otableCreationLimitPolicy0, "policy");
        super(null);
        this.a = otableCreationLimitPolicy0;
    }

    public final OtableCreationLimitPolicy component1() {
        return this.a;
    }

    public final q copy(OtableCreationLimitPolicy otableCreationLimitPolicy0) {
        A.checkNotNullParameter(otableCreationLimitPolicy0, "policy");
        return new q(otableCreationLimitPolicy0);
    }

    public static q copy$default(q q0, OtableCreationLimitPolicy otableCreationLimitPolicy0, int v, Object object0) {
        if((v & 1) != 0) {
            otableCreationLimitPolicy0 = q0.a;
        }
        return q0.copy(otableCreationLimitPolicy0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? A.areEqual(this.a, ((q)object0).a) : false;
    }

    public final OtableCreationLimitPolicy getPolicy() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OpenCreateTable(policy=" + this.a + ")";
    }
}

