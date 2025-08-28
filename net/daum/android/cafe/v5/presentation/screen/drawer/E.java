package net.daum.android.cafe.v5.presentation.screen.drawer;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class e implements n {
    public static final int $stable = 8;
    public final OcafeProfile a;

    public e(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        super();
        this.a = ocafeProfile0;
    }

    public final OcafeProfile component1() {
        return this.a;
    }

    public final e copy(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        return new e(ocafeProfile0);
    }

    public static e copy$default(e e0, OcafeProfile ocafeProfile0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeProfile0 = e0.a;
        }
        return e0.copy(ocafeProfile0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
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
        return "EditProfile(profile=" + this.a + ")";
    }
}

