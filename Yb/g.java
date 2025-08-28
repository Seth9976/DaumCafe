package Yb;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class g {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public g(String s, String s1, String s2, String s3, String s4) {
        A.checkNotNullParameter(s, "loginId");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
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

    public final String component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final g copy(String s, String s1, String s2, String s3, String s4) {
        A.checkNotNullParameter(s, "loginId");
        return new g(s, s1, s2, s3, s4);
    }

    public static g copy$default(g g0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
        if((v & 1) != 0) {
            s = g0.a;
        }
        if((v & 2) != 0) {
            s1 = g0.b;
        }
        if((v & 4) != 0) {
            s2 = g0.c;
        }
        if((v & 8) != 0) {
            s3 = g0.d;
        }
        if((v & 16) != 0) {
            s4 = g0.e;
        }
        return g0.copy(s, s1, s2, s3, s4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((g)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((g)object0).d) ? A.areEqual(this.e, ((g)object0).e) : false;
    }

    public final String getDaumId() {
        return this.c;
    }

    public final String getKakaoAccountId() {
        return this.d;
    }

    public final String getKakaoEmailId() {
        return this.e;
    }

    public final String getLoginId() {
        return this.a;
    }

    public final String getUserId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        String s = this.e;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LoginAccountModel(loginId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", userId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", daumId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", kakaoAccountId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", kakaoEmailId=");
        return j0.r(stringBuilder0, this.e, ")");
    }
}

