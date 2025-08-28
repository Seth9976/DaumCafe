package androidx.compose.foundation.lazy.layout;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyLayoutItemContentFactoryKt.SkippableItem.1 extends Lambda implements p {
    final int $index;
    final J $itemProvider;
    final Object $key;

    public LazyLayoutItemContentFactoryKt.SkippableItem.1(J j0, int v, Object object0) {
        this.$itemProvider = j0;
        this.$index = v;
        this.$key = object0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        this.$itemProvider.Item(this.$index, this.$key, o0, 0);
    }
}

