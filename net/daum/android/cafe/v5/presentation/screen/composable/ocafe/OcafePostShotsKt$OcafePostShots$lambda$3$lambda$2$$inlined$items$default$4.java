package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import B.j;
import B.k;
import U7.a;
import U7.l;
import U7.r;
import androidx.compose.foundation.lazy.b;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.D;
import androidx.compose.material3.w2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import ud.c;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/LazyDslKt$items$4"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class OcafePostShotsKt.OcafePostShots.lambda.3.lambda.2..inlined.items.default.4 extends Lambda implements r {
    final List $items;
    final l $onClickShot$inlined;
    final String $searchedShot$inlined;

    public OcafePostShotsKt.OcafePostShots.lambda.3.lambda.2..inlined.items.default.4(List list0, l l0, String s) {
        this.$items = list0;
        this.$onClickShot$inlined = l0;
        this.$searchedShot$inlined = s;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(b b0, int v, o o0, int v1) {
        int v2 = (v1 & 6) == 0 ? v1 | (((s)o0).changed(b0) ? 4 : 2) : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o0).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        String s = (String)this.$items.get(v);
        ((s)o0).startReplaceGroup(0xECC734D2);
        j j0 = k.RoundedCornerShape(50);
        long v3 = c.INSTANCE.getColors(((s)o0), 6).getBgShot(((s)o0), 0);
        long v4 = c.INSTANCE.getColors(((s)o0), 6).getType1(((s)o0), 0);
        D d0 = w2.INSTANCE.suggestionChipColors-5tl4gsc(v3, v4, 0L, 0L, 0L, 0L, ((s)o0), w2.$stable << 18, 60);
        boolean z = ((s)o0).changed(this.$onClickShot$inlined);
        boolean z1 = ((s)o0).changed(s);
        Object object0 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.k(this.$onClickShot$inlined, s);
            ((s)o0).updateRememberedValue(object0);
        }
        ChipKt.SuggestionChip(((a)object0), androidx.compose.runtime.internal.b.rememberComposableLambda(0x4863FD44, true, new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.l(s, this.$searchedShot$inlined), ((s)o0), 54), null, false, null, j0, d0, null, null, null, ((s)o0), 0x30, 924);
        ((s)o0).endReplaceGroup();
    }
}

