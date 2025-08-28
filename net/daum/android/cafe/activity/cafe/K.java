package net.daum.android.cafe.activity.cafe;

import net.daum.android.cafe.model.Board;

public final class k extends p {
    public static final int $stable = 8;
    public final Board a;
    public final String b;
    public final String c;

    public k(Board board0, String s, String s1) {
        super(null);
        this.a = board0;
        this.b = s;
        this.c = s1;
    }

    public final Board getBoard() {
        return this.a;
    }

    public final String getHeadContent() {
        return this.b;
    }

    public final String getSortType() {
        return this.c;
    }
}

