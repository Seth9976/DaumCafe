package androidx.compose.foundation.text;

import U7.p;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.K;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0005\u001A\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "", "it", "invoke", "(Landroidx/compose/runtime/saveable/l;J)Ljava/lang/Long;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTextKt.selectionIdSaver.1 extends Lambda implements p {
    final I $selectionRegistrar;

    public BasicTextKt.selectionIdSaver.1(I i0) {
        this.$selectionRegistrar = i0;
        super(2);
    }

    // 去混淆评级： 低(20)
    public final Long invoke(l l0, long v) {
        return K.hasSelection(this.$selectionRegistrar, v) ? v : null;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((Number)object1).longValue());
    }
}

