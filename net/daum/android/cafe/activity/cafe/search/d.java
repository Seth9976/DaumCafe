package net.daum.android.cafe.activity.cafe.search;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.search.SearchableBoard;

public final class d {
    public d(s s0) {
        super();
    }

    public final e from(Board board0) {
        if(board0 != null) {
            String s = board0.getFldid();
            if((s == null || s.length() <= 0 ? null : board0) != null) {
                String s1 = board0.getFldid();
                A.checkNotNullExpressionValue(s1, "getFldid(...)");
                String s2 = board0.getName();
                A.checkNotNullExpressionValue(s2, "getName(...)");
                return new e(s1, s2);
            }
        }
        return null;
    }

    public final e from(SearchableBoard searchableBoard0) {
        A.checkNotNullParameter(searchableBoard0, "board");
        return new e(searchableBoard0.getFldid(), searchableBoard0.getFldname());
    }
}

