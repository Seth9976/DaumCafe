package Oc;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c extends f {
    public static final int $stable;
    public final long b;
    public final String c;
    public final boolean d;

    public c(long v, String s, boolean z) {
        A.checkNotNullParameter(s, "postId");
        super(z, null);
        this.b = v;
        this.c = s;
        this.d = z;
    }

    public c(long v, String s, boolean z, int v1, s s1) {
        if((v1 & 4) != 0) {
            z = false;
        }
        this(v, s, z);
    }

    public final long component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final boolean component3() {
        return this.d;
    }

    public final c copy(long v, String s, boolean z) {
        A.checkNotNullParameter(s, "postId");
        return new c(v, s, z);
    }

    public static c copy$default(c c0, long v, String s, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = c0.b;
        }
        if((v1 & 2) != 0) {
            s = c0.c;
        }
        if((v1 & 4) != 0) {
            z = c0.d;
        }
        return c0.copy(v, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(this.b != ((c)object0).b) {
            return false;
        }
        return A.areEqual(this.c, ((c)object0).c) ? this.d == ((c)object0).d : false;
    }

    public final String getPostId() {
        return this.c;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override  // Oc.f
    public boolean getTestNotAllowedUser() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.e(Long.hashCode(this.b) * 0x1F, 0x1F, this.c);
    }

    @Override  // Oc.f
    public String toReportUrl() {
        String s = this.a().appendQueryParameter("tableId", String.valueOf(this.b)).appendQueryParameter("spamReportType", "P").appendQueryParameter("postId", this.c).build().toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Post(tableId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", testNotAllowedUser=");
        return z.l(stringBuilder0, this.d, ")");
    }
}

