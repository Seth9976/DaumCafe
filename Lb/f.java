package Lb;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public static final int $stable = 8;
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final OffsetDateTime e;
    public final OffsetDateTime f;
    public final String g;

    public f(Long long0, String s, String s1, String s2, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s3) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        A.checkNotNullParameter(offsetDateTime0, "updateDate");
        A.checkNotNullParameter(s3, "latestReadCommentId");
        super();
        this.a = long0;
        this.b = s;
        this.c = s1;
        this.d = s2;
        this.e = offsetDateTime0;
        this.f = offsetDateTime1;
        this.g = s3;
    }

    public f(Long long0, String s, String s1, String s2, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s3, int v, s s4) {
        this(((v & 1) == 0 ? long0 : null), s, s1, s2, offsetDateTime0, ((v & 0x20) == 0 ? offsetDateTime1 : null), s3);
    }

    public final Long component1() {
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

    public final OffsetDateTime component5() {
        return this.e;
    }

    public final OffsetDateTime component6() {
        return this.f;
    }

    public final String component7() {
        return this.g;
    }

    public final f copy(Long long0, String s, String s1, String s2, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s3) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        A.checkNotNullParameter(offsetDateTime0, "updateDate");
        A.checkNotNullParameter(s3, "latestReadCommentId");
        return new f(long0, s, s1, s2, offsetDateTime0, offsetDateTime1, s3);
    }

    public static f copy$default(f f0, Long long0, String s, String s1, String s2, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            long0 = f0.a;
        }
        if((v & 2) != 0) {
            s = f0.b;
        }
        if((v & 4) != 0) {
            s1 = f0.c;
        }
        if((v & 8) != 0) {
            s2 = f0.d;
        }
        if((v & 16) != 0) {
            offsetDateTime0 = f0.e;
        }
        if((v & 0x20) != 0) {
            offsetDateTime1 = f0.f;
        }
        if((v & 0x40) != 0) {
            s3 = f0.g;
        }
        return f0.copy(long0, s, s1, s2, offsetDateTime0, offsetDateTime1, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(!A.areEqual(this.a, ((f)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((f)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((f)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((f)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((f)object0).e)) {
            return false;
        }
        return A.areEqual(this.f, ((f)object0).f) ? A.areEqual(this.g, ((f)object0).g) : false;
    }

    public final Long getAutoId() {
        return this.a;
    }

    public final String getDataId() {
        return this.d;
    }

    public final String getFldId() {
        return this.c;
    }

    public final String getGrpId() {
        return this.b;
    }

    public final String getLatestReadCommentId() {
        return this.g;
    }

    public final OffsetDateTime getPostReadDate() {
        return this.f;
    }

    public final OffsetDateTime getUpdateDate() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = z.c(this.e, j0.e(j0.e(j0.e((this.a == null ? 0 : this.a.hashCode()) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F);
        OffsetDateTime offsetDateTime0 = this.f;
        if(offsetDateTime0 != null) {
            v = offsetDateTime0.hashCode();
        }
        return this.g.hashCode() + (v1 + v) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CafeReadUnreadHistoryEntity(autoId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", grpId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", fldId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", dataId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", updateDate=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", postReadDate=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", latestReadCommentId=");
        return j0.r(stringBuilder0, this.g, ")");
    }
}

