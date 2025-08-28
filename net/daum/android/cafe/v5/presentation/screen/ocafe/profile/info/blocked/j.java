package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import Tc.c;
import java.util.List;
import kotlin.jvm.internal.A;

public final class j implements c {
    public static final int $stable;
    public static final i Companion;
    public final List b;
    public final int c;

    static {
        j.Companion = new i(null);
        j.$stable = 8;
    }

    public j(List list0, int v) {
        A.checkNotNullParameter(list0, "blockProfiles");
        super();
        this.b = list0;
        this.c = v;
    }

    public final List component1() {
        return this.b;
    }

    public final int component2() {
        return this.c;
    }

    public final j copy(List list0, int v) {
        A.checkNotNullParameter(list0, "blockProfiles");
        return new j(list0, v);
    }

    public static j copy$default(j j0, List list0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = j0.b;
        }
        if((v1 & 2) != 0) {
            v = j0.c;
        }
        return j0.copy(list0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return A.areEqual(this.b, ((j)object0).b) ? this.c == ((j)object0).c : false;
    }

    public final int getBlockProfileMaxCount() {
        return this.c;
    }

    public final List getBlockProfiles() {
        return this.b;
    }

    @Override  // Tc.c
    public List getItems() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c + this.b.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableProfileBlockedProfilesResponse(blockProfiles=" + this.b + ", blockProfileMaxCount=" + this.c + ")";
    }
}

