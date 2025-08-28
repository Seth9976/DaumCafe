package Mc;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class e extends g {
    public static final int $stable;
    public final long c;
    public final String d;
    public final int e;

    public e(long v, String s, int v1) {
        A.checkNotNullParameter(s, "postId");
        super(v, s, null);
        this.c = v;
        this.d = s;
        this.e = v1;
    }

    public final long component1() {
        return this.c;
    }

    public final String component2() {
        return this.d;
    }

    public final int component3() {
        return this.e;
    }

    public final e copy(long v, String s, int v1) {
        A.checkNotNullParameter(s, "postId");
        return new e(v, s, v1);
    }

    public static e copy$default(e e0, long v, String s, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = e0.c;
        }
        if((v2 & 2) != 0) {
            s = e0.d;
        }
        if((v2 & 4) != 0) {
            v1 = e0.e;
        }
        return e0.copy(v, s, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(this.c != ((e)object0).c) {
            return false;
        }
        return A.areEqual(this.d, ((e)object0).d) ? this.e == ((e)object0).e : false;
    }

    public final int getCommentCount() {
        return this.e;
    }

    @Override  // Mc.g
    public String getPostId() {
        return this.d;
    }

    @Override  // Mc.g
    public long getTableId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.e + j0.e(Long.hashCode(this.c) * 0x1F, 0x1F, this.d);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CommentUpdate(tableId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", commentCount=");
        return B.e.l(this.e, ")", stringBuilder0);
    }
}

