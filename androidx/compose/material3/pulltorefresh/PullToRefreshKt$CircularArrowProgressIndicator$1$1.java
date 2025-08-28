package androidx.compose.material3.pulltorefresh;

import U7.a;
import U7.l;
import Z7.A;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.j;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PullToRefreshKt.CircularArrowProgressIndicator.1.1 extends Lambda implements l {
    final a $progress;

    public PullToRefreshKt.CircularArrowProgressIndicator.1.1(a a0) {
        this.$progress = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        SemanticsPropertiesKt.setProgressBarRangeInfo(w0, new j(((Number)this.$progress.invoke()).floatValue(), A.rangeTo(0.0f, 1.0f), 0));
    }
}

