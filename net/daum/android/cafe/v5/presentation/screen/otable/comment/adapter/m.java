package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import kotlin.jvm.internal.A;

public class m extends w {
    public static final int $stable;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;

    public m(String s, int v, int v1, boolean z) {
        A.checkNotNullParameter(s, "actionId");
        super(OtableCommentsAdapter.LocalItem.ViewType.BlindWithAction, null);
        this.b = s;
        this.c = v;
        this.d = v1;
        this.e = z;
    }

    public final String getActionId() {
        return this.b;
    }

    public final int getActionResId() {
        return this.d;
    }

    public final int getResId() {
        return this.c;
    }

    public final boolean isReply() {
        return this.e;
    }
}

