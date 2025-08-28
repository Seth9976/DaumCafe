package net.daum.android.cafe.v5.presentation.screen.drawer;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;

public final class l implements n {
    public static final int $stable;
    public final OcafeSideMenuSection a;
    public final boolean b;

    public l(OcafeSideMenuSection ocafeSideMenuSection0, boolean z) {
        A.checkNotNullParameter(ocafeSideMenuSection0, "section");
        super();
        this.a = ocafeSideMenuSection0;
        this.b = z;
    }

    public final OcafeSideMenuSection component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final l copy(OcafeSideMenuSection ocafeSideMenuSection0, boolean z) {
        A.checkNotNullParameter(ocafeSideMenuSection0, "section");
        return new l(ocafeSideMenuSection0, z);
    }

    public static l copy$default(l l0, OcafeSideMenuSection ocafeSideMenuSection0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeSideMenuSection0 = l0.a;
        }
        if((v & 2) != 0) {
            z = l0.b;
        }
        return l0.copy(ocafeSideMenuSection0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        return this.a == ((l)object0).a ? this.b == ((l)object0).b : false;
    }

    public final boolean getCurrentFolded() {
        return this.b;
    }

    public final OcafeSideMenuSection getSection() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ToggleFold(section=" + this.a + ", currentFolded=" + this.b + ")";
    }
}

