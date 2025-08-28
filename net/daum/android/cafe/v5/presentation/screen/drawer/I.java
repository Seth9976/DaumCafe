package net.daum.android.cafe.v5.presentation.screen.drawer;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class i implements n {
    public static final int $stable = 8;
    public final OcafeProfile a;

    public i(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        super();
        this.a = ocafeProfile0;
    }

    public final OcafeProfile component1() {
        return this.a;
    }

    public final i copy(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        return new i(ocafeProfile0);
    }

    public static i copy$default(i i0, OcafeProfile ocafeProfile0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeProfile0 = i0.a;
        }
        return i0.copy(ocafeProfile0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? A.areEqual(this.a, ((i)object0).a) : false;
    }

    public final OcafeProfile getProfile() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OpenCurrentProfile(profile=" + this.a + ")";
    }
}

