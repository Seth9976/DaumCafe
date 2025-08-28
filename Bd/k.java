package bd;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;

public abstract class k {
    public static final void OcafeTableExploreNewPost(w w0, OtableExploreNewPostItem otableExploreNewPostItem0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(otableExploreNewPostItem0, "post");
        o o1 = ((s)o0).startRestartGroup(0x4D74658F);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? v | (((s)o1).changed(w0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(otableExploreNewPostItem0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), o1, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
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
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), 0L, g0.F.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), b.rememberComposableLambda(0x363055A, true, new Id.f(4, Y0.INSTANCE, otableExploreNewPostItem0), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(w1, otableExploreNewPostItem0, v, v1, 6));
        }
    }

    public static final void OtableExploreNewPosts(w w0, l l0, List list0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(list0, "posts");
        o o1 = ((s)o0).startRestartGroup(-977680003);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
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
            s s0 = (s)o1;
            K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, s0, 0, 7);
            t t0 = w.Companion;
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, t0);
            a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            OtableExploreNewPostItem otableExploreNewPostItem0 = (OtableExploreNewPostItem)s0.getOrNull(list0, 0);
            if(otableExploreNewPostItem0 == null) {
                s0.startReplaceGroup(0x7C30F783);
            }
            else {
                s0.startReplaceGroup(0x7C30F784);
                boolean z = s0.changed(otableExploreNewPostItem0);
                Object object0 = s0.rememberedValue();
                if(((v2 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new i(l0, otableExploreNewPostItem0, 0);
                    s0.updateRememberedValue(object0);
                }
                k.OcafeTableExploreNewPost(PaddingKt.padding-qDBjuR0(I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object0), 3, null), 74.0f, 14.0f, 16.0f, (list0.size() <= 1 ? 14.0f : 3.0f)), otableExploreNewPostItem0, s0, 0, 0);
            }
            s0.endReplaceGroup();
            OtableExploreNewPostItem otableExploreNewPostItem1 = (OtableExploreNewPostItem)s0.getOrNull(list0, 1);
            if(otableExploreNewPostItem1 == null) {
                s0.startReplaceGroup(2084080898);
            }
            else {
                s0.startReplaceGroup(2084080899);
                boolean z1 = s0.changed(otableExploreNewPostItem1);
                Object object1 = s0.rememberedValue();
                if((z1 | (v2 & 0x70) == 0x20) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new i(l0, otableExploreNewPostItem1, 1);
                    s0.updateRememberedValue(object1);
                }
                k.OcafeTableExploreNewPost(PaddingKt.padding-qDBjuR0(I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object1), 3, null), 74.0f, 3.0f, 16.0f, 14.0f), otableExploreNewPostItem1, s0, 0, 0);
            }
            s0.endReplaceGroup();
            boolean z2 = !j0.B(s0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, l0, list0, v, v1));
        }
    }
}

