package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q {
    public static final int $stable = 8;
    public u a;
    public boolean b;

    public q() {
        this(null, false, 3, null);
    }

    public q(u u0, boolean z) {
        A.checkNotNullParameter(u0, "nicknameValidity");
        super();
        this.a = u0;
        this.b = z;
    }

    public q(u u0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            u0 = net.daum.android.cafe.v5.presentation.screen.ocafe.profile.s.INSTANCE;
        }
        if((v & 2) != 0) {
            z = false;
        }
        this(u0, z);
    }

    public final u component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final q copy(u u0, boolean z) {
        A.checkNotNullParameter(u0, "nicknameValidity");
        return new q(u0, z);
    }

    public static q copy$default(q q0, u u0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            u0 = q0.a;
        }
        if((v & 2) != 0) {
            z = q0.b;
        }
        return q0.copy(u0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        return A.areEqual(this.a, ((q)object0).a) ? this.b == ((q)object0).b : false;
    }

    public final boolean getCafeTermsAgreed() {
        return this.b;
    }

    public final u getNicknameValidity() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    // 去混淆评级： 低(20)
    public final boolean isValid() {
        return A.areEqual(this.a, t.INSTANCE) && this.b;
    }

    public final void setCafeTermsAgreed(boolean z) {
        this.b = z;
    }

    public final void setNicknameValidity(u u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.a = u0;
    }

    @Override
    public String toString() {
        return "DraftValidityResult(nicknameValidity=" + this.a + ", cafeTermsAgreed=" + this.b + ")";
    }
}

