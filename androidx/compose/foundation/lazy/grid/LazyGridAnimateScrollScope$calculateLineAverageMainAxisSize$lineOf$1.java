package androidx.compose.foundation.lazy.grid;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyGridAnimateScrollScope.calculateLineAverageMainAxisSize.lineOf.1 extends Lambda implements l {
    final boolean $isVertical;
    final List $visibleItems;

    public LazyGridAnimateScrollScope.calculateLineAverageMainAxisSize.lineOf.1(boolean z, List list0) {
        this.$isVertical = z;
        this.$visibleItems = list0;
        super(1);
    }

    // 去混淆评级： 低(20)
    public final Integer invoke(int v) {
        return this.$isVertical ? ((v)(((m)this.$visibleItems.get(v)))).getRow() : ((v)(((m)this.$visibleItems.get(v)))).getColumn();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

