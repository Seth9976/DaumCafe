package net.daum.android.cafe.activity.search.result.comment;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public List a;
    public boolean b;
    public int c;
    public int d;
    public final boolean e;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(List list0, boolean z, int v, int v1, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.a = list0;
        this.b = z;
        this.c = v;
        this.d = v1;
        this.e = z1;
    }

    public e(List list0, boolean z, int v, int v1, boolean z1, int v2, s s0) {
        if((v2 & 16) != 0) {
            z1 = false;
        }
        this(list0, z, v, v1, z1);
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

    public final boolean component5() {
        return this.e;
    }

    public final e copy(List list0, boolean z, int v, int v1, boolean z1) {
        A.checkNotNullParameter(list0, "list");
        return new e(list0, z, v, v1, z1);
    }

    public static e copy$default(e e0, List list0, boolean z, int v, int v1, boolean z1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = e0.a;
        }
        if((v2 & 2) != 0) {
            z = e0.b;
        }
        if((v2 & 4) != 0) {
            v = e0.c;
        }
        if((v2 & 8) != 0) {
            v1 = e0.d;
        }
        if((v2 & 16) != 0) {
            z1 = e0.e;
        }
        return e0.copy(list0, z, v, v1, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        if(this.b != ((e)object0).b) {
            return false;
        }
        if(this.c != ((e)object0).c) {
            return false;
        }
        return this.d == ((e)object0).d ? this.e == ((e)object0).e : false;
    }

    public final List getList() {
        return this.a;
    }

    public final int getPageableCount() {
        return this.c;
    }

    public final int getTotalCount() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.e) + j0.c(this.d, j0.c(this.c, j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F), 0x1F);
    }

    public final boolean isInit() {
        return this.e;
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

    public final void setTotalCount(int v) {
        this.d = v;
    }

    @Override
    public String toString() {
        List list0 = this.a;
        boolean z = this.b;
        int v = this.c;
        int v1 = this.d;
        StringBuilder stringBuilder0 = new StringBuilder("SearchCommentResult(list=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", isMore=");
        stringBuilder0.append(z);
        stringBuilder0.append(", pageableCount=");
        B.e.D(stringBuilder0, v, ", totalCount=", v1, ", isInit=");
        return z.l(stringBuilder0, this.e, ")");
    }
}

