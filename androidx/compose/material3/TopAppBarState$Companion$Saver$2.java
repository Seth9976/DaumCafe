package androidx.compose.material3;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "Landroidx/compose/material3/W2;", "invoke", "(Ljava/util/List;)Landroidx/compose/material3/W2;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TopAppBarState.Companion.Saver.2 extends Lambda implements l {
    public static final TopAppBarState.Companion.Saver.2 INSTANCE;

    static {
        TopAppBarState.Companion.Saver.2.INSTANCE = new TopAppBarState.Companion.Saver.2();
    }

    public TopAppBarState.Companion.Saver.2() {
        super(1);
    }

    public final W2 invoke(List list0) {
        return new W2(((Number)list0.get(0)).floatValue(), ((Number)list0.get(1)).floatValue(), ((Number)list0.get(2)).floatValue());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((List)object0));
    }
}

