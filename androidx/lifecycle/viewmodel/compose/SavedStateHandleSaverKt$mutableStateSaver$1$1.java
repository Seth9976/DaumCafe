package androidx.lifecycle.viewmodel.compose;

import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.M1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.l;
import androidx.compose.runtime.snapshots.x;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/runtime/D0;", "state", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/runtime/D0;)Landroidx/compose/runtime/D0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SavedStateHandleSaverKt.mutableStateSaver.1.1 extends Lambda implements p {
    final i $this_with;

    public SavedStateHandleSaverKt.mutableStateSaver.1.1(i i0) {
        this.$this_with = i0;
        super(2);
    }

    public final D0 invoke(l l0, D0 d00) {
        A.checkNotNullParameter(l0, "$this$Saver");
        A.checkNotNullParameter(d00, "state");
        if(!(d00 instanceof x)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        Object object0 = d00.getValue();
        Object object1 = this.$this_with.save(l0, object0);
        M1 m10 = ((x)d00).getPolicy();
        A.checkNotNull(m10, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
        return N1.mutableStateOf(object1, m10);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((D0)object1));
    }
}

