package Vc;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class u implements N {
    public static final int $stable;
    public final String a;
    public final String b;
    public final String c;

    public u(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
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

    public final u copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return new u(s, s1, s2);
    }

    public static u copy$default(u u0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = u0.a;
        }
        if((v & 2) != 0) {
            s1 = u0.b;
        }
        if((v & 4) != 0) {
            s2 = u0.c;
        }
        return u0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        if(!A.areEqual(this.a, ((u)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((u)object0).b) ? A.areEqual(this.c, ((u)object0).c) : false;
    }

    public final String getDataId() {
        return this.c;
    }

    public final String getFldId() {
        return this.b;
    }

    public final String getGrpCode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GoCafeSearchArticle(grpCode=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", fldId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", dataId=");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

