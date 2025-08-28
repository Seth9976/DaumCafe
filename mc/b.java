package Mc;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b extends c {
    public static final int $stable;
    public final long b;
    public final String c;

    public b(long v, String s) {
        super(v, null);
        this.b = v;
        this.c = s;
    }

    public final long component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final b copy(long v, String s) {
        return new b(v, s);
    }

    public static b copy$default(b b0, long v, String s, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = b0.b;
        }
        if((v1 & 2) != 0) {
            s = b0.c;
        }
        return b0.copy(v, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return this.b == ((b)object0).b ? A.areEqual(this.c, ((b)object0).c) : false;
    }

    public final String getNoticePostId() {
        return this.c;
    }

    @Override  // Mc.c
    public long getTableId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.b);
        return this.c == null ? v * 0x1F : v * 0x1F + this.c.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NoticeUpdate(tableId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", noticePostId=");
        return j0.r(stringBuilder0, this.c, ")");
    }
}

