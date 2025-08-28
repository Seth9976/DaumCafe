package androidx.compose.animation;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.collection.l0;
import androidx.collection.x0;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.u0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.Iterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

public abstract class CrossfadeKt {
    public static final void Crossfade(Transition transition0, w w0, H h0, l l0, q q0, o o0, int v, int v1) {
        l l1;
        H h1;
        w w2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(679005231);
        if((v1 & 0x80000000) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(transition0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
            w1 = w0;
        }
        else if((v & 0x30) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(h0) ? 0x100 : 0x80);
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            H h2 = (v1 & 2) == 0 ? h0 : f.tween$default(0, 0, null, 7, null);
            l l2 = (v1 & 4) == 0 ? l0 : androidx.compose.animation.CrossfadeKt.Crossfade.3.INSTANCE;
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.mutableStateListOf();
                ((SnapshotStateList)object0).add(transition0.getCurrentState());
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = x0.mutableScatterMapOf();
                s0.updateRememberedValue(object1);
            }
            if(A.areEqual(transition0.getCurrentState(), transition0.getTargetState())) {
                s0.startReplaceGroup(860660313);
                if(((SnapshotStateList)object0).size() != 1 || !A.areEqual(((SnapshotStateList)object0).get(0), transition0.getTargetState())) {
                    s0.startReplaceGroup(0x334EAF2B);
                    Object object2 = s0.rememberedValue();
                    if((v2 & 14) == 4 || object2 == n0.getEmpty()) {
                        object2 = new l(transition0) {
                            final Transition $this_Crossfade;

                            {
                                this.$this_Crossfade = transition0;
                                super(1);
                            }

                            public final Boolean invoke(Object object0) {
                                return Boolean.valueOf(!A.areEqual(object0, this.$this_Crossfade.getTargetState()));
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(object0);
                            }
                        };
                        s0.updateRememberedValue(object2);
                    }
                    n0.removeAll(((SnapshotStateList)object0), ((l)object2));
                    ((l0)object1).clear();
                }
                else {
                    s0.startReplaceGroup(860984945);
                }
                s0.endReplaceGroup();
            }
            else {
                s0.startReplaceGroup(860990897);
            }
            s0.endReplaceGroup();
            if(((l0)object1).contains(transition0.getTargetState())) {
                s0.startReplaceGroup(0x335E3631);
            }
            else {
                s0.startReplaceGroup(861052122);
                int v3 = 0;
                Iterator iterator0 = ((SnapshotStateList)object0).iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        v3 = -1;
                        break;
                    }
                    Object object3 = iterator0.next();
                    if(A.areEqual(l2.invoke(object3), l2.invoke(transition0.getTargetState()))) {
                        break;
                    }
                    ++v3;
                }
                if(v3 == -1) {
                    ((SnapshotStateList)object0).add(transition0.getTargetState());
                }
                else {
                    ((SnapshotStateList)object0).set(v3, transition0.getTargetState());
                }
                ((l0)object1).clear();
                int v4 = ((SnapshotStateList)object0).size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    Object object4 = ((SnapshotStateList)object0).get(v5);
                    ((l0)object1).set(object4, b.rememberComposableLambda(0xAAFA89D8, true, new p(transition0, h2, object4, q0) {
                        final H $animationSpec;
                        final q $content;
                        final Object $stateForContent;
                        final Transition $this_Crossfade;

                        {
                            this.$this_Crossfade = transition0;
                            this.$animationSpec = h0;
                            this.$stateForContent = object0;
                            this.$content = q0;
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
                            Transition transition0 = this.$this_Crossfade;
                            androidx.compose.animation.CrossfadeKt.Crossfade.5.1.alpha.2 crossfadeKt$Crossfade$5$1$alpha$20 = new q() {
                                final H $animationSpec;

                                {
                                    this.$animationSpec = h0;
                                    super(3);
                                }

                                public final H invoke(u0 u00, o o0, int v) {
                                    ((s)o0).startReplaceGroup(438406499);
                                    ((s)o0).endReplaceGroup();
                                    return this.$animationSpec;
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
                                }
                            };
                            F0 f00 = H0.getVectorConverter(u.INSTANCE);
                            Object object0 = transition0.getCurrentState();
                            ((s)o0).startReplaceGroup(0xE5DA4D14);
                            float f = 0.0f;
                            float f1 = A.areEqual(object0, this.$stateForContent) ? 1.0f : 0.0f;
                            ((s)o0).endReplaceGroup();
                            Float float0 = f1;
                            Object object1 = transition0.getTargetState();
                            ((s)o0).startReplaceGroup(0xE5DA4D14);
                            if(A.areEqual(object1, this.$stateForContent)) {
                                f = 1.0f;
                            }
                            ((s)o0).endReplaceGroup();
                            a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f, ((H)crossfadeKt$Crossfade$5$1$alpha$20.invoke(transition0.getSegment(), ((s)o0), 0)), f00, "FloatAnimation", ((s)o0), 0);
                            t t0 = w.Companion;
                            boolean z = ((s)o0).changed(a20);
                            Object object2 = ((s)o0).rememberedValue();
                            if(z || object2 == o.Companion.getEmpty()) {
                                object2 = new l() {
                                    final a2 $alpha$delegate;

                                    {
                                        this.$alpha$delegate = a20;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.compose.ui.graphics.x0)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.graphics.x0 x00) {
                                        ((q1)x00).setAlpha(androidx.compose.animation.CrossfadeKt.Crossfade.5.1.invoke$lambda$1(this.$alpha$delegate));
                                    }
                                };
                                ((s)o0).updateRememberedValue(object2);
                            }
                            w w0 = w0.graphicsLayer(t0, ((l)object2));
                            q q0 = this.$content;
                            Object object3 = this.$stateForContent;
                            androidx.compose.ui.layout.n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                            int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                            F f2 = ((s)o0).getCurrentCompositionLocalMap();
                            w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                            androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
                            a a0 = f3.getConstructor();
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
                            p p0 = z.e(f3, o1, n00, o1, f2);
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p0);
                            }
                            q0.invoke(object3, ((s)o0), e.g(f3, ((s)o1), w1, 0));
                            ((s)o0).endNode();
                        }

                        private static final float invoke$lambda$1(a2 a20) {
                            return ((Number)a20.getValue()).floatValue();
                        }
                    }, s0, 54));
                }
            }
            s0.endReplaceGroup();
            androidx.compose.ui.layout.n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p0);
            }
            e.B(f1, s0, w3, s0, 0xF4D33EC0);
            int v7 = ((SnapshotStateList)object0).size();
            for(int v8 = 0; v8 < v7; ++v8) {
                Object object5 = ((SnapshotStateList)object0).get(v8);
                s0.startMovableGroup(0xBF83EBDB, l2.invoke(object5));
                p p1 = (p)((l0)object1).get(object5);
                if(p1 == null) {
                    s0.startReplaceGroup(0x30FA588A);
                }
                else {
                    s0.startReplaceGroup(0xBF83F257);
                    p1.invoke(s0, 0);
                }
                s0.endReplaceGroup();
                s0.endMovableGroup();
            }
            boolean z = !z.B(s0);
            h1 = h2;
            w2 = w1;
            l1 = l2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            h1 = h0;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(transition0, w2, h1, l1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final H $animationSpec;
                final q $content;
                final l $contentKey;
                final w $modifier;
                final Transition $this_Crossfade;

                {
                    this.$this_Crossfade = transition0;
                    this.$modifier = w0;
                    this.$animationSpec = h0;
                    this.$contentKey = l0;
                    this.$content = q0;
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
                    CrossfadeKt.Crossfade(this.$this_Crossfade, this.$modifier, this.$animationSpec, this.$contentKey, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.CrossfadeKt.Crossfade.3 extends Lambda implements l {
            public static final androidx.compose.animation.CrossfadeKt.Crossfade.3 INSTANCE;

            static {
                androidx.compose.animation.CrossfadeKt.Crossfade.3.INSTANCE = new androidx.compose.animation.CrossfadeKt.Crossfade.3();
            }

            public androidx.compose.animation.CrossfadeKt.Crossfade.3() {
                super(1);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return object0;
            }
        }

    }

    @kotlin.f
    public static final void Crossfade(Object object0, w w0, H h0, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(523603005);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(object0) : ((s)o1).changedInstance(object0)) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changedInstance(h0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 4) != 0) {
                h0 = f.tween$default(0, 0, null, 7, null);
            }
            CrossfadeKt.Crossfade(TransitionKt.updateTransition(object0, null, o1, v2 & 14, 2), w0, h0, null, q0, o1, v2 & 0x3F0 | v2 << 3 & 0xE000, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, w0, h0, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final H $animationSpec;
                final q $content;
                final w $modifier;
                final Object $targetState;

                {
                    this.$targetState = object0;
                    this.$modifier = w0;
                    this.$animationSpec = h0;
                    this.$content = q0;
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
                    CrossfadeKt.Crossfade(this.$targetState, this.$modifier, this.$animationSpec, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Crossfade(Object object0, w w0, H h0, String s, q q0, o o0, int v, int v1) {
        String s1;
        H h1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xED7B4BE0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(object0) : ((s)o1).changedInstance(object0)) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changedInstance(h0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            H h2 = (v1 & 4) == 0 ? h0 : f.tween$default(0, 0, null, 7, null);
            String s2 = (v1 & 8) == 0 ? s : "Crossfade";
            CrossfadeKt.Crossfade(TransitionKt.updateTransition(object0, s2, o1, v2 & 14 | v2 >> 6 & 0x70, 0), w2, h2, null, q0, o1, v2 & 0xE3F0, 4);
            w1 = w2;
            s1 = s2;
            h1 = h2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            h1 = h0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, w1, h1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final H $animationSpec;
                final q $content;
                final String $label;
                final w $modifier;
                final Object $targetState;

                {
                    this.$targetState = object0;
                    this.$modifier = w0;
                    this.$animationSpec = h0;
                    this.$label = s;
                    this.$content = q0;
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
                    CrossfadeKt.Crossfade(this.$targetState, this.$modifier, this.$animationSpec, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

