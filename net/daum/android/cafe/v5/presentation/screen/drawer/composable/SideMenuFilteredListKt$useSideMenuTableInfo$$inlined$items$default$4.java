package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/LazyDslKt$items$4"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class SideMenuFilteredListKt.useSideMenuTableInfo..inlined.items.default.4 extends Lambda implements r {
    final boolean $isDrawerOpened$inlined;
    final List $items;
    final l $onDrawerAction$inlined;

    public SideMenuFilteredListKt.useSideMenuTableInfo..inlined.items.default.4(List list0, boolean z, l l0) {
        this.$items = list0;
        this.$isDrawerOpened$inlined = z;
        this.$onDrawerAction$inlined = l0;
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
        Object object0 = this.$items.get(v);
        s s0 = (s)o0;
        s0.startReplaceGroup(0xADAF169F);
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), s0, 0);
        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w0 = n.materializeModifier(s0, w.Companion);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p0);
        }
        Updater.set-impl(s0, w0, f1.getSetModifier());
        boolean z = this.$isDrawerOpened$inlined;
        boolean z1 = s0.changed(this.$onDrawerAction$inlined);
        Object object1 = s0.rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = new e(this.$onDrawerAction$inlined);
            s0.updateRememberedValue(object1);
        }
        boolean z2 = s0.changed(this.$onDrawerAction$inlined);
        Object object2 = s0.rememberedValue();
        if(z2 || object2 == o.Companion.getEmpty()) {
            object2 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.f(this.$onDrawerAction$inlined);
            s0.updateRememberedValue(object2);
        }
        boolean z3 = s0.changed(this.$onDrawerAction$inlined);
        Object object3 = s0.rememberedValue();
        if(z3 || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.g(this.$onDrawerAction$inlined);
            s0.updateRememberedValue(object3);
        }
        net.daum.android.cafe.v5.presentation.screen.drawer.composable.s.SideMenuTableItem(null, ((SideMenuTableInfo)object0), z, ((l)object1), ((p)object2), ((p)object3), s0, 0, 1);
        s0.endNode();
        s0.endReplaceGroup();
    }
}

