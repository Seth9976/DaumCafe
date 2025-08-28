package Mc;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class f extends g {
    public static final int $stable;
    public final long c;
    public final String d;
    public final boolean e;
    public final int f;

    public f(long v, String s, boolean z, int v1) {
        A.checkNotNullParameter(s, "postId");
        super(v, s, null);
        this.c = v;
        this.d = s;
        this.e = z;
        this.f = v1;
    }

    public final long component1() {
        return this.c;
    }

    public final String component2() {
        return this.d;
    }

    public final boolean component3() {
        return this.e;
    }

    public final int component4() {
        return this.f;
    }

    public final f copy(long v, String s, boolean z, int v1) {
        A.checkNotNullParameter(s, "postId");
        return new f(v, s, z, v1);
    }

    public static f copy$default(f f0, long v, String s, boolean z, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = f0.c;
        }
        if((v2 & 2) != 0) {
            s = f0.d;
        }
        if((v2 & 4) != 0) {
            z = f0.e;
        }
        if((v2 & 8) != 0) {
            v1 = f0.f;
        }
        return f0.copy(v, s, z, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(this.c != ((f)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((f)object0).d)) {
            return false;
        }
        return this.e == ((f)object0).e ? this.f == ((f)object0).f : false;
    }

    public final boolean getDidIRecommend() {
        return this.e;
    }

    @Override  // Mc.g
    public String getPostId() {
        return this.d;
    }

    public final int getRecommendCount() {
        return this.f;
    }

    @Override  // Mc.g
    public long getTableId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.f + j0.f(j0.e(Long.hashCode(this.c) * 0x1F, 0x1F, this.d), 0x1F, this.e);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RecommendUpdate(tableId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", recommendCount=");
        return e.l(this.f, ")", stringBuilder0);
    }
}

