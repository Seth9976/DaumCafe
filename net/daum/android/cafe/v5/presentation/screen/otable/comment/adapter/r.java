package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class r extends w {
    public static final int $stable = 8;
    public final OtablePostComment b;

    public r(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "comment");
        super(OtableCommentsAdapter.LocalItem.ViewType.Comment, null);
        this.b = otablePostComment0;
    }

    public final OtablePostComment getComment() {
        return this.b;
    }
}

