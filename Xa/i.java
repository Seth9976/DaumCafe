package Xa;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;

public final class i {
    public i(s s0) {
        super();
    }

    public final j builder(Cafe cafe0, Board board0) {
        j j0 = new j();
        j0.setCafe(cafe0);
        j0.setBoard(board0);
        return j0;
    }

    public final String getTAG() {
        return l.access$getTAG$cp();
    }
}

