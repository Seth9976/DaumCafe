package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableHome;

public final class a extends g {
    public static final int $stable = 8;
    public final OtableHome a;

    public a(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        super(null);
        this.a = otableHome0;
    }

    public final OtableHome component1() {
        return this.a;
    }

    public final a copy(OtableHome otableHome0) {
        A.checkNotNullParameter(otableHome0, "otableHome");
        return new a(otableHome0);
    }

    public static a copy$default(a a0, OtableHome otableHome0, int v, Object object0) {
        if((v & 1) != 0) {
            otableHome0 = a0.a;
        }
        return a0.copy(otableHome0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    public final OtableHome getOtableHome() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Enter(otableHome=" + this.a + ")";
    }
}

