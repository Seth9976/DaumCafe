package net.daum.android.cafe.v5.presentation.screen.view;

import kotlin.jvm.internal.s;

public abstract class t {
    public static final int $stable;
    public static final p Companion;
    public final int a;

    static {
        t.Companion = new p(null);
    }

    public t(int v, s s0) {
        super();
        this.a = v;
    }

    public final int getResDefaultImage() {
        return this.a;
    }

    public boolean hasProfile() {
        return false;
    }
}

