package net.daum.android.cafe.v5.presentation.screen.otable.write;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class v implements w {
    public static final int $stable;
    public final long a;
    public final String b;
    public final String c;

    public v(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "postTitle");
        super();
        this.a = v;
        this.b = s;
        this.c = s1;
    }

    public final long component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final v copy(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "postTitle");
        return new v(v, s, s1);
    }

    public static v copy$default(v v0, long v1, String s, String s1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v1 = v0.a;
        }
        if((v2 & 2) != 0) {
            s = v0.b;
        }
        if((v2 & 4) != 0) {
            s1 = v0.c;
        }
        return v0.copy(v1, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        if(this.a != ((v)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((v)object0).b) ? A.areEqual(this.c, ((v)object0).c) : false;
    }

    public final String getPostId() {
        return this.b;
    }

    public final String getPostTitle() {
        return this.c;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(Long.hashCode(this.a) * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WriteSuccess(tableId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", postTitle=");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

