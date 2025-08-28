package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class i extends k {
    public static final int $stable;
    public final long a;
    public final String b;

    public i(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        super(null);
        this.a = v;
        this.b = s;
    }

    public final long component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final i copy(long v, String s) {
        A.checkNotNullParameter(s, "postId");
        return new i(v, s);
    }

    public static i copy$default(i i0, long v, String s, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = i0.a;
        }
        if((v1 & 2) != 0) {
            s = i0.b;
        }
        return i0.copy(v, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return this.a == ((i)object0).a ? A.areEqual(this.b, ((i)object0).b) : false;
    }

    public final String getPostId() {
        return this.b;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TablePost(tableId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", postId=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

