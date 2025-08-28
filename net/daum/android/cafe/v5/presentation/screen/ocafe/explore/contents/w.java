package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Tc.n;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;

public final class w implements s {
    public static final int $stable = 8;
    public final List a;
    public final n b;
    public int c;

    public w() {
        this(null, null, 0, 7, null);
    }

    public w(List list0, n n0, int v) {
        A.checkNotNullParameter(list0, "allTableIds");
        A.checkNotNullParameter(n0, "pagingItems");
        super();
        this.a = list0;
        this.b = n0;
        this.c = v;
    }

    public w(List list0, n n0, int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 2) != 0) {
            n0 = new n(null, null, 3, null);
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(list0, n0, v);
    }

    public final List component1() {
        return this.a;
    }

    public final n component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final w copy(List list0, n n0, int v) {
        A.checkNotNullParameter(list0, "allTableIds");
        A.checkNotNullParameter(n0, "pagingItems");
        return new w(list0, n0, v);
    }

    public static w copy$default(w w0, List list0, n n0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = w0.a;
        }
        if((v1 & 2) != 0) {
            n0 = w0.b;
        }
        if((v1 & 4) != 0) {
            v = w0.c;
        }
        return w0.copy(list0, n0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        if(!A.areEqual(this.a, ((w)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((w)object0).b) ? this.c == ((w)object0).c : false;
    }

    public final List getAllTableIds() {
        return this.a;
    }

    public final n getPagingItems() {
        return this.b;
    }

    public final int getPagingStartIndex() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    public final int itemCount() {
        return this.b.getItems().size();
    }

    public final void setPagingStartIndex(int v) {
        this.c = v;
    }

    @Override
    public String toString() {
        return "TableCategoryUiState(allTableIds=" + this.a + ", pagingItems=" + this.b + ", pagingStartIndex=" + this.c + ")";
    }
}

