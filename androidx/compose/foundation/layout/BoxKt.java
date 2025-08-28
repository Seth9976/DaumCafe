package androidx.compose.foundation.layout;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.HashMap;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class BoxKt {
    public static final HashMap a;
    public static final HashMap b;
    public static final BoxMeasurePolicy c;
    public static final BoxKt.EmptyBoxMeasurePolicy.1 d;

    static {
        BoxKt.a = BoxKt.a(true);
        BoxKt.b = BoxKt.a(false);
        BoxKt.c = new BoxMeasurePolicy(g.Companion.getTopStart(), false);
        BoxKt.d = BoxKt.EmptyBoxMeasurePolicy.1.INSTANCE;
    }

    public static final void Box(w w0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-211209833);
        if((((v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            w w1 = n.materializeModifier(o1, w0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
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
            Updater.set-impl(o2, BoxKt.d, f1.getSetMeasurePolicy());
            Updater.set-impl(o2, f0, f1.getSetResolvedCompositionLocals());
            Updater.set-impl(o2, w1, f1.getSetModifier());
            p p0 = f1.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, v) {
                final int $$changed;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BoxKt.Box(this.$modifier, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void Box(w w0, g g0, boolean z, q q0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            w0 = w.Companion;
        }
        if((v1 & 2) != 0) {
            g0 = g.Companion.getTopStart();
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g0, z);
        int v2 = k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o0), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p0 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p0);
        }
        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
        q0.invoke(BoxScopeInstance.INSTANCE, ((s)o0), ((int)(v >> 6 & 0x70 | 6)));
        ((s)o0).endNode();
    }

    public static final HashMap a(boolean z) {
        HashMap hashMap0 = new HashMap(9);
        BoxKt.b(hashMap0, z, g.Companion.getTopStart());
        BoxKt.b(hashMap0, z, g.Companion.getTopCenter());
        BoxKt.b(hashMap0, z, g.Companion.getTopEnd());
        BoxKt.b(hashMap0, z, g.Companion.getCenterStart());
        BoxKt.b(hashMap0, z, g.Companion.getCenter());
        BoxKt.b(hashMap0, z, g.Companion.getCenterEnd());
        BoxKt.b(hashMap0, z, g.Companion.getBottomStart());
        BoxKt.b(hashMap0, z, g.Companion.getBottomCenter());
        BoxKt.b(hashMap0, z, g.Companion.getBottomEnd());
        return hashMap0;
    }

    public static final boolean access$getMatchesParentSize(m0 m00) {
        Object object0 = m00.getParentData();
        B b0 = object0 instanceof B ? ((B)object0) : null;
        return b0 == null ? false : b0.getMatchParentSize();
    }

    public static final void access$placeInBox(M0 m00, N0 n00, m0 m01, LayoutDirection layoutDirection0, int v, int v1, g g0) {
        g g2;
        Object object0 = m01.getParentData();
        B b0 = object0 instanceof B ? ((B)object0) : null;
        if(b0 == null) {
            g2 = g0;
        }
        else {
            g g1 = b0.getAlignment();
            g2 = g1 == null ? g0 : g1;
        }
        M0.place-70tqf50$default(m00, n00, g2.align-KFBX0sM(g0.B.IntSize(n00.getWidth(), n00.getHeight()), g0.B.IntSize(v, v1), layoutDirection0), 0.0f, 2, null);
    }

    public static final void b(HashMap hashMap0, boolean z, g g0) {
        hashMap0.put(g0, new BoxMeasurePolicy(g0, z));
    }

    public static final n0 getEmptyBoxMeasurePolicy() {
        return BoxKt.d;
    }

    public static final n0 maybeCachedBoxMeasurePolicy(g g0, boolean z) {
        n0 n00 = (n0)(z ? BoxKt.a : BoxKt.b).get(g0);
        return n00 == null ? new BoxMeasurePolicy(g0, z) : n00;
    }

    public static final n0 rememberBoxMeasurePolicy(g g0, boolean z, o o0, int v) {
        if(A.areEqual(g0, g.Companion.getTopStart()) && !z) {
            ((s)o0).startReplaceGroup(-1710139705);
            ((s)o0).endReplaceGroup();
            return BoxKt.c;
        }
        ((s)o0).startReplaceGroup(-1710100211);
        int v1 = 0;
        int v2 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(g0)) && (v & 6) != 4 ? 0 : 1;
        if((v & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(z) || (v & 0x30) == 0x20) {
            v1 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v2 | v1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new BoxMeasurePolicy(g0, z);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        return (BoxMeasurePolicy)object0;
    }
}

