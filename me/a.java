package me;

import ge.s;
import kotlin.jvm.internal.A;

public final class a implements c {
    public a() {
        super();
    }

    @Override  // me.c
    public void log(String s) {
        A.checkNotNullParameter(s, "message");
        s.log$default(s.Companion.get(), s, 0, null, 6, null);
    }
}

