package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import kotlin.jvm.internal.A;

public final class i extends z {
    public final e b;

    public i(e e0) {
        A.checkNotNullParameter(e0, "commentItemView");
        super(e0.itemView());
        this.b = e0;
    }

    public final void bind(r r0, boolean z) {
        A.checkNotNullParameter(r0, "comment");
        boolean z1 = r0.getComment().getAndResetHightLight();
        this.b.bind(r0, z1, z);
    }
}

