package net.daum.android.cafe.activity.cafe;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class g0 extends A0 {
    public static final int $stable;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;

    public g0(String s, String s1, String s2, boolean z, int v) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "period");
        super(null);
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = z;
        this.e = v;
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

    public final int component5() {
        return this.e;
    }

    public final g0 copy(String s, String s1, String s2, boolean z, int v) {
        A.checkNotNullParameter(s, "fldId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "period");
        return new g0(s, s1, s2, z, v);
    }

    public static g0 copy$default(g0 g00, String s, String s1, String s2, boolean z, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = g00.a;
        }
        if((v1 & 2) != 0) {
            s1 = g00.b;
        }
        if((v1 & 4) != 0) {
            s2 = g00.c;
        }
        if((v1 & 8) != 0) {
            z = g00.d;
        }
        if((v1 & 16) != 0) {
            v = g00.e;
        }
        return g00.copy(s, s1, s2, z, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g0)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((g0)object0).c)) {
            return false;
        }
        return this.d == ((g0)object0).d ? this.e == ((g0)object0).e : false;
    }

    public final int getArticleId() {
        return this.e;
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
        return this.e + j0.f(j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d);
    }

    public final boolean isLevelUp() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GoApplyModify(fldId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", period=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isLevelUp=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", articleId=");
        return e.l(this.e, ")", stringBuilder0);
    }
}

