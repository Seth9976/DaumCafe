package Mc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public final class h extends i {
    public static final int $stable;
    public final String b;
    public final WriterSuspendStatus c;

    public h(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "writerSuspendStatus");
        super(s, null);
        this.b = s;
        this.c = writerSuspendStatus0;
    }

    public final String component1() {
        return this.b;
    }

    public final WriterSuspendStatus component2() {
        return this.c;
    }

    public final h copy(String s, WriterSuspendStatus writerSuspendStatus0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(writerSuspendStatus0, "writerSuspendStatus");
        return new h(s, writerSuspendStatus0);
    }

    public static h copy$default(h h0, String s, WriterSuspendStatus writerSuspendStatus0, int v, Object object0) {
        if((v & 1) != 0) {
            s = h0.b;
        }
        if((v & 2) != 0) {
            writerSuspendStatus0 = h0.c;
        }
        return h0.copy(s, writerSuspendStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return A.areEqual(this.b, ((h)object0).b) ? this.c == ((h)object0).c : false;
    }

    @Override  // Mc.i
    public String getProfileId() {
        return this.b;
    }

    public final WriterSuspendStatus getWriterSuspendStatus() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ProfileSuspendUpdate(profileId=" + this.b + ", writerSuspendStatus=" + this.c + ")";
    }
}

