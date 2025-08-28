package androidx.activity.compose;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ReportDrawnComposition.observeReporter.1 extends Lambda implements a {
    final a $predicate;
    final Ref.BooleanRef $reporterPassed;

    public ReportDrawnComposition.observeReporter.1(Ref.BooleanRef ref$BooleanRef0, a a0) {
        this.$reporterPassed = ref$BooleanRef0;
        this.$predicate = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        this.$reporterPassed.element = ((Boolean)this.$predicate.invoke()).booleanValue();
    }
}

