package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.navigation.M;
import kotlin.jvm.internal.A;

public final class e extends k {
    public static final int $stable = 8;
    public final M a;

    public e(M m0) {
        A.checkNotNullParameter(m0, "direction");
        super(null);
        this.a = m0;
    }

    public final M component1() {
        return this.a;
    }

    public final e copy(M m0) {
        A.checkNotNullParameter(m0, "direction");
        return new e(m0);
    }

    public static e copy$default(e e0, M m0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = e0.a;
        }
        return e0.copy(m0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
    }

    public final M getDirection() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "NavDirection(direction=" + this.a + ")";
    }
}

