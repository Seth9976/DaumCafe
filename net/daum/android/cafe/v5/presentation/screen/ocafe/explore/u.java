package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.composable.util.h;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;

public final class u implements a {
    public final n b;
    public final l c;

    public u(n n0, l l0) {
        super();
        this.b = n0;
        this.c = l0;
    }

    @Override  // U7.a
    public final Object invoke() {
        TiaraSectionKt.clickCode$default(this.b, Layer.create_btn_2, null, null, null, 14, null);
        this.c.navigate(h.INSTANCE);
        return L.INSTANCE;
    }
}

