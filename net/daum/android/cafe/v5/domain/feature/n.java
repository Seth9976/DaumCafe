package net.daum.android.cafe.v5.domain.feature;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public final class n {
    public static final int $stable;
    public final String a;
    public final WriterSuspendStatus b;

    public n(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "status");
        super();
        this.a = s;
        this.b = writerSuspendStatus0;
    }

    public final String component1() {
        return this.a;
    }

    public final WriterSuspendStatus component2() {
        return this.b;
    }

    public final n copy(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "status");
        return new n(s, writerSuspendStatus0);
    }

    public static n copy$default(n n0, String s, WriterSuspendStatus writerSuspendStatus0, int v, Object object0) {
        if((v & 1) != 0) {
            s = n0.a;
        }
        if((v & 2) != 0) {
            writerSuspendStatus0 = n0.b;
        }
        return n0.copy(s, writerSuspendStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        return A.areEqual(this.a, ((n)object0).a) ? this.b == ((n)object0).b : false;
    }

    public final String getProfileId() {
        return this.a;
    }

    public final WriterSuspendStatus getStatus() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ProfileSuspendResult(profileId=" + this.a + ", status=" + this.b + ")";
    }
}

