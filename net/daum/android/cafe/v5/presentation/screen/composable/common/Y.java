package net.daum.android.cafe.v5.presentation.screen.composable.common;

import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public final class y implements a {
    public static final int $stable;
    public final int a;
    public final Integer b;

    public y(int v, Integer integer0) {
        super();
        this.a = v;
        this.b = integer0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.composable.common.a
    public a2 content(boolean z, o o0, int v) {
        int v1;
        ((s)o0).startReplaceGroup(98638808);
        if(z) {
            v1 = this.a;
        }
        else {
            Integer integer0 = this.b;
            v1 = integer0 == null ? this.a : ((int)integer0);
        }
        a2 a20 = N1.rememberUpdatedState(v1, ((s)o0), 0);
        ((s)o0).endReplaceGroup();
        return a20;
    }
}

