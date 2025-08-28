package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;

public final class v implements w {
    public static final int $stable;
    public final a a;

    public v(a a0) {
        A.checkNotNullParameter(a0, "notMatchAction");
        super();
        this.a = a0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.composable.util.w
    public boolean filter(String s) {
        A.checkNotNullParameter(s, "value");
        if(s.length() == 0 || new Regex("^[a-zA-Zㄱ-ㅎ가-힣0-9_ㅏ-ㅣ\\u318D\\u119E\\u11A2\\u2022\\u2025a\\u00B7\\uFE55]+$").matches(s)) {
            return true;
        }
        this.a.invoke();
        return false;
    }
}

