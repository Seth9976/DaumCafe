package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.3 extends Lambda implements r {
    final List $items;
    final l $onAction$inlined;

    public OtableSearchCommentResultScreenKt.useSearchCommentListItems..inlined.itemsIndexed.default.3(List list0, l l0) {
        this.$items = list0;
        this.$onAction$inlined = l0;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(b b0, int v, o o0, int v1) {
        int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o0).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        y y0 = (y)this.$items.get(v);
        ((s)o0).startReplaceGroup(1373280937);
        boolean z = ((s)o0).changed(this.$onAction$inlined);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new m(this.$onAction$inlined);
            ((s)o0).updateRememberedValue(object0);
        }
        h.OtableSearchCommentListItem(y0, ((l)object0), ((s)o0), 0);
        K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, ((s)o0), 0, 7);
        ((s)o0).endReplaceGroup();
    }
}

