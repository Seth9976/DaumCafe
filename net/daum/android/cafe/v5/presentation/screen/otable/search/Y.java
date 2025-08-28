package net.daum.android.cafe.v5.presentation.screen.otable.search;

import Ib.H0;

public final class y implements Runnable {
    public final H0 b;
    public final OtableSearchFragment c;

    public y(H0 h00, OtableSearchFragment otableSearchFragment0) {
        super();
        this.b = h00;
        this.c = otableSearchFragment0;
    }

    @Override
    public final void run() {
        this.b.viewSearchBar.moveCursorToEnd();
        this.c.getInputManager().showSoftInput(this.b.viewSearchBar.getEditText(), 1);
    }
}

