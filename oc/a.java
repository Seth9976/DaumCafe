package Oc;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a extends f {
    public static final int $stable;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;

    public a(long v, String s, String s1, boolean z) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        super(z, null);
        this.b = v;
        this.c = s;
        this.d = s1;
        this.e = z;
    }

    public a(long v, String s, String s1, boolean z, int v1, s s2) {
        if((v1 & 8) != 0) {
            z = false;
        }
        this(v, s, s1, z);
    }

    public final long component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final String component3() {
        return this.d;
    }

    public final boolean component4() {
        return this.e;
    }

    public final a copy(long v, String s, String s1, boolean z) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        return new a(v, s, s1, z);
    }

    public static a copy$default(a a0, long v, String s, String s1, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = a0.b;
        }
        if((v1 & 2) != 0) {
            s = a0.c;
        }
        if((v1 & 4) != 0) {
            s1 = a0.d;
        }
        if((v1 & 8) != 0) {
            z = a0.e;
        }
        return a0.copy(v, s, s1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(this.b != ((a)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((a)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((a)object0).d) ? this.e == ((a)object0).e : false;
    }

    public final String getCommentId() {
        return this.d;
    }

    public final String getPostId() {
        return this.c;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override  // Oc.f
    public boolean getTestNotAllowedUser() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.e(j0.e(Long.hashCode(this.b) * 0x1F, 0x1F, this.c), 0x1F, this.d);
    }

    @Override  // Oc.f
    public String toReportUrl() {
        String s = this.a().appendQueryParameter("tableId", String.valueOf(this.b)).appendQueryParameter("spamReportType", "C").appendQueryParameter("postId", this.c).appendQueryParameter("commentId", this.d).build().toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Comment(tableId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", commentId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", testNotAllowedUser=");
        return z.l(stringBuilder0, this.e, ")");
    }
}

