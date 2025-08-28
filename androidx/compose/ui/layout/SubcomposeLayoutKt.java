package androidx.compose.ui.layout;

import U7.a;
import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.v;
import androidx.compose.ui.n;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.g;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class SubcomposeLayoutKt {
    public static final X0 a;

    static {
        SubcomposeLayoutKt.a = new X0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void SubcomposeLayout(SubcomposeLayoutState subcomposeLayoutState0, w w0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE17BA7B9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(subcomposeLayoutState0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            v v4 = k.rememberCompositionContext(o1, 0);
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
            Updater.set-impl(o2, subcomposeLayoutState0, subcomposeLayoutState0.getSetRoot$ui_release());
            Updater.set-impl(o2, v4, subcomposeLayoutState0.getSetCompositionContext$ui_release());
            Updater.set-impl(o2, p0, subcomposeLayoutState0.getSetMeasurePolicy$ui_release());
            Updater.set-impl(o2, f0, g.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(o2, w1, g.Companion.getSetModifier());
            p p1 = g.Companion.getSetCompositeKeyHash();
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            ((s)o1).endNode();
            if(((s)o1).getSkipping()) {
                ((s)o1).startReplaceGroup(-26502501);
            }
            else {
                ((s)o1).startReplaceGroup(-26580342);
                boolean z = ((s)o1).changedInstance(subcomposeLayoutState0);
                Object object0 = ((s)o1).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new a(subcomposeLayoutState0) {
                        final SubcomposeLayoutState $state;

                        {
                            this.$state = subcomposeLayoutState0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$state.forceRecomposeChildren$ui_release();
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                EffectsKt.SideEffect(((a)object0), ((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(subcomposeLayoutState0, w0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $measurePolicy;
                final w $modifier;
                final SubcomposeLayoutState $state;

                {
                    this.$state = subcomposeLayoutState0;
                    this.$modifier = w0;
                    this.$measurePolicy = p0;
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
                    SubcomposeLayoutKt.SubcomposeLayout(this.$state, this.$modifier, this.$measurePolicy, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SubcomposeLayout(w w0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xB29CB430);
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
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new SubcomposeLayoutState();
                ((s)o1).updateRememberedValue(object0);
            }
            SubcomposeLayoutKt.SubcomposeLayout(((SubcomposeLayoutState)object0), w0, p0, ((s)o1), v2 << 3 & 0x3F0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $measurePolicy;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$measurePolicy = p0;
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
                    SubcomposeLayoutKt.SubcomposeLayout(this.$modifier, this.$measurePolicy, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final b1 SubcomposeSlotReusePolicy(int v) {
        return new E(v);
    }
}

