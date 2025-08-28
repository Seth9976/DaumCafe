package net.daum.android.cafe.image;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final boolean isOriginalOrImage(String s) {
        A.checkNotNullParameter(s, "optionString");
        return A.areEqual(s, "original") || A.areEqual(s, "image");
    }
}

