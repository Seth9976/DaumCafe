package Q9;

import A9.a;
import Ib.r1;
import U7.l;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.model.Comment;

public final class c extends m {
    public static final int $stable;
    public static final b Companion;
    public final r1 b;
    public final l c;
    public final View d;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(r1 r10, l l0) {
        A.checkNotNullParameter(r10, "binding");
        A.checkNotNullParameter(l0, "onClickUnblock");
        ConstraintLayout constraintLayout0 = r10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0, null);
        this.b = r10;
        this.c = l0;
        A.checkNotNullExpressionValue(r10.vHighlight, "vHighlight");
        this.d = r10.vHighlight;
    }

    public final void bind(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        r1 r10 = this.b;
        A.checkNotNullExpressionValue(r10.ivReply, "ivReply");
        int v = comment0.isReply() ? 0 : 8;
        r10.ivReply.setVisibility(v);
        TextView textView0 = r10.tvTitle;
        A.checkNotNullExpressionValue(textView0, "tvTitle");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = textView0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        int v1 = D.dp2px(18);
        ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).setMargins((comment0.isReply() ? 0 : v1), 0, v1, 0);
        textView0.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
        a a0 = new a(11, this, comment0);
        r10.btnUnblock.setOnClickListener(a0);
    }

    public final r1 getBinding() {
        return this.b;
    }

    @Override  // Q9.m
    public View getHighlight() {
        return this.d;
    }

    public final l getOnClickUnblock() {
        return this.c;
    }
}

