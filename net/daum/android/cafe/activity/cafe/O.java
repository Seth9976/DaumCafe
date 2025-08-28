package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;

public final class o extends p {
    public static final int $stable = 8;
    public final Board a;

    public o(Board board0) {
        A.checkNotNullParameter(board0, "board");
        super(null);
        this.a = board0;
    }

    public final Board getBoard() {
        return this.a;
    }
}

