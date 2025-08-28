package net.daum.android.cafe.activity.cafe.search;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;

public final class u extends v {
    public static final int $stable = 8;
    public final Board c;
    public final List d;

    public u(Board board0, List list0) {
        A.checkNotNullParameter(board0, "selectedBoard");
        A.checkNotNullParameter(list0, "selectedBoardList");
        super(board0, list0, null);
        this.c = board0;
        this.d = list0;
    }

    public final Board component1() {
        return this.c;
    }

    public final List component2() {
        return this.d;
    }

    public final u copy(Board board0, List list0) {
        A.checkNotNullParameter(board0, "selectedBoard");
        A.checkNotNullParameter(list0, "selectedBoardList");
        return new u(board0, list0);
    }

    public static u copy$default(u u0, Board board0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            board0 = u0.c;
        }
        if((v & 2) != 0) {
            list0 = u0.d;
        }
        return u0.copy(board0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        return A.areEqual(this.c, ((u)object0).c) ? A.areEqual(this.d, ((u)object0).d) : false;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.v
    public Board getSelectedBoard() {
        return this.c;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.v
    public List getSelectedBoardList() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + this.c.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "SingleBoard(selectedBoard=" + this.c + ", selectedBoardList=" + this.d + ")";
    }
}

