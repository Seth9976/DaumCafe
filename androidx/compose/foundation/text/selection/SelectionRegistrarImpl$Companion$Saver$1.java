package androidx.compose.foundation.text.selection;

import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;)Ljava/lang/Long;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SelectionRegistrarImpl.Companion.Saver.1 extends Lambda implements p {
    public static final SelectionRegistrarImpl.Companion.Saver.1 INSTANCE;

    static {
        SelectionRegistrarImpl.Companion.Saver.1.INSTANCE = new SelectionRegistrarImpl.Companion.Saver.1();
    }

    public SelectionRegistrarImpl.Companion.Saver.1() {
        super(2);
    }

    public final Long invoke(l l0, SelectionRegistrarImpl selectionRegistrarImpl0) {
        return SelectionRegistrarImpl.access$getIncrementId$p(selectionRegistrarImpl0).get();
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((SelectionRegistrarImpl)object1));
    }
}

