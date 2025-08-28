package androidx.compose.ui.layout;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v1;
import androidx.compose.ui.n;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class LayoutKt {
    public static final int LargeDimension = 0x7FFF;

    public static final void Layout(p p0, w w0, n0 n00, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            w0 = w.Companion;
        }
        int v2 = k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o0), w0);
        f f1 = g.Companion;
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
        p p1 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p1);
        }
        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
        j0.x((v << 6 & 0x380 | 6) >> 6 & 14, p0, ((s)o0));
    }

    public static final void Layout(w w0, n0 n00, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            w0 = w.Companion;
        }
        int v2 = k.getCurrentCompositeKeyHash(o0, 0);
        w w1 = n.materializeModifier(o0, w0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        f f1 = g.Companion;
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
        Updater.set-impl(o1, n00, f1.getSetMeasurePolicy());
        Updater.set-impl(o1, f0, f1.getSetResolvedCompositionLocals());
        Updater.set-impl(o1, w1, f1.getSetModifier());
        p p0 = f1.getSetCompositeKeyHash();
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p0);
        }
        ((s)o0).endNode();
    }

    public static final void Layout(List list0, w w0, w0 w00, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            w0 = w.Companion;
        }
        p p0 = LayoutKt.combineAsVirtualLayouts(list0);
        boolean z = (v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(w00) || (v & 0x180) == 0x100;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = y0.createMeasurePolicy(w00);
            ((s)o0).updateRememberedValue(object0);
        }
        int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o0), w0);
        f f1 = g.Companion;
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
        p p1 = z.e(f1, o1, ((n0)object0), o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p1);
        }
        p0.invoke(((s)o0), e.g(f1, ((s)o1), w1, 0));
        ((s)o0).endNode();
    }

    @kotlin.f
    public static final void MultiMeasureLayout(w w0, p p0, n0 n00, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(1949933075);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(n00) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            w w1 = n.materializeModifier(o1, w0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            a a0 = LayoutNode.Companion.getConstructor$ui_release();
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
            Updater.set-impl(o2, n00, g.Companion.getSetMeasurePolicy());
            Updater.set-impl(o2, f0, g.Companion.getSetResolvedCompositionLocals());
            Updater.init-impl(o2, androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1.INSTANCE);
            Updater.set-impl(o2, w1, g.Companion.getSetModifier());
            p p1 = g.Companion.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            p0.invoke(((s)o1), ((int)((v2 << 3 & 0x380 | 6) >> 6 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, n00, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final n0 $measurePolicy;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$content = p0;
                    this.$measurePolicy = n00;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LayoutKt.MultiMeasureLayout(this.$modifier, this.$content, this.$measurePolicy, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1 extends Lambda implements l {
            public static final androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1 INSTANCE;

            static {
                androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1.INSTANCE = new androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1();
            }

            public androidx.compose.ui.layout.LayoutKt.MultiMeasureLayout.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((LayoutNode)object0));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0) {
                layoutNode0.setCanMultiMeasure$ui_release(true);
            }
        }

    }

    public static final p combineAsVirtualLayouts(List list0) {
        return b.composableLambdaInstance(0x8B8DA549, true, new p(list0) {
            final List $contents;

            {
                this.$contents = list0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                List list0 = this.$contents;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    p p0 = (p)list0.get(v2);
                    int v3 = k.getCurrentCompositeKeyHash(o0, 0);
                    f f0 = g.Companion;
                    a a0 = f0.getVirtualConstructor();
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
                    p p1 = f0.getSetCompositeKeyHash();
                    s s0 = (s)Updater.constructor-impl(((s)o0));
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                        z.w(v3, s0, v3, p1);
                    }
                    p0.invoke(((s)o0), 0);
                    ((s)o0).endNode();
                }
            }
        });
    }

    @kotlin.f
    public static final q materializerOf(w w0) {
        return b.composableLambdaInstance(0xFCAD6AB2, true, new q(w0) {
            final w $modifier;

            {
                this.$modifier = w0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke-Deg8D_g(((v1)object0).unbox-impl(), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke-Deg8D_g(o o0, o o1, int v) {
                int v1 = k.getCurrentCompositeKeyHash(o1, 0);
                w w0 = n.materializeWithCompositionLocalInjectionInternal(o1, this.$modifier);
                ((s)o0).startReplaceableGroup(509942095);
                o o2 = Updater.constructor-impl(((s)o0));
                Updater.set-impl(o2, w0, g.Companion.getSetModifier());
                p p0 = g.Companion.getSetCompositeKeyHash();
                if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                    z.w(v1, ((s)o2), v1, p0);
                }
                ((s)o0).endReplaceableGroup();
            }
        });
    }

    public static final q modifierMaterializerOf(w w0) {
        return b.composableLambdaInstance(0xA173A20C, true, new q(w0) {
            final w $modifier;

            {
                this.$modifier = w0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke-Deg8D_g(((v1)object0).unbox-impl(), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke-Deg8D_g(o o0, o o1, int v) {
                int v1 = k.getCurrentCompositeKeyHash(o1, 0);
                w w0 = n.materializeModifier(o1, this.$modifier);
                ((s)o0).startReplaceableGroup(509942095);
                o o2 = Updater.constructor-impl(((s)o0));
                Updater.set-impl(o2, w0, g.Companion.getSetModifier());
                p p0 = g.Companion.getSetCompositeKeyHash();
                if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                    z.w(v1, ((s)o2), v1, p0);
                }
                ((s)o0).endReplaceableGroup();
            }
        });
    }
}

