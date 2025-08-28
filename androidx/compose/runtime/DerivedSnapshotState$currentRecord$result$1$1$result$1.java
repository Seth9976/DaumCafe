package androidx.compose.runtime;

import U7.l;
import androidx.collection.Y;
import androidx.compose.runtime.internal.d;
import androidx.compose.runtime.snapshots.M;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DerivedSnapshotState.currentRecord.result.1.1.result.1 extends Lambda implements l {
    final d $calculationLevelRef;
    final int $nestedCalculationLevel;
    final Y $newDependencies;

    public DerivedSnapshotState.currentRecord.result.1.1.result.1(T t0, d d0, Y y0, int v) {
        T.this = t0;
        this.$calculationLevelRef = d0;
        this.$newDependencies = y0;
        this.$nestedCalculationLevel = v;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(object0);
        return L.INSTANCE;
    }

    public final void invoke(Object object0) {
        if(object0 == T.this) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if(object0 instanceof M) {
            int v = this.$newDependencies.getOrDefault(object0, 0x7FFFFFFF);
            this.$newDependencies.set(object0, Math.min(this.$calculationLevelRef.getElement() - this.$nestedCalculationLevel, v));
        }
    }
}

