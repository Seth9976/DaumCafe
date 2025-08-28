package androidx.compose.foundation.text;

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
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.i;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public abstract class AnnotatedStringResolveInlineContentKt {
    public static final Pair a;

    static {
        AnnotatedStringResolveInlineContentKt.a = new Pair(h0.emptyList(), h0.emptyList());
    }

    public static final void InlineChildren(i i0, List list0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x95089FA9);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            int v2 = list0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                g g0 = (g)list0.get(v3);
                q q0 = (q)g0.component1();
                int v4 = g0.component2();
                int v5 = g0.component3();
                AnnotatedStringResolveInlineContentKt.InlineChildren.1.2 annotatedStringResolveInlineContentKt$InlineChildren$1$20 = AnnotatedStringResolveInlineContentKt.InlineChildren.1.2.INSTANCE;
                int v6 = k.getCurrentCompositeKeyHash(o1, 0);
                F f0 = ((s)o1).getCurrentCompositionLocalMap();
                w w0 = n.materializeModifier(((s)o1), w.Companion);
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
                Updater.set-impl(o2, annotatedStringResolveInlineContentKt$InlineChildren$1$20, f1.getSetMeasurePolicy());
                Updater.set-impl(o2, f0, f1.getSetResolvedCompositionLocals());
                p p0 = f1.getSetCompositeKeyHash();
                s s0 = (s)o2;
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                    z.w(v6, s0, v6, p0);
                }
                Updater.set-impl(s0, w0, f1.getSetModifier());
                q0.invoke(i0.subSequence(v4, v5).getText(), ((s)o1), 0);
                ((s)o1).endNode();
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, list0, v) {
                final int $$changed;
                final List $inlineContents;
                final i $text;

                {
                    this.$text = i0;
                    this.$inlineContents = list0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AnnotatedStringResolveInlineContentKt.InlineChildren(this.$text, this.$inlineContents, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final boolean hasInlineContent(i i0) {
        return i0.hasStringAnnotations("androidx.compose.foundation.text.inlineContent", 0, i0.getText().length());
    }

    public static final Pair resolveInlineContent(i i0, Map map0) {
        if(map0 != null && !map0.isEmpty()) {
            List list0 = i0.getStringAnnotations("androidx.compose.foundation.text.inlineContent", 0, i0.getText().length());
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            int v1 = list0.size();
            for(int v = 0; v < v1; ++v) {
                g g0 = (g)list0.get(v);
                androidx.compose.foundation.text.p p0 = (androidx.compose.foundation.text.p)map0.get(g0.getItem());
                if(p0 != null) {
                    arrayList0.add(new g(p0.getPlaceholder(), g0.getStart(), g0.getEnd()));
                    arrayList1.add(new g(p0.getChildren(), g0.getStart(), g0.getEnd()));
                }
            }
            return new Pair(arrayList0, arrayList1);
        }
        return AnnotatedStringResolveInlineContentKt.a;
    }
}

