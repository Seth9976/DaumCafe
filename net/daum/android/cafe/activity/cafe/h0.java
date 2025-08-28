package net.daum.android.cafe.activity.cafe;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public final class h0 extends A0 {
    public static final int $stable;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public h0(String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "period");
        super(null);
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = z;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final h0 copy(String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "period");
        return new h0(s, s1, s2, z);
    }

    public static h0 copy$default(h0 h00, String s, String s1, String s2, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = h00.a;
        }
        if((v & 2) != 0) {
            s1 = h00.b;
        }
        if((v & 4) != 0) {
            s2 = h00.c;
        }
        if((v & 8) != 0) {
            z = h00.d;
        }
        return h00.copy(s, s1, s2, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((h0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((h0)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((h0)object0).c) ? this.d == ((h0)object0).d : false;
    }

    public final String getFldId() {
        return this.a;
    }

    public final String getPeriod() {
        return this.c;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }

    public final boolean isLevelUp() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GoApplyWrite(fldId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", period=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isLevelUp=");
        return z.l(stringBuilder0, this.d, ")");
    }
}

