package androidx.glance.appwidget.lazy;

import U7.p;
import androidx.compose.runtime.o;
import androidx.glance.layout.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyVerticalGridKt.LazyVerticalGridItem.3 extends Lambda implements p {
    final int $$changed;
    final f $alignment;
    final p $content;
    final long $itemId;

    public LazyVerticalGridKt.LazyVerticalGridItem.3(long v, f f0, p p0, int v1) {
        this.$itemId = v;
        this.$alignment = f0;
        this.$content = p0;
        this.$$changed = v1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        LazyVerticalGridKt.access$LazyVerticalGridItem(this.$itemId, this.$alignment, this.$content, o0, this.$$changed | 1);
    }
}

