package net.daum.mf.login.data.account;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

public final class b {
    @c("loginId")
    private final String a;
    @c("userId")
    private final String b;
    @c("daumId")
    private final String c;
    @c("accountId")
    private final String d;
    @c("kakaoEmailId")
    private final String e;
    @c("termOfLoginValidity")
    private final long f;

    public b(String s, String s1, String s2, String s3, String s4, long v) {
        A.checkNotNullParameter(s, "loginId");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = v;
    }

    public b(String s, String s1, String s2, String s3, String s4, long v, int v1, s s5) {
        this(s, s1, s2, s3, s4, ((v1 & 0x20) == 0 ? v : 0L));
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

    public final long component6() {
        return this.f;
    }

    public final b copy(String s, String s1, String s2, String s3, String s4, long v) {
        A.checkNotNullParameter(s, "loginId");
        return new b(s, s1, s2, s3, s4, v);
    }

    public static b copy$default(b b0, String s, String s1, String s2, String s3, String s4, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = b0.a;
        }
        if((v1 & 2) != 0) {
            s1 = b0.b;
        }
        if((v1 & 4) != 0) {
            s2 = b0.c;
        }
        if((v1 & 8) != 0) {
            s3 = b0.d;
        }
        if((v1 & 16) != 0) {
            s4 = b0.e;
        }
        if((v1 & 0x20) != 0) {
            v = b0.f;
        }
        return b0.copy(s, s1, s2, s3, s4, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(!A.areEqual(this.a, ((b)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((b)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((b)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((b)object0).e) ? this.f == ((b)object0).f : false;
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

    public final long getTermOfLoginValidity() {
        return this.f;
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
        return Long.hashCode(this.f) + ((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("DaumLoginAccountPreferencesModel(loginId=", this.a, ", userId=", this.b, ", daumId=");
        z.z(stringBuilder0, this.c, ", kakaoAccountId=", this.d, ", kakaoEmailId=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", termOfLoginValidity=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

