package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;

public final class m implements a {
    public final int b;
    public final o c;

    public m(o o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return Boolean.valueOf(S0.getExpanded(this.c.b));
            }
            case 1: {
                return this.c.b.getCollapsedFraction() > 0.3f;
            }
            default: {
                return this.c.b.getCollapsedFraction() < 0.5f;
            }
        }
    }
}

