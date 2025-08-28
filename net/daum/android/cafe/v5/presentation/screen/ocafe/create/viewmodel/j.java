package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import kotlin.jvm.internal.A;

public final class j extends n {
    public static final int $stable;
    public final String a;

    public j(String s) {
        A.checkNotNullParameter(s, "name");
        super(null);
        this.a = s;
    }

    public final String getName() {
        return this.a;
    }
}

