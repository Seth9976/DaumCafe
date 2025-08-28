package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.j0;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.internal.BasicTooltip_androidKt;
import androidx.compose.material3.internal.j;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import androidx.compose.ui.window.t;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

public abstract class TooltipKt {
    public static final int TooltipFadeInDuration = 150;
    public static final int TooltipFadeOutDuration = 75;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final O0 f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;

    static {
        TooltipKt.a = 4.0f;
        TooltipKt.b = 24.0f;
        TooltipKt.c = 40.0f;
        TooltipKt.d = 200.0f;
        TooltipKt.e = 4.0f;
        TooltipKt.f = PaddingKt.PaddingValues-YgX7TsA(8.0f, 4.0f);
        TooltipKt.g = 320.0f;
        TooltipKt.h = 16.0f;
        TooltipKt.i = 28.0f;
        TooltipKt.j = 24.0f;
        TooltipKt.k = 16.0f;
        TooltipKt.l = 36.0f;
        TooltipKt.m = 8.0f;
    }

    public static final void TooltipBox(t t0, q q0, S2 s20, w w0, boolean z, boolean z1, p p0, o o0, int v, int v1) {
        boolean z3;
        boolean z2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(1836749106);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((v & 0x200) == 0 ? ((s)o1).changed(s20) : ((s)o1).changedInstance(s20)) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 8) == 0 ? w0 : w.Companion;
            boolean z4 = (v1 & 16) == 0 ? z : true;
            boolean z5 = (v1 & 0x20) == 0 ? z1 : true;
            Transition transition0 = TransitionKt.updateTransition(s20.getTransition(), "tooltip transition", o1, b0.$stable | 0x30, 0);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new TooltipScopeImpl(new a(((D0)object0)) {
                    final D0 $anchorBounds;

                    {
                        this.$anchorBounds = d00;
                        super(0);
                    }

                    public final N invoke() {
                        return (N)this.$anchorBounds.getValue();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                ((s)o1).updateRememberedValue(object1);
            }
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(-1130808188, true, new p(((D0)object0), p0) {
                final D0 $anchorBounds;
                final p $content;

                {
                    this.$anchorBounds = d00;
                    this.$content = p0;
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
                    androidx.compose.ui.t t0 = w.Companion;
                    D0 d00 = this.$anchorBounds;
                    Object object0 = ((s)o0).rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final D0 $anchorBounds;

                            {
                                this.$anchorBounds = d00;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((N)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(N n0) {
                                this.$anchorBounds.setValue(n0);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w0 = B0.onGloballyPositioned(t0, ((l)object0));
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o1), 54);
            BasicTooltip_androidKt.BasicTooltipBox(t0, b.rememberComposableLambda(0xF7151BE8, true, new p(transition0, q0, ((TooltipScopeImpl)object1)) {
                final TooltipScopeImpl $scope;
                final q $tooltip;
                final Transition $transition;

                {
                    this.$transition = transition0;
                    this.$tooltip = q0;
                    this.$scope = tooltipScopeImpl0;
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
                    w w0 = TooltipKt.animateTooltip(w.Companion, this.$transition);
                    q q0 = this.$tooltip;
                    TooltipScopeImpl tooltipScopeImpl0 = this.$scope;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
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
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    q0.invoke(tooltipScopeImpl0, ((s)o0), e.g(f1, ((s)o1), w1, 6));
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), s20, w2, z4, z5, a0, ((s)o1), v2 & 14 | 0x180030 | v2 & 0x380 | v2 & 0x1C00 | 0xE000 & v2 | v2 & 0x70000, 0);
            w1 = w2;
            z2 = z4;
            z3 = z5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t0, q0, s20, w1, z2, z3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final boolean $enableUserInput;
                final boolean $focusable;
                final w $modifier;
                final t $positionProvider;
                final S2 $state;
                final q $tooltip;

                {
                    this.$positionProvider = t0;
                    this.$tooltip = q0;
                    this.$state = s20;
                    this.$modifier = w0;
                    this.$focusable = z;
                    this.$enableUserInput = z1;
                    this.$content = p0;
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
                    TooltipKt.TooltipBox(this.$positionProvider, this.$tooltip, this.$state, this.$modifier, this.$focusable, this.$enableUserInput, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final S2 TooltipState(boolean z, boolean z1, MutatorMutex mutatorMutex0) {
        return new TooltipStateImpl(z, z1, mutatorMutex0);
    }

    public static S2 TooltipState$default(boolean z, boolean z1, MutatorMutex mutatorMutex0, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            mutatorMutex0 = j.INSTANCE.getGlobalMutatorMutex();
        }
        return TooltipKt.TooltipState(z, z1, mutatorMutex0);
    }

    // 去混淆评级： 低(20)
    public static final w animateTooltip(w w0, Transition transition0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? androidx.compose.ui.n.composed(w0, new l(transition0) {
            final Transition $transition$inlined;

            {
                this.$transition$inlined = transition0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("animateTooltip");
                n00.getProperties().set("transition", this.$transition$inlined);
            }
        }, new q(transition0) {
            final Transition $transition;

            {
                this.$transition = transition0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-1498516085);
                Transition transition0 = this.$transition;
                androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 tooltipKt$animateTooltip$2$scale$20 = androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2.INSTANCE;
                u u0 = u.INSTANCE;
                F0 f00 = H0.getVectorConverter(u0);
                boolean z = ((Boolean)transition0.getCurrentState()).booleanValue();
                ((s)o0).startReplaceGroup(0xA36992EF);
                float f = 0.8f;
                float f1 = 1.0f;
                ((s)o0).endReplaceGroup();
                Float float0 = (float)(z ? 1.0f : 0.8f);
                boolean z1 = ((Boolean)transition0.getTargetState()).booleanValue();
                ((s)o0).startReplaceGroup(0xA36992EF);
                if(z1) {
                    f = 1.0f;
                }
                ((s)o0).endReplaceGroup();
                a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f, ((H)tooltipKt$animateTooltip$2$scale$20.invoke(transition0.getSegment(), ((s)o0), 0)), f00, "tooltip transition: scaling", ((s)o0), 0x30000);
                Transition transition1 = this.$transition;
                androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 tooltipKt$animateTooltip$2$alpha$20 = androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2.INSTANCE;
                F0 f01 = H0.getVectorConverter(u0);
                boolean z2 = ((Boolean)transition1.getCurrentState()).booleanValue();
                ((s)o0).startReplaceGroup(2073045083);
                ((s)o0).endReplaceGroup();
                Float float1 = (float)(z2 ? 1.0f : 0.0f);
                boolean z3 = ((Boolean)transition1.getTargetState()).booleanValue();
                ((s)o0).startReplaceGroup(2073045083);
                if(!z3) {
                    f1 = 0.0f;
                }
                ((s)o0).endReplaceGroup();
                a2 a21 = TransitionKt.createTransitionAnimation(transition1, float1, f1, ((H)tooltipKt$animateTooltip$2$alpha$20.invoke(transition1.getSegment(), ((s)o0), 0)), f01, "tooltip transition: alpha", ((s)o0), 0x30000);
                w w1 = w0.graphicsLayer-Ap8cVGQ$default(w0, androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$1(a20), androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$1(a20), androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$3(a21), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFF8, null);
                ((s)o0).endReplaceGroup();
                return w1;

                @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 extends Lambda implements q {
                    public static final androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 INSTANCE;

                    static {
                        androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2.INSTANCE = new androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2();
                    }

                    public androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2() {
                        super(3);
                    }

                    public final H invoke(u0 u00, o o0, int v) {
                        ((s)o0).startReplaceGroup(0xEF3561A0);
                        H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(150, 0, G.getLinearEasing(), 2, null) : androidx.compose.animation.core.f.tween$default(75, 0, G.getLinearEasing(), 2, null);
                        ((s)o0).endReplaceGroup();
                        return h0;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }


                @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 extends Lambda implements q {
                    public static final androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 INSTANCE;

                    static {
                        androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2.INSTANCE = new androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2();
                    }

                    public androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2() {
                        super(3);
                    }

                    public final H invoke(u0 u00, o o0, int v) {
                        ((s)o0).startReplaceGroup(0x170ECC34);
                        H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(150, 0, G.getLinearOutSlowInEasing(), 2, null) : androidx.compose.animation.core.f.tween$default(75, 0, G.getLinearOutSlowInEasing(), 2, null);
                        ((s)o0).endReplaceGroup();
                        return h0;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }

            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final float invoke$lambda$1(a2 a20) {
                return ((Number)a20.getValue()).floatValue();
            }

            private static final float invoke$lambda$3(a2 a20) {
                return ((Number)a20.getValue()).floatValue();
            }
        }) : androidx.compose.ui.n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(transition0) {
            final Transition $transition;

            {
                this.$transition = transition0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-1498516085);
                Transition transition0 = this.$transition;
                androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 tooltipKt$animateTooltip$2$scale$20 = androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2.INSTANCE;
                u u0 = u.INSTANCE;
                F0 f00 = H0.getVectorConverter(u0);
                boolean z = ((Boolean)transition0.getCurrentState()).booleanValue();
                ((s)o0).startReplaceGroup(0xA36992EF);
                float f = 0.8f;
                float f1 = 1.0f;
                ((s)o0).endReplaceGroup();
                Float float0 = (float)(z ? 1.0f : 0.8f);
                boolean z1 = ((Boolean)transition0.getTargetState()).booleanValue();
                ((s)o0).startReplaceGroup(0xA36992EF);
                if(z1) {
                    f = 1.0f;
                }
                ((s)o0).endReplaceGroup();
                a2 a20 = TransitionKt.createTransitionAnimation(transition0, float0, f, ((H)tooltipKt$animateTooltip$2$scale$20.invoke(transition0.getSegment(), ((s)o0), 0)), f00, "tooltip transition: scaling", ((s)o0), 0x30000);
                Transition transition1 = this.$transition;
                androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 tooltipKt$animateTooltip$2$alpha$20 = androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2.INSTANCE;
                F0 f01 = H0.getVectorConverter(u0);
                boolean z2 = ((Boolean)transition1.getCurrentState()).booleanValue();
                ((s)o0).startReplaceGroup(2073045083);
                ((s)o0).endReplaceGroup();
                Float float1 = (float)(z2 ? 1.0f : 0.0f);
                boolean z3 = ((Boolean)transition1.getTargetState()).booleanValue();
                ((s)o0).startReplaceGroup(2073045083);
                if(!z3) {
                    f1 = 0.0f;
                }
                ((s)o0).endReplaceGroup();
                a2 a21 = TransitionKt.createTransitionAnimation(transition1, float1, f1, ((H)tooltipKt$animateTooltip$2$alpha$20.invoke(transition1.getSegment(), ((s)o0), 0)), f01, "tooltip transition: alpha", ((s)o0), 0x30000);
                w w1 = w0.graphicsLayer-Ap8cVGQ$default(w0, androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$1(a20), androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$1(a20), androidx.compose.material3.TooltipKt.animateTooltip.2.invoke$lambda$3(a21), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFF8, null);
                ((s)o0).endReplaceGroup();
                return w1;

                @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 extends Lambda implements q {
                    public static final androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2 INSTANCE;

                    static {
                        androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2.INSTANCE = new androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2();
                    }

                    public androidx.compose.material3.TooltipKt.animateTooltip.2.alpha.2() {
                        super(3);
                    }

                    public final H invoke(u0 u00, o o0, int v) {
                        ((s)o0).startReplaceGroup(0xEF3561A0);
                        H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(150, 0, G.getLinearEasing(), 2, null) : androidx.compose.animation.core.f.tween$default(75, 0, G.getLinearEasing(), 2, null);
                        ((s)o0).endReplaceGroup();
                        return h0;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }


                @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 extends Lambda implements q {
                    public static final androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2 INSTANCE;

                    static {
                        androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2.INSTANCE = new androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2();
                    }

                    public androidx.compose.material3.TooltipKt.animateTooltip.2.scale.2() {
                        super(3);
                    }

                    public final H invoke(u0 u00, o o0, int v) {
                        ((s)o0).startReplaceGroup(0x170ECC34);
                        H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(150, 0, G.getLinearOutSlowInEasing(), 2, null) : androidx.compose.animation.core.f.tween$default(75, 0, G.getLinearOutSlowInEasing(), 2, null);
                        ((s)o0).endReplaceGroup();
                        return h0;
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
                    }
                }

            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final float invoke$lambda$1(a2 a20) {
                return ((Number)a20.getValue()).floatValue();
            }

            private static final float invoke$lambda$3(a2 a20) {
                return ((Number)a20.getValue()).floatValue();
            }
        });
    }

    public static final float getActionLabelBottomPadding() {
        return TooltipKt.m;
    }

    public static final float getActionLabelMinHeight() {
        return TooltipKt.l;
    }

    public static final float getHeightToSubheadFirstLine() {
        return TooltipKt.i;
    }

    public static final O0 getPlainTooltipContentPadding() {
        return TooltipKt.f;
    }

    public static final float getPlainTooltipMaxWidth() {
        return TooltipKt.d;
    }

    public static final float getRichTooltipHorizontalPadding() {
        return TooltipKt.h;
    }

    public static final float getRichTooltipMaxWidth() {
        return TooltipKt.g;
    }

    public static final float getSpacingBetweenTooltipAndAnchor() {
        return TooltipKt.a;
    }

    public static final float getTooltipMinHeight() {
        return TooltipKt.b;
    }

    public static final float getTooltipMinWidth() {
        return TooltipKt.c;
    }

    public static final S2 rememberTooltipState(boolean z, boolean z1, MutatorMutex mutatorMutex0, o o0, int v, int v1) {
        int v2 = 0;
        if((v1 & 1) != 0) {
            z = false;
        }
        if((v1 & 2) != 0) {
            z1 = false;
        }
        if((v1 & 4) != 0) {
            mutatorMutex0 = j.INSTANCE.getGlobalMutatorMutex();
        }
        int v3 = ((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(z1)) && (v & 0x30) != 0x20 ? 0 : 1;
        if((v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(mutatorMutex0) || (v & 0x180) == 0x100) {
            v2 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new TooltipStateImpl(z, z1, mutatorMutex0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (TooltipStateImpl)object0;
    }

    // 去混淆评级： 低(20)
    public static final w textVerticalPadding(w w0, boolean z, boolean z1) {
        return z || z1 ? PaddingKt.padding-qDBjuR0$default(AlignmentLineKt.paddingFromBaseline-VpY3zN4$default(w0, TooltipKt.j, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.k, 7, null) : PaddingKt.padding-VpY3zN4$default(w0, 0.0f, TooltipKt.e, 1, null);
    }
}

