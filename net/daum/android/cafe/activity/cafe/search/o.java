package net.daum.android.cafe.activity.cafe.search;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class o extends q {
    public static final int $stable = 8;
    public final List a;

    public o(List list0) {
        A.checkNotNullParameter(list0, "boardList");
        super(null);
        this.a = list0;
    }

    public final List component1() {
        return this.a;
    }

    public final o copy(List list0) {
        A.checkNotNullParameter(list0, "boardList");
        return new o(list0);
    }

    public static o copy$default(o o0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = o0.a;
        }
        return o0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? A.areEqual(this.a, ((o)object0).a) : false;
    }

    public final List getBoardList() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("ShowBoardMultiSelectDialog(boardList="), this.a, ")");
    }
}

