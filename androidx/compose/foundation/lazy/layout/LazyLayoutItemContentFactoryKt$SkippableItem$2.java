package androidx.compose.foundation.lazy.layout;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutItemContentFactoryKt.SkippableItem.2 extends Lambda implements p {
    final int $$changed;
    final int $index;
    final J $itemProvider;
    final Object $key;
    final Object $saveableStateHolder;

    public LazyLayoutItemContentFactoryKt.SkippableItem.2(J j0, Object object0, int v, Object object1, int v1) {
        this.$itemProvider = j0;
        this.$saveableStateHolder = object0;
        this.$index = v;
        this.$key = object1;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        I.access$SkippableItem-JVlU9Rs(this.$itemProvider, this.$saveableStateHolder, this.$index, this.$key, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

