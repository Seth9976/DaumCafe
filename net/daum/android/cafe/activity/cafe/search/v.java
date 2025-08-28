package net.daum.android.cafe.activity.cafe.search;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Board;

public abstract class v {
    public static final int $stable;
    public static final s Companion;
    public final Board a;
    public final List b;

    static {
        v.Companion = new s(null);
        v.$stable = 8;
    }

    public v(Board board0, List list0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            board0 = null;
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(board0, list0, null);
    }

    public v(Board board0, List list0, kotlin.jvm.internal.s s0) {
        super();
        this.a = board0;
        this.b = list0;
    }

    public final String fldName(Context context0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        if(this instanceof r) {
            return "";
        }
        if(this instanceof u) {
            s = ((u)this).getSelectedBoard().getName();
            A.checkNotNullExpressionValue(s, "getName(...)");
            return s;
        }
        if(!(this instanceof t)) {
            throw new NoWhenBranchMatchedException();
        }
        s = context0.getString(Z0.name_count, new Object[]{((e)s0.first(((t)this).getSelectedBoardList())).getFldName(), ((int)(((t)this).getSelectedBoardList().size() - 1))});
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    public final String getFldId() {
        Board board0 = this.getSelectedBoard();
        if(board0 != null) {
            String s = board0.getFldid();
            return s == null ? "" : s;
        }
        return "";
    }

    public final List getFldIdList() {
        Iterable iterable0 = this.getSelectedBoardList();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(((e)object0).getFldId());
        }
        return list0;
    }

    public Board getSelectedBoard() {
        return this.a;
    }

    public List getSelectedBoardList() {
        return this.b;
    }

    public final boolean isAllBoard() {
        return this instanceof r;
    }

    // 去混淆评级： 低(20)
    public final boolean isDetailedSearchEnabled() {
        return !(this instanceof u) || !((u)this).getSelectedBoardList().isEmpty() ? 1 : 0;
    }

    public final boolean isMemoBoard() {
        Board board0 = this.getSelectedBoard();
        return board0 != null && board0.isMemoBoard();
    }

    public final boolean isMultiBoard() {
        return this instanceof t;
    }
}

