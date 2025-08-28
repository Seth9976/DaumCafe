package androidx.compose.foundation;

import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/ScrollState;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/ScrollState;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ScrollState.Companion.Saver.1 extends Lambda implements p {
    public static final ScrollState.Companion.Saver.1 INSTANCE;

    static {
        ScrollState.Companion.Saver.1.INSTANCE = new ScrollState.Companion.Saver.1();
    }

    public ScrollState.Companion.Saver.1() {
        super(2);
    }

    public final Integer invoke(l l0, ScrollState scrollState0) {
        return scrollState0.getValue();
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((ScrollState)object1));
    }
}

