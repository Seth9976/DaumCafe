package androidx.compose.foundation.lazy.staggeredgrid;

import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.s;
import androidx.compose.ui.unit.LayoutDirection;
import g0.c;
import g0.e;
import g0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg0/e;", "Lg0/c;", "constraints", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "invoke-0kLqBqw", "(Lg0/e;J)Landroidx/compose/foundation/lazy/staggeredgrid/y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridDslKt.rememberColumnSlots.1.1 extends Lambda implements p {
    final D $columns;
    final O0 $contentPadding;
    final s $horizontalArrangement;

    public LazyStaggeredGridDslKt.rememberColumnSlots.1.1(O0 o00, D d0, s s0) {
        this.$contentPadding = o00;
        this.$horizontalArrangement = s0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke-0kLqBqw(((e)object0), ((c)object1).unbox-impl());
    }

    public final y invoke-0kLqBqw(e e0, long v) {
        if(c.getMaxWidth-impl(v) == 0x7FFFFFFF) {
            throw new IllegalArgumentException("LazyVerticalStaggeredGrid\'s width should be bound by parent.");
        }
        float f = PaddingKt.calculateStartPadding(this.$contentPadding, LayoutDirection.Ltr);
        e0.roundToPx-0680j_4(j.constructor-impl(PaddingKt.calculateEndPadding(this.$contentPadding, LayoutDirection.Ltr) + f));
        e0.roundToPx-0680j_4(this.$horizontalArrangement.getSpacing-D9Ej5fM());
        throw null;
    }
}

