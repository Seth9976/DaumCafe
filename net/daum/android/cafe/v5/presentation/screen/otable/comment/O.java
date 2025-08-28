package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import A7.g;
import U7.l;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class o implements g {
    public final int b;
    public final l c;

    public o(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        l l0 = this.c;
        switch(this.b) {
            case 0: {
                ((n)l0).invoke(object0);
                return;
            }
            case 1: {
                ((O)l0).invoke(object0);
                return;
            }
            default: {
                ((i)l0).invoke(object0);
            }
        }
    }
}

