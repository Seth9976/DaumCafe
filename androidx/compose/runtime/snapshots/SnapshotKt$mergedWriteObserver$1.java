package androidx.compose.runtime.snapshots;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "state", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnapshotKt.mergedWriteObserver.1 extends Lambda implements l {
    final l $parentObserver;
    final l $writeObserver;

    public SnapshotKt.mergedWriteObserver.1(l l0, l l1) {
        this.$writeObserver = l0;
        this.$parentObserver = l1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(object0);
        return L.INSTANCE;
    }

    public final void invoke(Object object0) {
        this.$writeObserver.invoke(object0);
        this.$parentObserver.invoke(object0);
    }
}

