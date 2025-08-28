package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k0 {
    public k0(s s0) {
        super();
    }

    public final w0 from(U0 u00, boolean z, OtablePostViewType otablePostViewType0) {
        A.checkNotNullParameter(u00, "post");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        if(z) {
            if(u00.getPostStatus().isNormal()) {
                return o0.INSTANCE;
            }
            if(u00.isMyPost()) {
                return u00.getCommentCount() == 0 ? q0.INSTANCE : r0.INSTANCE;
            }
            return u00.getCommentCount() == 0 ? s0.INSTANCE : t0.INSTANCE;
        }
        if(otablePostViewType0 == OtablePostViewType.POPULAR_TABLE_POST) {
            return p0.INSTANCE;
        }
        return u00.getPostStatus().isNormal() ? l0.INSTANCE : m0.INSTANCE;
    }
}

