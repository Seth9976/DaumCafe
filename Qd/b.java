package qd;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable;
    public final String a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public b(String s, int v, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "commentId");
        super();
        this.a = s;
        this.b = v;
        this.c = z;
        this.d = z1;
    }

    public b(String s, int v, boolean z, boolean z1, int v1, s s1) {
        if((v1 & 8) != 0) {
            z1 = false;
        }
        this(s, v, z, z1);
    }

    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final b copy(String s, int v, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "commentId");
        return new b(s, v, z, z1);
    }

    public static b copy$default(b b0, String s, int v, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = b0.a;
        }
        if((v1 & 2) != 0) {
            v = b0.b;
        }
        if((v1 & 4) != 0) {
            z = b0.c;
        }
        if((v1 & 8) != 0) {
            z1 = b0.d;
        }
        return b0.copy(s, v, z, z1);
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
        if(this.b != ((b)object0).b) {
            return false;
        }
        return this.c == ((b)object0).c ? this.d == ((b)object0).d : false;
    }

    public final String getCommentId() {
        return this.a;
    }

    public final boolean getDidIRecommend() {
        return this.c;
    }

    public final int getRecommendCount() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.f(j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F, this.c);
    }

    public final boolean isBest() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OtableCommentUpdateEvent(commentId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isBest=");
        return z.l(stringBuilder0, this.d, ")");
    }
}

