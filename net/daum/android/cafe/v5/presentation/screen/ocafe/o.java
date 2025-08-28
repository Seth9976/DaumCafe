package net.daum.android.cafe.v5.presentation.screen.ocafe;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class o extends s {
    public static final int $stable;
    public final String a;

    public o(String s) {
        A.checkNotNullParameter(s, "profileId");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final o copy(String s) {
        A.checkNotNullParameter(s, "profileId");
        return new o(s);
    }

    public static o copy$default(o o0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = o0.a;
        }
        return o0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? A.areEqual(this.a, ((o)object0).a) : false;
    }

    public final String getProfileId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("FetchProfileData(profileId="), this.a, ")");
    }
}

