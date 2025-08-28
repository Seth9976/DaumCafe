package androidx.compose.material3.carousel;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/carousel/t;", "Lkotlin/L;", "invoke", "(Landroidx/compose/material3/carousel/t;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class StrategyKt.moveKeylineAndCreateShiftedKeylineList.1 extends Lambda implements l {
    final int $dstIndex;
    final r $from;
    final int $srcIndex;

    public StrategyKt.moveKeylineAndCreateShiftedKeylineList.1(r r0, int v, int v1) {
        this.$from = r0;
        this.$srcIndex = v;
        this.$dstIndex = v1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((t)object0));
        return L.INSTANCE;
    }

    public final void invoke(t t0) {
        List list0 = B.access$move(s0.toMutableList(this.$from), this.$srcIndex, this.$dstIndex);
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p p0 = (p)list0.get(v1);
            ((v)t0).add(p0.getSize(), p0.isAnchor());
        }
    }
}

