package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable;

import U7.a;
import U7.l;
import kotlin.L;

public final class d implements a {
    public final l b;
    public final net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.l c;

    public d(l l0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.l l1) {
        super();
        this.b = l0;
        this.c = l1;
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        String s = this.c.getProfileId();
        this.b.invoke(s);
    }
}

