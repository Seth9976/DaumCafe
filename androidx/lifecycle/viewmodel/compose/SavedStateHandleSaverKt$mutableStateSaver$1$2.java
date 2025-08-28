package androidx.lifecycle.viewmodel.compose;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.M1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.snapshots.x;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0006\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00002\u000E\u0010\u0003\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/runtime/D0;", "", "it", "invoke", "(Landroidx/compose/runtime/D0;)Landroidx/compose/runtime/D0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SavedStateHandleSaverKt.mutableStateSaver.1.2 extends Lambda implements l {
    final i $this_with;

    public SavedStateHandleSaverKt.mutableStateSaver.1.2(i i0) {
        this.$this_with = i0;
        super(1);
    }

    public final D0 invoke(D0 d00) {
        Object object1;
        A.checkNotNullParameter(d00, "it");
        if(!(d00 instanceof x)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(d00.getValue() == null) {
            object1 = null;
        }
        else {
            Object object0 = d00.getValue();
            A.checkNotNull(object0);
            object1 = this.$this_with.restore(object0);
        }
        M1 m10 = ((x)d00).getPolicy();
        A.checkNotNull(m10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.mutableStateSaver$lambda$5?>");
        D0 d01 = N1.mutableStateOf(object1, m10);
        A.checkNotNull(d01, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt.mutableStateSaver$lambda$5>");
        return d01;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((D0)object0));
    }
}

