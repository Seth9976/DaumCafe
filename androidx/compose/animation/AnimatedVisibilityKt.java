package androidx.compose.animation;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.B;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;

public abstract class AnimatedVisibilityKt {
    public static final void AnimatedEnterExitImpl(Transition transition0, l l0, w w0, x x0, A a0, p p0, K k0, q q0, o o0, int v, int v1) {
        K k1;
        K k3;
        w w2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xCAD5A942);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(transition0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((v & 0x200000) == 0 ? ((s)o1).changed(k0) : ((s)o1).changedInstance(k0)) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            K k2 = (v1 & 0x40) == 0 ? k0 : null;
            if(((Boolean)l0.invoke(transition0.getTargetState())).booleanValue() || ((Boolean)l0.invoke(transition0.getCurrentState())).booleanValue() || transition0.isSeeking() || transition0.getHasInitialValueAnimations()) {
                ((s)o1).startReplaceGroup(0x6A9260D1);
                int v3 = v2 & 14 | 0x30;
                boolean z = true;
                boolean z1 = (v3 & 14 ^ 6) > 4 && ((s)o1).changed(transition0) || (v3 & 6) == 4;
                Object object0 = ((s)o1).rememberedValue();
                if(z1 || object0 == o.Companion.getEmpty()) {
                    object0 = transition0.getCurrentState();
                    ((s)o1).updateRememberedValue(object0);
                }
                if(transition0.isSeeking()) {
                    object0 = transition0.getCurrentState();
                }
                ((s)o1).startReplaceGroup(0xE42FFE03);
                EnterExitState enterExitState0 = AnimatedVisibilityKt.a(transition0, l0, object0, ((s)o1), v2 & 0x7E);
                ((s)o1).endReplaceGroup();
                Object object1 = transition0.getTargetState();
                ((s)o1).startReplaceGroup(0xE42FFE03);
                EnterExitState enterExitState1 = AnimatedVisibilityKt.a(transition0, l0, object1, ((s)o1), v2 & 0x7E);
                ((s)o1).endReplaceGroup();
                s s0 = (s)o1;
                k3 = k2;
                Transition transition1 = TransitionKt.createChildTransitionInternal(transition0, enterExitState0, enterExitState1, "EnterExitTransition", s0, v3 & 14 | 0xC00);
                a2 a20 = N1.rememberUpdatedState(p0, s0, v2 >> 15 & 14);
                Object object2 = p0.invoke(transition1.getCurrentState(), transition1.getTargetState());
                boolean z2 = s0.changed(transition1);
                boolean z3 = s0.changed(a20);
                Object object3 = s0.rememberedValue();
                if((z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = new p(transition1, a20, null) {
                        final Transition $childTransition;
                        final a2 $shouldDisposeBlockUpdated$delegate;
                        private Object L$0;
                        int label;

                        {
                            this.$childTransition = transition0;
                            this.$shouldDisposeBlockUpdated$delegate = a20;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedEnterExitImpl.shouldDisposeAfterExit.2.1(this.$childTransition, this.$shouldDisposeBlockUpdated$delegate, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(Y0 y00, d d0) {
                            return ((androidx.compose.animation.AnimatedVisibilityKt.AnimatedEnterExitImpl.shouldDisposeAfterExit.2.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((Y0)object0), ((d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    Y0 y00 = (Y0)this.L$0;
                                    h h0 = N1.snapshotFlow(new U7.a() {
                                        final Transition $childTransition;

                                        {
                                            this.$childTransition = transition0;
                                            super(0);
                                        }

                                        public final Boolean invoke() {
                                            return Boolean.valueOf(AnimatedVisibilityKt.access$getExitFinished(this.$childTransition));
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    });
                                    i i0 = new i(y00, this.$childTransition, this.$shouldDisposeBlockUpdated$delegate);
                                    this.label = 1;
                                    return h0.collect(i0, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    s0.updateRememberedValue(object3);
                }
                a2 a21 = N1.produceState(object2, ((p)object3), s0, 0);
                if(transition1.getCurrentState() != EnterExitState.PostExit || transition1.getTargetState() != EnterExitState.PostExit || !((Boolean)a21.getValue()).booleanValue()) {
                    s0.startReplaceGroup(0x6A9FFBB7);
                    Object object4 = s0.rememberedValue();
                    if((v2 & 14) == 4 || object4 == o.Companion.getEmpty()) {
                        object4 = new j(transition1);
                        s0.updateRememberedValue(object4);
                    }
                    w w1 = EnterExitTransitionKt.createModifier(transition1, x0, a0, null, "Built-in", s0, v2 >> 6 & 0x70 | 0x6000 | v2 >> 6 & 0x380, 4);
                    if(k3 == null) {
                        s0.startReplaceGroup(0x5E47D710);
                        s0.endReplaceGroup();
                        w2 = w.Companion;
                    }
                    else {
                        s0.startReplaceGroup(0x6AA57161);
                        t t0 = w.Companion;
                        if((v2 & 0x380000) != 0x100000 && ((v2 & 0x200000) == 0 || !s0.changedInstance(k3))) {
                            z = false;
                        }
                        Object object5 = s0.rememberedValue();
                        if(z || object5 == o.Companion.getEmpty()) {
                            object5 = new q(k3) {
                                final K $onLookaheadMeasured;

                                {
                                    super(3);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
                                }

                                public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                                    N0 n00 = m00.measure-BRTryo0(v);
                                    if(!q00.isLookingAhead()) {
                                        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
                                            final N0 $this_run;

                                            {
                                                this.$this_run = n00;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(((M0)object0));
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(M0 m00) {
                                                M0.place$default(m00, this.$this_run, 0, 0, 0.0f, 4, null);
                                            }
                                        }, 4, null);
                                    }
                                    n00.getWidth();
                                    throw null;
                                }
                            };
                            s0.updateRememberedValue(object5);
                        }
                        w2 = W.layout(t0, ((q)object5));
                        s0.endReplaceGroup();
                    }
                    w w3 = w0.then(w1.then(w2));
                    Object object6 = s0.rememberedValue();
                    if(object6 == o.Companion.getEmpty()) {
                        object6 = new AnimatedEnterExitMeasurePolicy(((j)object4));
                        s0.updateRememberedValue(object6);
                    }
                    int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w4 = n.materializeModifier(s0, w3);
                    f f1 = g.Companion;
                    U7.a a1 = f1.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a1);
                    }
                    else {
                        s0.useNode();
                    }
                    Updater.set-impl(s0, ((AnimatedEnterExitMeasurePolicy)object6), f1.getSetMeasurePolicy());
                    Updater.set-impl(s0, f0, f1.getSetResolvedCompositionLocals());
                    p p1 = f1.getSetCompositeKeyHash();
                    if(s0.getInserting() || !kotlin.jvm.internal.A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p1);
                    }
                    Updater.set-impl(s0, w4, f1.getSetModifier());
                    q0.invoke(((j)object4), s0, ((int)(v2 >> 18 & 0x70)));
                    s0.endNode();
                }
                else {
                    s0.startReplaceGroup(1790256282);
                }
                s0.endReplaceGroup();
                s0.endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(1790262234);
                ((s)o1).endReplaceGroup();
                k3 = k2;
            }
            k1 = k3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            k1 = k0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(transition0, l0, w0, x0, a0, p0, k1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final w $modifier;
                final K $onLookaheadMeasured;
                final p $shouldDisposeBlock;
                final Transition $transition;
                final l $visible;

                {
                    this.$transition = transition0;
                    this.$visible = l0;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
                    this.$shouldDisposeBlock = p0;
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
                    AnimatedVisibilityKt.AnimatedEnterExitImpl(this.$transition, this.$visible, this.$modifier, this.$enter, this.$exit, this.$shouldDisposeBlock, null, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void AnimatedVisibility(Transition transition0, l l0, w w0, x x0, A a0, q q0, o o0, int v, int v1) {
        x x1;
        A a1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1031950689);
        if((v1 & 0x80000000) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(transition0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 1) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
            a1 = a0;
        }
        else if((v & 0x6000) == 0) {
            a1 = a0;
            v2 |= (((s)o1).changed(a1) ? 0x4000 : 0x2000);
        }
        else {
            a1 = a0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w1 : w.Companion;
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
            A a2 = (v1 & 8) == 0 ? a1 : EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
            AnimatedVisibilityKt.AnimatedVisibilityImpl(transition0, l0, w2, x2, a2, q0, o1, 0x7FFFE & v2);
            w1 = w2;
            x1 = x2;
            a1 = a2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            x1 = x0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(transition0, l0, w1, x1, a1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final w $modifier;
                final Transition $this_AnimatedVisibility;
                final l $visible;

                {
                    this.$this_AnimatedVisibility = transition0;
                    this.$visible = l0;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$this_AnimatedVisibility, this.$visible, this.$modifier, this.$enter, this.$exit, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void AnimatedVisibility(b0 b00, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        x x1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF2B6D706);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(b00) : ((s)o1).changedInstance(b00)) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changed(x0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null));
            String s2 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.rememberTransition(b00, s2, o1, b0.$stable | v2 & 14 | v2 >> 9 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7.INSTANCE, w2, x2, a2, q0, o1, v2 << 3 & 0xE000 | (v2 << 3 & 0x380 | 0x30 | v2 << 3 & 0x1C00) | v2 & 0x70000);
            w1 = w2;
            a1 = a2;
            s1 = s2;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            x1 = x0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b00, w1, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final b0 $visibleState;

                {
                    this.$visibleState = b00;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$visibleState, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.7() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibility(G g0, b0 b00, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        x x1;
        w w2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xCD4C0296);
        if((v1 & 1) == 0) {
            v2 = (v & 0x30) == 0 ? (((v & 0x40) == 0 ? ((s)o1).changed(b00) : ((s)o1).changedInstance(b00)) ? 0x20 : 16) | v : v;
        }
        else {
            v2 = v | 0x30;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92491 & v2) != 0x92490 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
            String s2 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.rememberTransition(b00, s2, o1, b0.$stable | v2 >> 3 & 14 | v2 >> 12 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11.INSTANCE, w1, x2, a2, q0, o1, v2 & 0xE000 | (v2 & 0x380 | 0x30 | v2 & 0x1C00) | v2 >> 3 & 0x70000);
            w2 = w1;
            s1 = s2;
            a1 = a2;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            x1 = x0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g0, b00, w2, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final G $this_AnimatedVisibility;
                final b0 $visibleState;

                {
                    this.$this_AnimatedVisibility = g0;
                    this.$visibleState = b00;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$this_AnimatedVisibility, this.$visibleState, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.11() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibility(G g0, boolean z, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        x x1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1766503102);
        if((v1 & 1) == 0) {
            v2 = (v & 0x30) == 0 ? (((s)o1).changed(z) ? 0x20 : 16) | v : v;
        }
        else {
            v2 = v | 0x30;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92491 & v2) != 0x92490 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null));
            s1 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), s1, o1, v2 >> 3 & 14 | v2 >> 12 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5.INSTANCE, w1, x2, a2, q0, o1, v2 & 0xE000 | (v2 & 0x380 | 0x30 | v2 & 0x1C00) | v2 >> 3 & 0x70000);
            a1 = a2;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            x1 = x0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g0, z, w1, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final G $this_AnimatedVisibility;
                final boolean $visible;

                {
                    this.$this_AnimatedVisibility = g0;
                    this.$visible = z;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$this_AnimatedVisibility, this.$visible, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.5() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibility(X0 x00, b0 b00, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        x x1;
        w w2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(836509870);
        if((v1 & 1) == 0) {
            v2 = (v & 0x30) == 0 ? (((v & 0x40) == 0 ? ((s)o1).changed(b00) : ((s)o1).changedInstance(b00)) ? 0x20 : 16) | v : v;
        }
        else {
            v2 = v | 0x30;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92491 & v2) != 0x92490 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.expandHorizontally$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.shrinkHorizontally$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
            String s2 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.rememberTransition(b00, s2, o1, b0.$stable | v2 >> 3 & 14 | v2 >> 12 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9.INSTANCE, w1, x2, a2, q0, o1, v2 & 0xE000 | (v2 & 0x380 | 0x30 | v2 & 0x1C00) | v2 >> 3 & 0x70000);
            w2 = w1;
            s1 = s2;
            a1 = a2;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            x1 = x0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(x00, b00, w2, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final X0 $this_AnimatedVisibility;
                final b0 $visibleState;

                {
                    this.$this_AnimatedVisibility = x00;
                    this.$visibleState = b00;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$this_AnimatedVisibility, this.$visibleState, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.9() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibility(X0 x00, boolean z, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        x x1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-1741346906);
        if((v1 & 1) == 0) {
            v2 = (v & 0x30) == 0 ? (((s)o1).changed(z) ? 0x20 : 16) | v : v;
        }
        else {
            v2 = v | 0x30;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0x92491 & v2) != 0x92490 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandHorizontally$default(null, null, false, null, 15, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkHorizontally$default(null, null, false, null, 15, null));
            s1 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), s1, o1, v2 >> 3 & 14 | v2 >> 12 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3.INSTANCE, w1, x2, a2, q0, o1, v2 & 0xE000 | (v2 & 0x380 | 0x30 | v2 & 0x1C00) | v2 >> 3 & 0x70000);
            a1 = a2;
            x1 = x2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            x1 = x0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(x00, z, w1, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final X0 $this_AnimatedVisibility;
                final boolean $visible;

                {
                    this.$this_AnimatedVisibility = x00;
                    this.$visible = z;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$this_AnimatedVisibility, this.$visible, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.3() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibility(boolean z, w w0, x x0, A a0, String s, q q0, o o0, int v, int v1) {
        String s1;
        A a1;
        w w1;
        x x1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x7C7F8C4E);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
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
            x1 = x0;
        }
        else if((v & 0x180) == 0) {
            x1 = x0;
            v2 |= (((s)o1).changed(x1) ? 0x100 : 0x80);
        }
        else {
            x1 = x0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            x x2 = (v1 & 4) == 0 ? x1 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
            A a2 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
            String s2 = (v1 & 16) == 0 ? s : "AnimatedVisibility";
            AnimatedVisibilityKt.AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), s2, o1, v2 & 14 | v2 >> 9 & 0x70, 0), androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1.INSTANCE, w2, x2, a2, q0, o1, v2 << 3 & 0xE000 | (v2 << 3 & 0x380 | 0x30 | v2 << 3 & 0x1C00) | v2 & 0x70000);
            x1 = x2;
            s1 = s2;
            w1 = w2;
            a1 = a2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            a1 = a0;
            s1 = s;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, w1, x1, a1, s1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final x $enter;
                final A $exit;
                final String $label;
                final w $modifier;
                final boolean $visible;

                {
                    this.$visible = z;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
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
                    AnimatedVisibilityKt.AnimatedVisibility(this.$visible, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility.1() {
                super(1);
            }

            public final Boolean invoke(boolean z) {
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }
        }

    }

    public static final void AnimatedVisibilityImpl(Transition transition0, l l0, w w0, x x0, A a0, q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x19A0F3EB);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(transition0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(x0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changed(a0) ? 0x4000 : 0x2000);
        }
        if((v & 0x30000) == 0) {
            v1 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        int v2 = 0;
        if((74899 & v1) != 74898 || !((s)o1).getSkipping()) {
            if((v1 & 14) == 4) {
                v2 = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | v2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new q(l0, transition0) {
                    final Transition $transition;
                    final l $visible;

                    {
                        this.$visible = l0;
                        this.$transition = transition0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
                    }

                    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                        long v1;
                        N0 n00 = m00.measure-BRTryo0(v);
                        if(q00.isLookingAhead()) {
                            Object object0 = this.$transition.getTargetState();
                            if(!((Boolean)this.$visible.invoke(object0)).booleanValue()) {
                                v1 = g0.A.Companion.getZero-YbymL2g();
                                return q0.layout$default(q00, g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), null, new l() {
                                    final N0 $placeable;

                                    {
                                        this.$placeable = n00;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((M0)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(M0 m00) {
                                        M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        }
                        v1 = B.IntSize(n00.getWidth(), n00.getHeight());
                        return q0.layout$default(q00, g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), null, new l() {
                            final N0 $placeable;

                            {
                                this.$placeable = n00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                            }
                        }, 4, null);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            AnimatedVisibilityKt.AnimatedEnterExitImpl(transition0, l0, W.layout(w0, ((q)object0)), x0, a0, androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2.INSTANCE, null, q0, ((s)o1), v1 & 0x70 | (0x30000 | v1 & 14) | v1 & 0x1C00 | 0xE000 & v1 | v1 << 6 & 0x1C00000, 0x40);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(transition0, l0, w0, x0, a0, q0, v) {
                final int $$changed;
                final q $content;
                final x $enter;
                final A $exit;
                final w $modifier;
                final Transition $transition;
                final l $visible;

                {
                    this.$transition = transition0;
                    this.$visible = l0;
                    this.$modifier = w0;
                    this.$enter = x0;
                    this.$exit = a0;
                    this.$content = q0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AnimatedVisibilityKt.AnimatedVisibilityImpl(this.$transition, this.$visible, this.$modifier, this.$enter, this.$exit, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "current", "Landroidx/compose/animation/EnterExitState;", "target", "invoke", "(Landroidx/compose/animation/EnterExitState;Landroidx/compose/animation/EnterExitState;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2 extends Lambda implements p {
            public static final androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2 INSTANCE;

            static {
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2.INSTANCE = new androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2();
            }

            public androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibilityImpl.2() {
                super(2);
            }

            public final Boolean invoke(EnterExitState enterExitState0, EnterExitState enterExitState1) {
                return enterExitState0 != enterExitState1 || enterExitState1 != EnterExitState.PostExit ? false : true;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((EnterExitState)object0), ((EnterExitState)object1));
            }
        }

    }

    public static final EnterExitState a(Transition transition0, l l0, Object object0, s s0, int v) {
        EnterExitState enterExitState0;
        s0.startMovableGroup(-902048200, transition0);
        if(transition0.isSeeking()) {
            s0.startReplaceGroup(0x7D3F3E2B);
            s0.endReplaceGroup();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                enterExitState0 = EnterExitState.Visible;
            }
            else if(((Boolean)l0.invoke(transition0.getCurrentState())).booleanValue()) {
                enterExitState0 = EnterExitState.PostExit;
            }
            else {
                enterExitState0 = EnterExitState.PreEnter;
            }
        }
        else {
            s0.startReplaceGroup(2101530516);
            Object object1 = s0.rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object1);
            }
            if(((Boolean)l0.invoke(transition0.getCurrentState())).booleanValue()) {
                ((D0)object1).setValue(Boolean.TRUE);
            }
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                enterExitState0 = EnterExitState.Visible;
            }
            else {
                enterExitState0 = ((Boolean)((D0)object1).getValue()).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
            s0.endReplaceGroup();
        }
        s0.endMovableGroup();
        return enterExitState0;
    }

    public static final p access$AnimatedEnterExitImpl$lambda$2(a2 a20) {
        return (p)a20.getValue();
    }

    public static final boolean access$getExitFinished(Transition transition0) {
        return transition0.getCurrentState() == EnterExitState.PostExit && transition0.getTargetState() == EnterExitState.PostExit;
    }
}

