package androidx.compose.foundation.lazy.grid;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "it", "", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyGridState.Companion.Saver.2 extends Lambda implements l {
    public static final LazyGridState.Companion.Saver.2 INSTANCE;

    static {
        LazyGridState.Companion.Saver.2.INSTANCE = new LazyGridState.Companion.Saver.2();
    }

    public LazyGridState.Companion.Saver.2() {
        super(1);
    }

    public final LazyGridState invoke(List list0) {
        return new LazyGridState(((Number)list0.get(0)).intValue(), ((Number)list0.get(1)).intValue());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((List)object0));
    }
}

