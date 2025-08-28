package Vc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;

public final class n implements N {
    public static final int $stable;
    public final HomeQuickIconType a;

    public n(HomeQuickIconType homeQuickIconType0) {
        A.checkNotNullParameter(homeQuickIconType0, "type");
        super();
        this.a = homeQuickIconType0;
    }

    public final HomeQuickIconType component1() {
        return this.a;
    }

    public final n copy(HomeQuickIconType homeQuickIconType0) {
        A.checkNotNullParameter(homeQuickIconType0, "type");
        return new n(homeQuickIconType0);
    }

    public static n copy$default(n n0, HomeQuickIconType homeQuickIconType0, int v, Object object0) {
        if((v & 1) != 0) {
            homeQuickIconType0 = n0.a;
        }
        return n0.copy(homeQuickIconType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof n ? this.a == ((n)object0).a : false;
    }

    public final HomeQuickIconType getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "EditMyCafeOrBoard(type=" + this.a + ")";
    }
}

