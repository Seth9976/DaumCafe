package net.daum.android.cafe.extension;

import U6.p;
import kotlin.jvm.internal.A;

public abstract class z {
    public static final void hideIfShowing(p p0) {
        A.checkNotNullParameter(p0, "<this>");
        if(p0.isShowing()) {
            p0.hide();
        }
    }
}

