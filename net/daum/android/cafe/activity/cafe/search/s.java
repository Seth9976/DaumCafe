package net.daum.android.cafe.activity.cafe.search;

import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final v from(Board board0, List list0) {
        A.checkNotNullParameter(list0, "selectedBoardList");
        if(board0 != null) {
            return new u(board0, list0);
        }
        return !list0.isEmpty() ? new t(list0) : r.INSTANCE;
    }

    public static v from$default(s s0, Board board0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            board0 = null;
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        return s0.from(board0, list0);
    }
}

