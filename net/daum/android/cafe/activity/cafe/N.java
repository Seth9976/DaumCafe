package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Board;

public final class n extends p {
    public static final int $stable = 8;
    public final Board a;

    public n() {
        this(null, 1, null);
    }

    public n(Board board0) {
        super(null);
        this.a = board0;
    }

    public n(Board board0, int v, s s0) {
        if((v & 1) != 0) {
            board0 = null;
        }
        this(board0);
    }

    public final Board getBoard() {
        return this.a;
    }
}

