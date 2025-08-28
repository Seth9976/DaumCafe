package net.daum.android.cafe.v5.presentation.screen.view;

import U7.l;
import androidx.compose.runtime.a0;
import androidx.compose.ui.text.input.Y;
import kotlin.jvm.internal.A;

public final class m implements l {
    public final int b;
    public final OcafeInputTextLayoutComposeView c;

    public m(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0, int v) {
        this.b = v;
        this.c = ocafeInputTextLayoutComposeView0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            return OcafeInputTextLayoutComposeView.c(this.c, ((Y)object0));
        }
        A.checkNotNullParameter(((a0)object0), "$this$DisposableEffect");
        return new n(this.c);
    }
}

