package net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final OcafeProfileGuideDialog create(b b0) {
        A.checkNotNullParameter(b0, "listener");
        OcafeProfileGuideDialog ocafeProfileGuideDialog0 = new OcafeProfileGuideDialog();
        ocafeProfileGuideDialog0.setListener(b0);
        return ocafeProfileGuideDialog0;
    }

    public final String getTAG() {
        return OcafeProfileGuideDialog.d;
    }
}

