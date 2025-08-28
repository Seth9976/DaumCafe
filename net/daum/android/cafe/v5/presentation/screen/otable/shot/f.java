package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import android.content.Context;
import kotlin.jvm.internal.A;

public abstract class f extends h {
    public static final int $stable;
    public final int a;

    public f(int v) {
        super(null);
        this.a = v;
    }

    public int getResId() {
        return this.a;
    }

    public String message(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(this.getResId());
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }
}

