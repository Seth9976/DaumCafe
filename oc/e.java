package Oc;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e extends f {
    public static final int $stable;
    public final String b;
    public final boolean c;

    public e(String s, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        super(z, null);
        this.b = s;
        this.c = z;
    }

    public e(String s, boolean z, int v, s s1) {
        if((v & 2) != 0) {
            z = false;
        }
        this(s, z);
    }

    public final String component1() {
        return this.b;
    }

    public final boolean component2() {
        return this.c;
    }

    public final e copy(String s, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        return new e(s, z);
    }

    public static e copy$default(e e0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = e0.b;
        }
        if((v & 2) != 0) {
            z = e0.c;
        }
        return e0.copy(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.b, ((e)object0).b) ? this.c == ((e)object0).c : false;
    }

    public final String getProfileId() {
        return this.b;
    }

    @Override  // Oc.f
    public boolean getTestNotAllowedUser() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + this.b.hashCode() * 0x1F;
    }

    @Override  // Oc.f
    public String toReportUrl() {
        String s = this.a().appendQueryParameter("profileId", this.b).appendQueryParameter("spamReportType", "U").build().toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    @Override
    public String toString() {
        return "UserProfile(profileId=" + this.b + ", testNotAllowedUser=" + this.c + ")";
    }
}

