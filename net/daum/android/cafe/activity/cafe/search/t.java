package net.daum.android.cafe.activity.cafe.search;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class t extends v {
    public static final int $stable = 8;
    public final List c;

    public t(List list0) {
        A.checkNotNullParameter(list0, "selectedBoardList");
        super(null, list0, 1, null);
        this.c = list0;
    }

    public final List component1() {
        return this.c;
    }

    public final t copy(List list0) {
        A.checkNotNullParameter(list0, "selectedBoardList");
        return new t(list0);
    }

    public static t copy$default(t t0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = t0.c;
        }
        return t0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? A.areEqual(this.c, ((t)object0).c) : false;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.v
    public List getSelectedBoardList() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("MultiBoard(selectedBoardList="), this.c, ")");
    }
}

