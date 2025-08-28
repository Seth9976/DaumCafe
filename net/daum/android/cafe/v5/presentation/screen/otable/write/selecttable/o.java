package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import ud.c;

public abstract class o {
    public static final void OtableWriteSelectTableScreen(f f0, p p0, a a0, androidx.compose.runtime.o o0, int v) {
        A.checkNotNullParameter(f0, "uiState");
        A.checkNotNullParameter(p0, "onSelectTable");
        A.checkNotNullParameter(a0, "onBackButtonClick");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x500582A7);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(f0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = BackgroundKt.background-bw27NRU$default(t0, ud.a.INSTANCE.getBg1White(o1, 6), null, 2, null);
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            androidx.compose.ui.node.f f2 = androidx.compose.ui.node.g.Companion;
            a a1 = f2.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            androidx.compose.runtime.o o2 = Updater.constructor-impl(((s)o1));
            p p1 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p1);
            }
            Updater.set-impl(((s)o2), w1, f2.getSetModifier());
            i i0 = Y.Companion.getSaver();
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.a(8);
                ((s)o1).updateRememberedValue(object0);
            }
            s s0 = (s)o1;
            D0 d00 = RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), s0, 0, 4);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), s0, 0);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, t0);
            a a2 = f2.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f2, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            Updater.set-impl(s0, w2, f2.getSetModifier());
            Object object1 = d00.getValue();
            boolean z = s0.changed(d00);
            Object object2 = s0.rememberedValue();
            if(z || object2 == n0.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.g(d00, 1);
                s0.updateRememberedValue(object2);
            }
            boolean z1 = s0.changed(d00);
            Object object3 = s0.rememberedValue();
            if(z1 || object3 == n0.getEmpty()) {
                object3 = new q(d00, 1);
                s0.updateRememberedValue(object3);
            }
            Object object4 = s0.rememberedValue();
            if((v1 & 0x380) == 0x100 || object4 == n0.getEmpty()) {
                object4 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.n(a0, 0);
                s0.updateRememberedValue(object4);
            }
            B.WriteSelectTableSearchBar(((Y)object1), ((l)object2), ((a)object3), ((a)object4), s0, 0);
            K.CafeSimpleLineDivider-aM-cp0Q(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), c.INSTANCE.getColors(s0, 6).getLineRed(s0, 0), 0.0f, s0, 6, 4);
            if(((Y)d00.getValue()).getText().length() > 0) {
                s0.startReplaceGroup(0xD7982715);
                y.WriteSelectTableSearchItemList(null, ((Y)d00.getValue()).getText(), f0.getSelectTargetTable(), LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3), p0, s0, v1 << 9 & 0xE000, 1);
            }
            else {
                s0.startReplaceGroup(0xD79CBAC9);
                y.WriteSelectTableList(f0.getSelectTargetTable(), LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3), p0, s0, v1 << 3 & 0x380, 0);
            }
            s0.endReplaceGroup();
            boolean z2 = !j0.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(f0, p0, a0, v, 26));
        }
    }
}

