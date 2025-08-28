package net.daum.android.cafe.v5.presentation.screen.view;

import androidx.compose.runtime.Y;

public final class n implements Y {
    public final OcafeInputTextLayoutComposeView a;

    public n(OcafeInputTextLayoutComposeView ocafeInputTextLayoutComposeView0) {
        this.a = ocafeInputTextLayoutComposeView0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.C.onComplete();
    }
}

