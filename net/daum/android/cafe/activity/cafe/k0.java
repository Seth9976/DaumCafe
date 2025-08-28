package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;

public final class k0 extends A0 {
    public static final int $stable = 8;
    public final Board a;

    public k0(Board board0) {
        A.checkNotNullParameter(board0, "board");
        super(null);
        this.a = board0;
    }

    public final Board component1() {
        return this.a;
    }

    public final k0 copy(Board board0) {
        A.checkNotNullParameter(board0, "board");
        return new k0(board0);
    }

    public static k0 copy$default(k0 k00, Board board0, int v, Object object0) {
        if((v & 1) != 0) {
            board0 = k00.a;
        }
        return k00.copy(board0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k0 ? A.areEqual(this.a, ((k0)object0).a) : false;
    }

    public final Board getBoard() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "GoBoard(board=" + this.a + ")";
    }
}

