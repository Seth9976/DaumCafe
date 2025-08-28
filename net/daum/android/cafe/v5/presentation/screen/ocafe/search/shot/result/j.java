package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.a;
import androidx.compose.runtime.D0;
import kotlin.L;

public final class j implements a {
    public final int b;
    public final D0 c;

    public j(D0 d00, int v) {
        this.b = v;
        this.c = d00;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.setValue(Boolean.TRUE);
            return L.INSTANCE;
        }
        return OcafeSearchShotResultScreenKt.ShotSearchResultItem.1.1.invokeSuspend$lambda$1(this.c);
    }
}

