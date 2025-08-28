package hd;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.feature.r;

public abstract class t {
    public static final void SuggestShotQueriesContent(w w0, r r0, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(r0, "state");
        A.checkNotNullParameter(l0, "onQueryClick");
        o o1 = ((s)o0).startRestartGroup(0x3DE8930F);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = ScrollKt.verticalScroll$default(w2, ScrollKt.rememberScrollState(0, o1, 0, 1), false, null, false, 14, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            e.B(f1, ((s)o2), w4, ((s)o1), 0xDFE2114);
            for(Object object0: r0.getSuggestQueries()) {
                h.SearchShotQueryListItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), r0.getQuery(), ((String)object0), l0, ((s)o1), v2 << 3 & 0x1C00 | 6, 0);
            }
            boolean z = !z.B(((s)o1));
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, r0, 0, l0));
        }
    }
}

