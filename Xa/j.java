package Xa;

import android.os.Bundle;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;

public final class j {
    public static final int $stable = 8;
    public final Bundle a;

    public j() {
        super();
        this.a = new Bundle();
    }

    public final l build() {
        l l0 = new l();
        l0.setArguments(this.a);
        return l0;
    }

    public final j needAlreadyAddedBoard() {
        this.a.putBoolean("needAlreadyAddedBoards", true);
        return this;
    }

    public final j setBoard(Board board0) {
        this.a.putSerializable("SelectedCafeInBoard", board0);
        return this;
    }

    public final j setCafe(Cafe cafe0) {
        this.a.putSerializable("SelectedCafe", cafe0);
        return this;
    }

    public final j setDefaultCount(int v) {
        this.a.putInt("SelectedCount", v);
        return this;
    }
}

