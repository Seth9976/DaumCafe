package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.internal.BasicTooltip_androidKt;
import androidx.compose.material3.internal.k;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import androidx.compose.ui.window.t;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public abstract class LabelKt {
    public static final void Label(q q0, w w0, o o0, boolean z, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        boolean z1;
        o o3;
        w w2;
        S2 s20;
        o o5;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xDF8D2022);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(q0) ? 4 : 2) | v : v;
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
            v2 |= (((s)o2).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o2).getSkipping()) {
            if((v1 & 2) != 0) {
                w1 = w.Companion;
            }
            o o4 = (v1 & 4) == 0 ? o0 : null;
            boolean z2 = (v1 & 8) == 0 ? z : false;
            ((s)o2).startReplaceGroup(0x1EF0E9CD);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o5 = (o)object0;
            }
            else {
                o5 = o4;
            }
            ((s)o2).endReplaceGroup();
            t t0 = Q2.INSTANCE.rememberPlainTooltipPositionProvider-kHDZbjc(0.0f, ((s)o2), 0x30, 1);
            if(z2) {
                ((s)o2).startReplaceGroup(-1087377900);
                Object object1 = ((s)o2).rememberedValue();
                if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object1 = new P0(false, false, 3, null);
                    ((s)o2).updateRememberedValue(object1);
                }
                s20 = (P0)object1;
            }
            else {
                ((s)o2).startReplaceGroup(0x1EF10D29);
                s20 = k.rememberBasicTooltipState(false, false, new MutatorMutex(), ((s)o2), 0, 3);
            }
            ((s)o2).endReplaceGroup();
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            Object object2 = ((s)o2).rememberedValue();
            androidx.compose.runtime.n n0 = androidx.compose.runtime.o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = S1.mutableStateOf$default(null, null, 2, null);
                ((s)o2).updateRememberedValue(object2);
            }
            ref$ObjectRef0.element = (D0)object2;
            Object object3 = ((s)o2).rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = new TooltipScopeImpl(new a(ref$ObjectRef0) {
                    final Ref.ObjectRef $anchorBounds;

                    {
                        this.$anchorBounds = ref$ObjectRef0;
                        super(0);
                    }

                    public final N invoke() {
                        return (N)((D0)this.$anchorBounds.element).getValue();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
                ((s)o2).updateRememberedValue(object3);
            }
            androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x7445AC90, true, new p(ref$ObjectRef0, p0) {
                final Ref.ObjectRef $anchorBounds;
                final p $content;

                {
                    this.$anchorBounds = ref$ObjectRef0;
                    this.$content = p0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    androidx.compose.material3.LabelKt.Label.wrappedContent.1.1 labelKt$Label$wrappedContent$1$10 = new l() {
                        final Ref.ObjectRef $anchorBounds;

                        {
                            this.$anchorBounds = ref$ObjectRef0;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((N)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(N n0) {
                            ((D0)this.$anchorBounds.element).setValue(n0);
                        }
                    };
                    w w0 = B0.onGloballyPositioned(w.Companion, labelKt$Label$wrappedContent$1$10);
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
                    f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54);
            BasicTooltip_androidKt.BasicTooltipBox(t0, b.rememberComposableLambda(784196780, true, new p(q0, ((TooltipScopeImpl)object3)) {
                final q $label;
                final TooltipScopeImpl $scope;

                {
                    this.$label = q0;
                    this.$scope = tooltipScopeImpl0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    this.$label.invoke(this.$scope, o0, 6);
                }
            }, ((s)o2), 54), s20, w1, false, false, a0, ((s)o2), v2 << 6 & 0x1C00 | 0x1B6030, 0);
            LabelKt.a(!z2, s20, o5, ((s)o2), 0);
            o3 = o4;
            w2 = w1;
            z1 = z2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            o3 = o0;
            z1 = z;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, w2, o3, z1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final o $interactionSource;
                final boolean $isPersistent;
                final q $label;
                final w $modifier;

                {
                    this.$label = q0;
                    this.$modifier = w0;
                    this.$interactionSource = o0;
                    this.$isPersistent = z;
                    this.$content = p0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.o o0, int v) {
                    LabelKt.Label(this.$label, this.$modifier, this.$interactionSource, this.$isPersistent, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(boolean z, S2 s20, o o0, androidx.compose.runtime.o o1, int v) {
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xDA9CCD03);
        int v1 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o2).changed(s20) : ((s)o2).changedInstance(s20)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o2).changed(o0) ? 0x100 : 0x80);
        }
        int v2 = 0;
        if((v1 & 0x93) == 0x92 && ((s)o2).getSkipping()) {
            ((s)o2).skipToGroupEnd();
        }
        else if(z) {
            if((v1 & 0x70) == 0x20 || (v1 & 0x40) != 0 && ((s)o2).changedInstance(s20)) {
                v2 = 1;
            }
            Object object0 = ((s)o2).rememberedValue();
            if((((v1 & 0x380) == 0x100 ? 1 : 0) | v2) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new LabelKt.HandleInteractions.1.1(o0, s20, null);
                ((s)o2).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(o0, ((p)object0), ((s)o2), v1 >> 6 & 14);
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new LabelKt.HandleInteractions.2(z, s20, o0, v));
        }
    }

    public static final void access$HandleInteractions(boolean z, S2 s20, o o0, androidx.compose.runtime.o o1, int v) {
        LabelKt.a(z, s20, o0, o1, v);
    }
}

