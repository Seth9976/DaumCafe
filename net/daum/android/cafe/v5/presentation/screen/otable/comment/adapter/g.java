package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Ib.W1;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.A;

public final class g extends z {
    public final W1 b;

    public g(W1 w10) {
        A.checkNotNullParameter(w10, "binding");
        ConstraintLayout constraintLayout0 = w10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0);
        this.b = w10;
    }

    public final void bind(l l0) {
        A.checkNotNullParameter(l0, "item");
        this.b.tvBlindForReason.setGravity(l0.getGravity());
        this.b.tvBlindForReason.setText(l0.getResId());
    }
}

