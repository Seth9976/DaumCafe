package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Ib.X1;
import U7.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.select.fragment.adapter.type.a;
import net.daum.android.cafe.extension.ViewKt;

public final class h extends z {
    public final X1 b;

    public h(X1 x10) {
        A.checkNotNullParameter(x10, "binding");
        ConstraintLayout constraintLayout0 = x10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0);
        this.b = x10;
    }

    public final void bind(m m0, l l0) {
        A.checkNotNullParameter(m0, "item");
        A.checkNotNullParameter(l0, "onAction");
        ViewKt.setVisibleOrGone(this.b.ivReply, m0.isReply());
        this.b.tvBlindForReason.setText(m0.getResId());
        this.b.tvBlindAction.setText(m0.getActionResId());
        A.checkNotNullExpressionValue(this.b.tvBlindAction, "tvBlindAction");
        a a0 = new a(28, l0, m0);
        ViewKt.onClick$default(this.b.tvBlindAction, 0L, 0, false, false, false, a0, 0x1F, null);
    }
}

