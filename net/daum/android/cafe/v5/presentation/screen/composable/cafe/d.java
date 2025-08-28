package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.a;
import U7.l;
import U7.p;
import android.content.Context;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class d {
    public static final void CafeErrorLayout(w w0, ErrorLayoutType errorLayoutType0, l l0, o o0, int v, int v1) {
        w w1;
        l l1;
        int v2;
        A.checkNotNullParameter(errorLayoutType0, "errorLayout");
        o o1 = ((s)o0).startRestartGroup(0xAB4FB9D7);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(errorLayoutType0.ordinal()) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            l1 = l0;
        }
        else if((v & 0x180) == 0) {
            l1 = l0;
            v2 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        else {
            l1 = l0;
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 4) != 0) {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new net.daum.android.cafe.activity.write.article.o(27);
                    ((s)o1).updateRememberedValue(object0);
                }
                l1 = (l)object0;
            }
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v3 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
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
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            w w4 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            Object object1 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object1 == n0.getEmpty()) {
                object1 = new net.daum.android.cafe.activity.write.article.o(28);
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z = ((s)o1).changedInstance(context0);
            Object object2 = ((s)o1).rememberedValue();
            if(((v2 & 0x70) == 0x20 | z | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object2 == n0.getEmpty()) {
                object2 = new Nb.f(errorLayoutType0, 15, context0, l1);
                ((s)o1).updateRememberedValue(object2);
            }
            AndroidView_androidKt.AndroidView(((l)object1), w4, ((l)object2), ((s)o1), 54, 0);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, errorLayoutType0, 2, l1));
        }
    }
}

