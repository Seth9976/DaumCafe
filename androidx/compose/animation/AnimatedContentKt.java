package androidx.compose.animation;

import U7.a;
import U7.l;
import U7.p;
import U7.r;
import androidx.collection.l0;
import androidx.collection.x0;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import java.util.Iterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class AnimatedContentKt {
    public static final void AnimatedContent(Transition transition0, w w0, l l0, g g0, l l1, r r0, o o0, int v, int v1) {
        g g2;
        l l4;
        w w1;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0;
        SnapshotStateList snapshotStateList0;
        l0 l00;
        l l3;
        g g1;
        l l2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF929FA7C);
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
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 2) != 0) {
            v2 |= 0x180;
            l2 = l0;
        }
        else if((v & 0x180) == 0) {
            l2 = l0;
            v2 |= (((s)o1).changedInstance(l2) ? 0x100 : 0x80);
        }
        else {
            l2 = l0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0xC00;
            g1 = g0;
        }
        else if((v & 0xC00) == 0) {
            g1 = g0;
            v2 |= (((s)o1).changed(g1) ? 0x800 : 0x400);
        }
        else {
            g1 = g0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0x6000;
            l3 = l1;
        }
        else if((v & 0x6000) == 0) {
            l3 = l1;
            v2 |= (((s)o1).changedInstance(l3) ? 0x4000 : 0x2000);
        }
        else {
            l3 = l1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 2) != 0) {
                l2 = androidx.compose.animation.AnimatedContentKt.AnimatedContent.4.INSTANCE;
            }
            if((v1 & 4) != 0) {
                g1 = g.Companion.getTopStart();
            }
            if((v1 & 8) != 0) {
                l3 = androidx.compose.animation.AnimatedContentKt.AnimatedContent.5.INSTANCE;
            }
            s s0 = (s)o1;
            LayoutDirection layoutDirection0 = (LayoutDirection)s0.consume(CompositionLocalsKt.getLocalLayoutDirection());
            Object object0 = s0.rememberedValue();
            if((v2 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                object0 = new AnimatedContentTransitionScopeImpl(transition0, g1, layoutDirection0);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if((v2 & 14) == 4 || object1 == o.Companion.getEmpty()) {
                object1 = N1.mutableStateListOf(new Object[]{transition0.getCurrentState()});
                s0.updateRememberedValue(object1);
            }
            Object object2 = s0.rememberedValue();
            if((v2 & 14) == 4 || object2 == o.Companion.getEmpty()) {
                object2 = x0.mutableScatterMapOf();
                s0.updateRememberedValue(object2);
            }
            if(!((SnapshotStateList)object1).contains(transition0.getCurrentState())) {
                ((SnapshotStateList)object1).clear();
                ((SnapshotStateList)object1).add(transition0.getCurrentState());
            }
            if(A.areEqual(transition0.getCurrentState(), transition0.getTargetState())) {
                if(((SnapshotStateList)object1).size() != 1 || !A.areEqual(((SnapshotStateList)object1).get(0), transition0.getCurrentState())) {
                    ((SnapshotStateList)object1).clear();
                    ((SnapshotStateList)object1).add(transition0.getCurrentState());
                }
                if(((l0)object2).getSize() != 1 || ((l0)object2).containsKey(transition0.getCurrentState())) {
                    ((l0)object2).clear();
                }
                ((AnimatedContentTransitionScopeImpl)object0).setContentAlignment(g1);
                ((AnimatedContentTransitionScopeImpl)object0).setLayoutDirection$animation_release(layoutDirection0);
            }
            if(!A.areEqual(transition0.getCurrentState(), transition0.getTargetState()) && !((SnapshotStateList)object1).contains(transition0.getTargetState())) {
                int v3 = 0;
                Iterator iterator0 = ((SnapshotStateList)object1).iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        v3 = -1;
                        break;
                    }
                    Object object3 = iterator0.next();
                    if(A.areEqual(l3.invoke(object3), l3.invoke(transition0.getTargetState()))) {
                        break;
                    }
                    ++v3;
                }
                if(v3 == -1) {
                    ((SnapshotStateList)object1).add(transition0.getTargetState());
                }
                else {
                    ((SnapshotStateList)object1).set(v3, transition0.getTargetState());
                }
            }
            if(!((l0)object2).containsKey(transition0.getTargetState()) || !((l0)object2).containsKey(transition0.getCurrentState())) {
                s0.startReplaceGroup(0x366A3A81);
                ((l0)object2).clear();
                int v4 = ((SnapshotStateList)object1).size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    Object object4 = ((SnapshotStateList)object1).get(v5);
                    ((l0)object2).set(object4, b.rememberComposableLambda(885640742, true, new p(transition0, object4, l2, ((AnimatedContentTransitionScopeImpl)object0), ((SnapshotStateList)object1), r0) {
                        final r $content;
                        final SnapshotStateList $currentlyVisible;
                        final AnimatedContentTransitionScopeImpl $rootScope;
                        final Object $stateForContent;
                        final Transition $this_AnimatedContent;
                        final l $transitionSpec;

                        {
                            this.$this_AnimatedContent = transition0;
                            this.$stateForContent = object0;
                            this.$transitionSpec = l0;
                            this.$rootScope = animatedContentTransitionScopeImpl0;
                            this.$currentlyVisible = snapshotStateList0;
                            this.$content = r0;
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
                            l l0 = this.$transitionSpec;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0 = this.$rootScope;
                            Object object0 = ((s)o0).rememberedValue();
                            n n0 = o.Companion;
                            if(object0 == n0.getEmpty()) {
                                object0 = (q)l0.invoke(animatedContentTransitionScopeImpl0);
                                ((s)o0).updateRememberedValue(object0);
                            }
                            boolean z = ((s)o0).changed(A.areEqual(this.$this_AnimatedContent.getSegment().getTargetState(), this.$stateForContent));
                            Transition transition0 = this.$this_AnimatedContent;
                            Object object1 = this.$stateForContent;
                            l l1 = this.$transitionSpec;
                            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl1 = this.$rootScope;
                            Object object2 = ((s)o0).rememberedValue();
                            if(z || object2 == n0.getEmpty()) {
                                object2 = A.areEqual(transition0.getSegment().getTargetState(), object1) ? androidx.compose.animation.A.Companion.getNone() : ((q)l1.invoke(animatedContentTransitionScopeImpl1)).getInitialContentExit();
                                ((s)o0).updateRememberedValue(object2);
                            }
                            Object object3 = this.$stateForContent;
                            Transition transition1 = this.$this_AnimatedContent;
                            Object object4 = ((s)o0).rememberedValue();
                            if(object4 == n0.getEmpty()) {
                                object4 = new h(A.areEqual(object3, transition1.getTargetState()));
                                ((s)o0).updateRememberedValue(object4);
                            }
                            x x0 = ((q)object0).getTargetContentEnter();
                            t t0 = w.Companion;
                            boolean z1 = ((s)o0).changedInstance(((q)object0));
                            Object object5 = ((s)o0).rememberedValue();
                            if(z1 || object5 == n0.getEmpty()) {
                                object5 = new U7.q() {
                                    final q $specOnEnter;

                                    {
                                        this.$specOnEnter = q0;
                                        super(3);
                                    }

                                    @Override  // U7.q
                                    public Object invoke(Object object0, Object object1, Object object2) {
                                        return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
                                    }

                                    public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                                        N0 n00 = m00.measure-BRTryo0(v);
                                        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(this.$specOnEnter) {
                                            final N0 $placeable;
                                            final q $specOnEnter;

                                            {
                                                this.$placeable = n00;
                                                this.$specOnEnter = q0;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(((M0)object0));
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(M0 m00) {
                                                float f = this.$specOnEnter.getTargetContentZIndex();
                                                m00.place(this.$placeable, 0, 0, f);
                                            }
                                        }, 4, null);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object5);
                            }
                            w w0 = W.layout(t0, ((U7.q)object5));
                            Object object6 = this.$this_AnimatedContent.getTargetState();
                            ((h)object4).setTarget(A.areEqual(this.$stateForContent, object6));
                            w w1 = w0.then(((h)object4));
                            Transition transition2 = this.$this_AnimatedContent;
                            boolean z2 = ((s)o0).changedInstance(this.$stateForContent);
                            Object object7 = this.$stateForContent;
                            Object object8 = ((s)o0).rememberedValue();
                            if(z2 || object8 == n0.getEmpty()) {
                                object8 = new l() {
                                    final Object $stateForContent;

                                    {
                                        this.$stateForContent = object0;
                                        super(1);
                                    }

                                    public final Boolean invoke(Object object0) {
                                        return Boolean.valueOf(A.areEqual(object0, this.$stateForContent));
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        return this.invoke(object0);
                                    }
                                };
                                ((s)o0).updateRememberedValue(object8);
                            }
                            boolean z3 = ((s)o0).changed(((androidx.compose.animation.A)object2));
                            Object object9 = ((s)o0).rememberedValue();
                            if(z3 || object9 == n0.getEmpty()) {
                                object9 = new p() {
                                    final androidx.compose.animation.A $exit;

                                    {
                                        this.$exit = a0;
                                        super(2);
                                    }

                                    public final Boolean invoke(EnterExitState enterExitState0, EnterExitState enterExitState1) {
                                        return enterExitState0 != EnterExitState.PostExit || enterExitState1 != EnterExitState.PostExit || this.$exit.getData$animation_release().getHold() ? false : true;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((EnterExitState)object0), ((EnterExitState)object1));
                                    }
                                };
                                ((s)o0).updateRememberedValue(object9);
                            }
                            AnimatedVisibilityKt.AnimatedEnterExitImpl(transition2, ((l)object8), w1, x0, ((androidx.compose.animation.A)object2), ((p)object9), null, b.rememberComposableLambda(0xDB459A16, true, new U7.q(this.$stateForContent, this.$rootScope, this.$content) {
                                final r $content;
                                final SnapshotStateList $currentlyVisible;
                                final AnimatedContentTransitionScopeImpl $rootScope;
                                final Object $stateForContent;

                                {
                                    this.$currentlyVisible = snapshotStateList0;
                                    this.$stateForContent = object0;
                                    this.$rootScope = animatedContentTransitionScopeImpl0;
                                    this.$content = r0;
                                    super(3);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
                                    if((v & 6) == 0) {
                                        v |= (((v & 8) == 0 ? ((s)o0).changed(animatedVisibilityScope0) : ((s)o0).changedInstance(animatedVisibilityScope0)) ? 4 : 2);
                                    }
                                    if((v & 19) == 18 && ((s)o0).getSkipping()) {
                                        ((s)o0).skipToGroupEnd();
                                        return;
                                    }
                                    boolean z = ((s)o0).changed(this.$currentlyVisible);
                                    boolean z1 = ((s)o0).changedInstance(this.$stateForContent);
                                    boolean z2 = ((s)o0).changedInstance(this.$rootScope);
                                    SnapshotStateList snapshotStateList0 = this.$currentlyVisible;
                                    Object object0 = this.$stateForContent;
                                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0 = this.$rootScope;
                                    Object object1 = ((s)o0).rememberedValue();
                                    if((z | z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                                        object1 = new l(object0, animatedContentTransitionScopeImpl0) {
                                            final SnapshotStateList $currentlyVisible;
                                            final AnimatedContentTransitionScopeImpl $rootScope;
                                            final Object $stateForContent;

                                            {
                                                this.$currentlyVisible = snapshotStateList0;
                                                this.$stateForContent = object0;
                                                this.$rootScope = animatedContentTransitionScopeImpl0;
                                                super(1);
                                            }

                                            public final Y invoke(a0 a00) {
                                                return new androidx.compose.animation.c(this.$currentlyVisible, this.$stateForContent, this.$rootScope);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                return this.invoke(((a0)object0));
                                            }
                                        };
                                        ((s)o0).updateRememberedValue(object1);
                                    }
                                    EffectsKt.DisposableEffect(animatedVisibilityScope0, ((l)object1), ((s)o0), v & 14);
                                    A.checkNotNull(animatedVisibilityScope0, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
                                    D0 d00 = ((j)animatedVisibilityScope0).getTargetSize$animation_release();
                                    this.$rootScope.getTargetSizeMap$animation_release().set(this.$stateForContent, d00);
                                    Object object2 = ((s)o0).rememberedValue();
                                    if(object2 == o.Companion.getEmpty()) {
                                        object2 = new e(animatedVisibilityScope0);
                                        ((s)o0).updateRememberedValue(object2);
                                    }
                                    this.$content.invoke(((e)object2), this.$stateForContent, ((s)o0), 0);
                                }
                            }, ((s)o0), 54), ((s)o0), 0xC00000, 0x40);
                        }
                    }, s0, 54));
                }
                l00 = (l0)object2;
                snapshotStateList0 = (SnapshotStateList)object1;
                animatedContentTransitionScopeImpl0 = (AnimatedContentTransitionScopeImpl)object0;
                s0.endReplaceGroup();
            }
            else {
                s0.startReplaceGroup(0x3691F797);
                s0.endReplaceGroup();
                l00 = (l0)object2;
                snapshotStateList0 = (SnapshotStateList)object1;
                animatedContentTransitionScopeImpl0 = (AnimatedContentTransitionScopeImpl)object0;
            }
            u0 u00 = transition0.getSegment();
            boolean z = s0.changed(animatedContentTransitionScopeImpl0);
            boolean z1 = s0.changed(u00);
            Object object5 = s0.rememberedValue();
            if((z1 | z) != 0 || object5 == o.Companion.getEmpty()) {
                object5 = (q)l2.invoke(animatedContentTransitionScopeImpl0);
                s0.updateRememberedValue(object5);
            }
            w w3 = w2.then(animatedContentTransitionScopeImpl0.createSizeAnimationModifier$animation_release(((q)object5), s0, 0));
            Object object6 = s0.rememberedValue();
            if(object6 == o.Companion.getEmpty()) {
                object6 = new AnimatedContentMeasurePolicy(animatedContentTransitionScopeImpl0);
                s0.updateRememberedValue(object6);
            }
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            Updater.set-impl(s0, ((AnimatedContentMeasurePolicy)object6), f1.getSetMeasurePolicy());
            Updater.set-impl(s0, f0, f1.getSetResolvedCompositionLocals());
            p p0 = f1.getSetCompositeKeyHash();
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p0);
            }
            B.e.B(f1, s0, w4, s0, -1491001814);
            int v7 = snapshotStateList0.size();
            for(int v8 = 0; v8 < v7; ++v8) {
                Object object7 = snapshotStateList0.get(v8);
                s0.startMovableGroup(1908315325, l3.invoke(object7));
                p p1 = (p)l00.get(object7);
                if(p1 == null) {
                    s0.startReplaceGroup(0xC614DA70);
                }
                else {
                    s0.startReplaceGroup(1908317105);
                    p1.invoke(s0, 0);
                }
                s0.endReplaceGroup();
                s0.endMovableGroup();
            }
            boolean z2 = !z.B(s0);
            l4 = l2;
            g2 = g1;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            l4 = l2;
            g2 = g1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(transition0, w1, l4, g2, l3, r0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $content;
                final g $contentAlignment;
                final l $contentKey;
                final w $modifier;
                final Transition $this_AnimatedContent;
                final l $transitionSpec;

                {
                    this.$this_AnimatedContent = transition0;
                    this.$modifier = w0;
                    this.$transitionSpec = l0;
                    this.$contentAlignment = g0;
                    this.$contentKey = l1;
                    this.$content = r0;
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
                    AnimatedContentKt.AnimatedContent(this.$this_AnimatedContent, this.$modifier, this.$transitionSpec, this.$contentAlignment, this.$contentKey, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentKt.AnimatedContent.4 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentKt.AnimatedContent.4 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentKt.AnimatedContent.4.INSTANCE = new androidx.compose.animation.AnimatedContentKt.AnimatedContent.4();
            }

            public androidx.compose.animation.AnimatedContentKt.AnimatedContent.4() {
                super(1);
            }

            public final q invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(220, 90, null, 4, null), 0.0f, 2, null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(androidx.compose.animation.core.f.tween$default(220, 90, null, 4, null), 0.92f, 0L, 4, null)), EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(90, 0, null, 6, null), 0.0f, 2, null));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentKt.AnimatedContent.5 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentKt.AnimatedContent.5 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentKt.AnimatedContent.5.INSTANCE = new androidx.compose.animation.AnimatedContentKt.AnimatedContent.5();
            }

            public androidx.compose.animation.AnimatedContentKt.AnimatedContent.5() {
                super(1);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return object0;
            }
        }

    }

    public static final void AnimatedContent(Object object0, w w0, l l0, g g0, String s, l l1, r r0, o o0, int v, int v1) {
        l l3;
        String s1;
        g g1;
        l l2;
        w w2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x7F1EBC6D);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(object0) : ((s)o1).changedInstance(object0)) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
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
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(g0) ? 0x800 : 0x400);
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
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(r0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            l l4 = (v1 & 4) == 0 ? l0 : androidx.compose.animation.AnimatedContentKt.AnimatedContent.1.INSTANCE;
            g1 = (v1 & 8) == 0 ? g0 : g.Companion.getTopStart();
            s1 = (v1 & 16) == 0 ? s : "AnimatedContent";
            l l5 = (v1 & 0x20) == 0 ? l1 : androidx.compose.animation.AnimatedContentKt.AnimatedContent.2.INSTANCE;
            AnimatedContentKt.AnimatedContent(TransitionKt.updateTransition(object0, s1, o1, v2 & 14 | v2 >> 9 & 0x70, 0), w1, l4, g1, l5, r0, o1, v2 & 0x1FF0 | 0xE000 & v2 >> 3 | v2 >> 3 & 0x70000, 0);
            l2 = l4;
            w2 = w1;
            l3 = l5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            l2 = l0;
            g1 = g0;
            s1 = s;
            l3 = l1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(object0, w2, l2, g1, s1, l3, r0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $content;
                final g $contentAlignment;
                final l $contentKey;
                final String $label;
                final w $modifier;
                final Object $targetState;
                final l $transitionSpec;

                {
                    this.$targetState = object0;
                    this.$modifier = w0;
                    this.$transitionSpec = l0;
                    this.$contentAlignment = g0;
                    this.$label = s;
                    this.$contentKey = l1;
                    this.$content = r0;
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
                    AnimatedContentKt.AnimatedContent(this.$targetState, this.$modifier, this.$transitionSpec, this.$contentAlignment, this.$label, this.$contentKey, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentKt.AnimatedContent.1 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentKt.AnimatedContent.1 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentKt.AnimatedContent.1.INSTANCE = new androidx.compose.animation.AnimatedContentKt.AnimatedContent.1();
            }

            public androidx.compose.animation.AnimatedContentKt.AnimatedContent.1() {
                super(1);
            }

            public final q invoke(AnimatedContentTransitionScope animatedContentTransitionScope0) {
                return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.f.tween$default(220, 90, null, 4, null), 0.0f, 2, null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(androidx.compose.animation.core.f.tween$default(220, 90, null, 4, null), 0.92f, 0L, 4, null)), EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.f.tween$default(90, 0, null, 6, null), 0.0f, 2, null));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AnimatedContentTransitionScope)object0));
            }
        }


        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentKt.AnimatedContent.2 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentKt.AnimatedContent.2 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentKt.AnimatedContent.2.INSTANCE = new androidx.compose.animation.AnimatedContentKt.AnimatedContent.2();
            }

            public androidx.compose.animation.AnimatedContentKt.AnimatedContent.2() {
                super(1);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return object0;
            }
        }

    }

    public static final g0 SizeTransform(boolean z, p p0) {
        return new h0(z, p0);
    }

    public static g0 SizeTransform$default(boolean z, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            p0 = androidx.compose.animation.AnimatedContentKt.SizeTransform.1.INSTANCE;
        }
        return AnimatedContentKt.SizeTransform(z, p0);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00000\u00032\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lg0/A;", "<anonymous parameter 0>", "<anonymous parameter 1>", "Landroidx/compose/animation/core/l0;", "invoke-TemP2vQ", "(JJ)Landroidx/compose/animation/core/l0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.AnimatedContentKt.SizeTransform.1 extends Lambda implements p {
            public static final androidx.compose.animation.AnimatedContentKt.SizeTransform.1 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentKt.SizeTransform.1.INSTANCE = new androidx.compose.animation.AnimatedContentKt.SizeTransform.1();
            }

            public androidx.compose.animation.AnimatedContentKt.SizeTransform.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke-TemP2vQ(((g0.A)object0).unbox-impl(), ((g0.A)object1).unbox-impl());
            }

            public final androidx.compose.animation.core.l0 invoke-TemP2vQ(long v, long v1) {
                return androidx.compose.animation.core.f.spring$default(0.0f, 400.0f, g0.A.box-impl(a1.getVisibilityThreshold(g0.A.Companion)), 1, null);
            }
        }

    }

    public static final q togetherWith(x x0, androidx.compose.animation.A a0) {
        return new q(x0, a0, 0.0f, null, 12, null);
    }

    @kotlin.f
    public static final q with(x x0, androidx.compose.animation.A a0) {
        return new q(x0, a0, 0.0f, null, 12, null);
    }
}

