package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableHome;

public final class l extends n {
    public static final int $stable = 8;
    public final OtableHome a;

    public l(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        super(null);
        this.a = otableHome0;
    }

    public final OtableHome component1() {
        return this.a;
    }

    public final l copy(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        return new l(otableHome0);
    }

    public static l copy$default(l l0, OtableHome otableHome0, int v, Object object0) {
        if((v & 1) != 0) {
            otableHome0 = l0.a;
        }
        return l0.copy(otableHome0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? A.areEqual(this.a, ((l)object0).a) : false;
    }

    public final OtableHome getOtableHome() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.enter.n
    public g toAction() {
        return new a(this.a);
    }

    @Override
    public String toString() {
        return "Enter(otableHome=" + this.a + ")";
    }
}

