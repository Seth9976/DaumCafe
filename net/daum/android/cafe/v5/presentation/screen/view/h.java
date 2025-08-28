package net.daum.android.cafe.v5.presentation.screen.view;

import U7.a;
import android.text.InputFilter;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.W;

public final class h {
    public h(s s0) {
        super();
    }

    public final InputFilter filterKoEn(a a0) {
        A.checkNotNullParameter(a0, "notMatchAction");
        return new W(a0, 1);
    }
}

