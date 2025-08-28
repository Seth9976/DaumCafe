package net.daum.android.cafe.activity.search.result.name;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public static final int $stable;
    public static final m Companion;
    public List a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;

    static {
        n.Companion = new m(null);
        n.$stable = 8;
    }

    public n(List list0, int v, int v1, boolean z, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.a = list0;
        this.b = v;
        this.c = v1;
        this.d = z;
        this.e = z1;
    }

    public n(List list0, int v, int v1, boolean z, boolean z1, int v2, s s0) {
        if((v2 & 16) != 0) {
            z1 = false;
        }
        this(list0, v, v1, z, z1);
    }

    public final List component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final n copy(List list0, int v, int v1, boolean z, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        return new n(list0, v, v1, z, z1);
    }

    public static n copy$default(n n0, List list0, int v, int v1, boolean z, boolean z1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = n0.a;
        }
        if((v2 & 2) != 0) {
            v = n0.b;
        }
        if((v2 & 4) != 0) {
            v1 = n0.c;
        }
        if((v2 & 8) != 0) {
            z = n0.d;
        }
        if((v2 & 16) != 0) {
            z1 = n0.e;
        }
        return n0.copy(list0, v, v1, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(!A.areEqual(this.a, ((n)object0).a)) {
            return false;
        }
        if(this.b != ((n)object0).b) {
            return false;
        }
        if(this.c != ((n)object0).c) {
            return false;
        }
        return this.d == ((n)object0).d ? this.e == ((n)object0).e : false;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final List getList() {
        return this.a;
    }

    public final int getPageableCount() {
        return this.b;
    }

    public final int getTotalCount() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.f(j0.c(this.c, j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F, this.d);
    }

    public final boolean isInit() {
        return this.e;
    }

    public final void setHasMore(boolean z) {
        this.d = z;
    }

    public final void setList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.a = list0;
    }

    public final void setPageableCount(int v) {
        this.b = v;
    }

    public final void setTotalCount(int v) {
        this.c = v;
    }

    @Override
    public String toString() {
        List list0 = this.a;
        int v = this.b;
        int v1 = this.c;
        boolean z = this.d;
        StringBuilder stringBuilder0 = new StringBuilder("SearchNameResult(list=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", pageableCount=");
        stringBuilder0.append(v);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(v1);
        stringBuilder0.append(", hasMore=");
        stringBuilder0.append(z);
        stringBuilder0.append(", isInit=");
        return z.l(stringBuilder0, this.e, ")");
    }
}

