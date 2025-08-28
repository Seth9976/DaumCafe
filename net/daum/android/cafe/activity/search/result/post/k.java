package net.daum.android.cafe.activity.search.result.post;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public static final int $stable;
    public static final j Companion;
    public List a;
    public boolean b;
    public int c;
    public int d;
    public String e;
    public final boolean f;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
    }

    public k(List list0, boolean z, int v, int v1, String s, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        super();
        this.a = list0;
        this.b = z;
        this.c = v;
        this.d = v1;
        this.e = s;
        this.f = z1;
    }

    public k(List list0, boolean z, int v, int v1, String s, boolean z1, int v2, s s1) {
        if((v2 & 0x20) != 0) {
            z1 = false;
        }
        this(list0, z, v, v1, s, z1);
    }

    public final List component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final boolean component6() {
        return this.f;
    }

    public final k copy(List list0, boolean z, int v, int v1, String s, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        return new k(list0, z, v, v1, s, z1);
    }

    public static k copy$default(k k0, List list0, boolean z, int v, int v1, String s, boolean z1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = k0.a;
        }
        if((v2 & 2) != 0) {
            z = k0.b;
        }
        if((v2 & 4) != 0) {
            v = k0.c;
        }
        if((v2 & 8) != 0) {
            v1 = k0.d;
        }
        if((v2 & 16) != 0) {
            s = k0.e;
        }
        if((v2 & 0x20) != 0) {
            z1 = k0.f;
        }
        return k0.copy(list0, z, v, v1, s, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k)) {
            return false;
        }
        if(!A.areEqual(this.a, ((k)object0).a)) {
            return false;
        }
        if(this.b != ((k)object0).b) {
            return false;
        }
        if(this.c != ((k)object0).c) {
            return false;
        }
        if(this.d != ((k)object0).d) {
            return false;
        }
        return A.areEqual(this.e, ((k)object0).e) ? this.f == ((k)object0).f : false;
    }

    public final List getList() {
        return this.a;
    }

    public final int getPageableCount() {
        return this.c;
    }

    public final String getSearchCtx() {
        return this.e;
    }

    public final int getTotalCount() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.f) + j0.e(j0.c(this.d, j0.c(this.c, j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F), 0x1F), 0x1F, this.e);
    }

    public final boolean isInit() {
        return this.f;
    }

    public final boolean isMore() {
        return this.b;
    }

    public final void setList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.a = list0;
    }

    public final void setMore(boolean z) {
        this.b = z;
    }

    public final void setPageableCount(int v) {
        this.c = v;
    }

    public final void setSearchCtx(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.e = s;
    }

    public final void setTotalCount(int v) {
        this.d = v;
    }

    @Override
    public String toString() {
        List list0 = this.a;
        boolean z = this.b;
        int v = this.c;
        int v1 = this.d;
        String s = this.e;
        StringBuilder stringBuilder0 = new StringBuilder("SearchPostResult(list=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", isMore=");
        stringBuilder0.append(z);
        stringBuilder0.append(", pageableCount=");
        e.D(stringBuilder0, v, ", totalCount=", v1, ", searchCtx=");
        stringBuilder0.append(s);
        stringBuilder0.append(", isInit=");
        return z.l(stringBuilder0, this.f, ")");
    }
}

