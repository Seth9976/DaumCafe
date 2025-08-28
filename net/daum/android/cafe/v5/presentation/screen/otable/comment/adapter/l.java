package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

public class l extends w {
    public static final int $stable;
    public final int b;
    public final int c;

    public l(int v, int v1) {
        super(OtableCommentsAdapter.LocalItem.ViewType.Blind, null);
        this.b = v;
        this.c = v1;
    }

    public final int getGravity() {
        return this.c;
    }

    public final int getResId() {
        return this.b;
    }
}

