package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class m {
    public m(s s0) {
        super();
    }

    public final String getTAG() {
        return p.access$getTAG$cp();
    }

    public final p newInstance(q q0, OtablePostComment otablePostComment0, n n0) {
        A.checkNotNullParameter(q0, "authParam");
        A.checkNotNullParameter(otablePostComment0, "comment");
        A.checkNotNullParameter(n0, "listener");
        return new p(q0, otablePostComment0, n0, null);
    }
}

