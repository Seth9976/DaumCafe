package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j extends k {
    public static final int $stable;
    public final long a;
    public final String b;
    public final String c;

    public j(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        super(null);
        this.a = v;
        this.b = s;
        this.c = s1;
    }

    public j(long v, String s, String s1, int v1, s s2) {
        if((v1 & 4) != 0) {
            s1 = null;
        }
        this(v, s, s1);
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

    public final j copy(long v, String s, String s1) {
        A.checkNotNullParameter(s, "postId");
        return new j(v, s, s1);
    }

    public static j copy$default(j j0, long v, String s, String s1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = j0.a;
        }
        if((v1 & 2) != 0) {
            s = j0.b;
        }
        if((v1 & 4) != 0) {
            s1 = j0.c;
        }
        return j0.copy(v, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(this.a != ((j)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((j)object0).b) ? A.areEqual(this.c, ((j)object0).c) : false;
    }

    public final String getCommentId() {
        return this.c;
    }

    public final String getPostId() {
        return this.b;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = j0.e(Long.hashCode(this.a) * 0x1F, 0x1F, this.b);
        return this.c == null ? v : v + this.c.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TablePostComment(tableId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", commentId=");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

