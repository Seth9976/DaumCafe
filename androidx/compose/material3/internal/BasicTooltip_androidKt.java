package androidx.compose.material3.internal;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.u0;
import androidx.compose.material3.S2;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.t;
import androidx.compose.ui.window.u;
import com.google.common.base.z;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;

public abstract class BasicTooltip_androidKt {
    public static final void BasicTooltipBox(t t0, p p0, S2 s20, w w0, boolean z, boolean z1, p p1, o o0, int v, int v1) {
        boolean z4;
        boolean z3;
        s s1;
        s s0;
        boolean z2;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xDF2FE401);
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
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((v & 0x200) == 0 ? ((s)o1).changed(s20) : ((s)o1).changedInstance(s20)) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            w1 = w0;
        }
        else if((v & 0xC00) == 0) {
            w1 = w0;
            v2 |= (((s)o1).changed(w1) ? 0x800 : 0x400);
        }
        else {
            w1 = w0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            z2 = z1;
        }
        else if((0x30000 & v) == 0) {
            z2 = z1;
            v2 |= (((s)o1).changed(z2) ? 0x20000 : 0x10000);
        }
        else {
            z2 = z1;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 8) == 0 ? w1 : w.Companion;
            boolean z5 = true;
            boolean z6 = (v1 & 16) == 0 ? z : true;
            if((v1 & 0x20) != 0) {
                z2 = true;
            }
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v3 = ((I)object0).getCoroutineScope();
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(((s)o1), w.Companion);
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
            p p2 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p2);
            }
            e.B(f1, ((s)o2), w3, ((s)o1), 0xDAB1E02B);
            if(s20.isVisible()) {
                s0 = (s)o1;
                BasicTooltip_androidKt.a(t0, s20, v3, z6, p0, ((s)o1), v2 & 14 | v2 >> 3 & 0x70 | v2 >> 3 & 0x1C00 | v2 << 9 & 0xE000);
            }
            else {
                s0 = (s)o1;
            }
            s0.endReplaceGroup();
            BasicTooltip_androidKt.b(z2, s20, w2, p1, s0, v2 >> 15 & 14 | v2 >> 3 & 0x70 | v2 >> 3 & 0x380 | v2 >> 9 & 0x1C00, 0);
            s0.endNode();
            if((v2 & 0x380) == 0x100) {
                s1 = s0;
            }
            else if((v2 & 0x200) != 0) {
                s1 = s0;
                if(!s1.changedInstance(s20)) {
                    z5 = false;
                }
            }
            else {
                s1 = s0;
                z5 = false;
            }
            Object object1 = s1.rememberedValue();
            if(z5 || object1 == n0.getEmpty()) {
                object1 = new l(s20) {
                    final S2 $state;

                    {
                        this.$state = s20;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        return new androidx.compose.material3.internal.l(this.$state);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s1.updateRememberedValue(object1);
            }
            EffectsKt.DisposableEffect(s20, ((l)object1), s1, v2 >> 6 & 14);
            w1 = w2;
            z4 = z2;
            z3 = z6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            z3 = z;
            z4 = z2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(t0, p0, s20, w1, z3, z4, p1, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final boolean $enableUserInput;
                final boolean $focusable;
                final w $modifier;
                final t $positionProvider;
                final S2 $state;
                final p $tooltip;

                {
                    this.$positionProvider = t0;
                    this.$tooltip = p0;
                    this.$state = s20;
                    this.$modifier = w0;
                    this.$focusable = z;
                    this.$enableUserInput = z1;
                    this.$content = p1;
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
                    BasicTooltip_androidKt.BasicTooltipBox(this.$positionProvider, this.$tooltip, this.$state, this.$modifier, this.$focusable, this.$enableUserInput, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(t t0, S2 s20, V v0, boolean z, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xEFB5E14D);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(t0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((v1 & 0x40) == 0 ? ((s)o1).changed(s20) : ((s)o1).changedInstance(s20)) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(v0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            boolean z1 = false;
            String s = Z.k.stringResource(u0.tooltip_description, o1, 0);
            if((v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(s20)) {
                z1 = true;
            }
            boolean z2 = ((s)o1).changedInstance(v0);
            Object object0 = ((s)o1).rememberedValue();
            if((z1 | z2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new BasicTooltip_androidKt.TooltipPopup.1.1(s20, v0);
                ((s)o1).updateRememberedValue(object0);
            }
            AndroidPopup_androidKt.Popup(t0, ((a)object0), new u(z, false, false, false, 14, null), b.rememberComposableLambda(610617071, true, new BasicTooltip_androidKt.TooltipPopup.2(s, p0), ((s)o1), 54), ((s)o1), v2 & 14 | 0xC00, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BasicTooltip_androidKt.TooltipPopup.3(t0, s20, v0, z, p0, v1));
        }
    }

    public static final void access$TooltipPopup(t t0, S2 s20, V v0, boolean z, p p0, o o0, int v1) {
        BasicTooltip_androidKt.a(t0, s20, v0, z, p0, o0, v1);
    }

    public static final void access$WrappedAnchor(boolean z, S2 s20, w w0, p p0, o o0, int v, int v1) {
        BasicTooltip_androidKt.b(z, s20, w0, p0, o0, v, v1);
    }

    public static final void b(boolean z, S2 s20, w w0, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(1848240995);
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
            v2 |= (((v & 0x40) == 0 ? ((s)o1).changed(s20) : ((s)o1).changedInstance(s20)) ? 0x20 : 16);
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
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 4) != 0) {
                w0 = w.Companion;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v3 = ((I)object0).getCoroutineScope();
            String s = Z.k.stringResource(u0.tooltip_label, ((s)o1), 0);
            w w1 = z ? Q.pointerInput(Q.pointerInput(w0, s20, new BasicTooltip_androidKt.handleGestures.1(s20, null)), s20, new BasicTooltip_androidKt.handleGestures.2(s20, null)) : w0;
            if(z) {
                w1 = q.semantics(w1, true, new BasicTooltip_androidKt.anchorSemantics.1(s, v3, s20));
            }
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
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
            p p1 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p1);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            p0.invoke(((s)o1), ((int)(v2 >> 9 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BasicTooltip_androidKt.WrappedAnchor.2(z, s20, w0, p0, v, v1));
        }
    }
}

