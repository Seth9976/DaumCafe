package Lb;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public static final int $stable = 8;
    public final Long a;
    public final long b;
    public final String c;
    public final OffsetDateTime d;
    public final OffsetDateTime e;
    public final String f;

    public l(Long long0, long v, String s, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(offsetDateTime0, "updateDate");
        A.checkNotNullParameter(s1, "latestReadCommentId");
        super();
        this.a = long0;
        this.b = v;
        this.c = s;
        this.d = offsetDateTime0;
        this.e = offsetDateTime1;
        this.f = s1;
    }

    public l(Long long0, long v, String s, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, int v1, s s2) {
        this(((v1 & 1) == 0 ? long0 : null), v, s, offsetDateTime0, ((v1 & 16) == 0 ? offsetDateTime1 : null), s1);
    }

    public final Long component1() {
        return this.a;
    }

    public final long component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final OffsetDateTime component4() {
        return this.d;
    }

    public final OffsetDateTime component5() {
        return this.e;
    }

    public final String component6() {
        return this.f;
    }

    public final l copy(Long long0, long v, String s, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(offsetDateTime0, "updateDate");
        A.checkNotNullParameter(s1, "latestReadCommentId");
        return new l(long0, v, s, offsetDateTime0, offsetDateTime1, s1);
    }

    public static l copy$default(l l0, Long long0, long v, String s, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            long0 = l0.a;
        }
        if((v1 & 2) != 0) {
            v = l0.b;
        }
        if((v1 & 4) != 0) {
            s = l0.c;
        }
        if((v1 & 8) != 0) {
            offsetDateTime0 = l0.d;
        }
        if((v1 & 16) != 0) {
            offsetDateTime1 = l0.e;
        }
        if((v1 & 0x20) != 0) {
            s1 = l0.f;
        }
        return l0.copy(long0, v, s, offsetDateTime0, offsetDateTime1, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(!A.areEqual(this.a, ((l)object0).a)) {
            return false;
        }
        if(this.b != ((l)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((l)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((l)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((l)object0).e) ? A.areEqual(this.f, ((l)object0).f) : false;
    }

    public final Long getAutoId() {
        return this.a;
    }

    public final String getLatestReadCommentId() {
        return this.f;
    }

    public final String getPostId() {
        return this.c;
    }

    public final OffsetDateTime getPostReadDate() {
        return this.e;
    }

    public final long getTableId() {
        return this.b;
    }

    public final OffsetDateTime getUpdateDate() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = z.c(this.d, j0.e(a.c((this.a == null ? 0 : this.a.hashCode()) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F);
        OffsetDateTime offsetDateTime0 = this.e;
        if(offsetDateTime0 != null) {
            v = offsetDateTime0.hashCode();
        }
        return this.f.hashCode() + (v1 + v) * 0x1F;
    }

    @Override
    public String toString() {
        return "OtableReadUnreadHistoryEntity(autoId=" + this.a + ", tableId=" + this.b + ", postId=" + this.c + ", updateDate=" + this.d + ", postReadDate=" + this.e + ", latestReadCommentId=" + this.f + ")";
    }
}

