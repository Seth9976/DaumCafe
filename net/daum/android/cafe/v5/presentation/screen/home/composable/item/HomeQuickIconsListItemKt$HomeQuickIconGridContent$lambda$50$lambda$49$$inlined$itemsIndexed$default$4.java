package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/grid/LazyGridItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class HomeQuickIconsListItemKt.HomeQuickIconGridContent.lambda.50.lambda.49..inlined.itemsIndexed.default.4 extends Lambda implements r {
    final List $items;
    final l $onItemClick$inlined;

    public HomeQuickIconsListItemKt.HomeQuickIconGridContent.lambda.50.lambda.49..inlined.itemsIndexed.default.4(List list0, l l0) {
        this.$items = list0;
        this.$onItemClick$inlined = l0;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((o)object0), ((Number)object1).intValue(), ((androidx.compose.runtime.o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v, androidx.compose.runtime.o o1, int v1) {
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(o0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            return;
        }
        QuickIcon homeQuickIconsItem$QuickIcon0 = (QuickIcon)this.$items.get(v);
        ((s)o1).startReplaceGroup(0xD93AF81A);
        b0.access$HomeQuickIconGridItem(homeQuickIconsItem$QuickIcon0, this.$onItemClick$inlined, ((s)o1), 0);
        ((s)o1).endReplaceGroup();
    }
}

