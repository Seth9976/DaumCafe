package hd;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;

public abstract class c {
    public static final void CafeSearchErrorLayout(w w0, String s, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, a a0, a a1, a a2, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(searchResultErrorAcceptor$ErrorType0, "errorType");
        A.checkNotNullParameter(a0, "onRequestVerification");
        A.checkNotNullParameter(a1, "onRequestLogin");
        A.checkNotNullParameter(a2, "onRetry");
        o o1 = ((s)o0).startRestartGroup(-306107486);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(searchResultErrorAcceptor$ErrorType0.ordinal()) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a2) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a3 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a3);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            w w4 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((0xE000 & v2) == 0x4000 ? 1 : 0) | ((0x70000 & v2) == 0x20000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new Nb.f(a0, 4, a1, a2);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new Bc.c(searchResultErrorAcceptor$ErrorType0, 12, s);
                ((s)o1).updateRememberedValue(object1);
            }
            AndroidView_androidKt.AndroidView(((l)object0), w4, ((l)object1), ((s)o1), 0x30, 0);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, s, searchResultErrorAcceptor$ErrorType0, a0, a1, a2, v, v1, 0));
        }
    }
}

