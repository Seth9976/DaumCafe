package androidx.compose.material3;

import G.b;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class BadgeKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        BadgeKt.a = 4.0f;
        BadgeKt.b = 12.0f;
        BadgeKt.c = 14.0f;
        BadgeKt.d = 6.0f;
    }

    public static final void Badge-eopBjH0(w w0, long v, long v1, q q0, o o0, int v2, int v3) {
        q q2;
        long v10;
        long v9;
        w w1;
        w w7;
        w1 w10;
        w w2;
        q q1;
        int v8;
        long v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x4D601B49);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            if((v3 & 2) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x20 : 16;
            }
            else {
                v5 = v;
                v6 = 16;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v1;
                v8 = 0x80;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            q1 = q0;
        }
        else if((v2 & 0xC00) == 0) {
            q1 = q0;
            v4 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        else {
            q1 = q0;
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v2 & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    v5 = e.INSTANCE.getContainerColor(s0, 6);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v7 = I.contentColorFor-ek8zF_U(v5, s0, v4 >> 3 & 14);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    q1 = null;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
            }
            s0.endDefaults();
            float f = q1 == null ? b.INSTANCE.getSize-D9Ej5fM() : b.INSTANCE.getLargeSize-D9Ej5fM();
            if(q1 == null) {
                s0.startReplaceGroup(0xB432BAD3);
                w10 = f2.getValue(b.INSTANCE.getShape(), s0, 6);
            }
            else {
                s0.startReplaceGroup(-1271801170);
                w10 = f2.getValue(b.INSTANCE.getLargeShape(), s0, 6);
            }
            s0.endReplaceGroup();
            w w3 = BackgroundKt.background-bw27NRU(SizeKt.defaultMinSize-VpY3zN4(w2, f, f), v5, w10);
            w w4 = q1 == null ? w.Companion : PaddingKt.padding-VpY3zN4$default(w.Companion, BadgeKt.a, 0.0f, 2, null);
            w w5 = w3.then(w4);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), s0, 54);
            int v11 = k.getCurrentCompositeKeyHash(s0, 0);
            F f1 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, s0, n00, s0, f1);
            if(s0.getInserting()) {
                w7 = w2;
                z.w(v11, s0, v11, p0);
            }
            else {
                w7 = w2;
                if(!A.areEqual(s0.rememberedValue(), v11)) {
                    z.w(v11, s0, v11, p0);
                }
            }
            Updater.set-impl(s0, w6, f2.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            s0.startReplaceGroup(0x9A5B4407);
            if(q1 != null) {
                ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v7, a3.getValue(b.INSTANCE.getLargeLabelTextFont(), s0, 6), androidx.compose.runtime.internal.b.rememberComposableLambda(0x2ADE5802, true, new p(q1, y00) {
                    final q $content;
                    final X0 $this_Row;

                    {
                        this.$content = q0;
                        this.$this_Row = x00;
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
                        this.$content.invoke(this.$this_Row, o0, 0);
                    }
                }, s0, 54), s0, v4 >> 6 & 14 | 0x180);
            }
            boolean z = !z.B(s0);
            v9 = v5;
            v10 = v7;
            q2 = q1;
            w1 = w7;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v9 = v5;
            v10 = v7;
            q2 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v9, v10, q2, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final q $content;
                final long $contentColor;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$content = q0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BadgeKt.Badge-eopBjH0(this.$modifier, this.$containerColor, this.$contentColor, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BadgedBox(q q0, w w0, q q1, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x53AFAF07);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changedInstance(q1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = U0.mutableFloatStateOf(0.0f);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = U0.mutableFloatStateOf(0.0f);
                s0.updateRememberedValue(object1);
            }
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = U0.mutableFloatStateOf(Infinityf);
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = U0.mutableFloatStateOf(-Infinityf);
                s0.updateRememberedValue(object3);
            }
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = new l(((z0)object0), ((z0)object1), ((z0)object2), ((z0)object3)) {
                    final z0 $greatGrandParentAbsoluteRight$delegate;
                    final z0 $greatGrandParentAbsoluteTop$delegate;
                    final z0 $layoutAbsoluteLeft$delegate;
                    final z0 $layoutAbsoluteTop$delegate;

                    {
                        this.$layoutAbsoluteLeft$delegate = z00;
                        this.$layoutAbsoluteTop$delegate = z01;
                        this.$greatGrandParentAbsoluteRight$delegate = z02;
                        this.$greatGrandParentAbsoluteTop$delegate = z03;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((N)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(N n0) {
                        N n3;
                        O.l l0 = O.boundsInWindow(n0);
                        BadgeKt.access$BadgedBox$lambda$2(this.$layoutAbsoluteLeft$delegate, l0.getLeft());
                        BadgeKt.access$BadgedBox$lambda$5(this.$layoutAbsoluteTop$delegate, l0.getTop());
                        N n1 = n0.getParentLayoutCoordinates();
                        if(n1 == null) {
                            n3 = null;
                        }
                        else {
                            N n2 = n1.getParentLayoutCoordinates();
                            n3 = n2 == null ? null : n2.getParentCoordinates();
                        }
                        if(n3 != null) {
                            O.l l1 = O.boundsInWindow(n3);
                            BadgeKt.access$BadgedBox$lambda$8(this.$greatGrandParentAbsoluteRight$delegate, l1.getRight());
                            BadgeKt.access$BadgedBox$lambda$11(this.$greatGrandParentAbsoluteTop$delegate, l1.getTop());
                        }
                    }
                };
                s0.updateRememberedValue(object4);
            }
            w w3 = B0.onGloballyPositioned(w2, ((l)object4));
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new BadgeKt.BadgedBox.3.1(((z0)object1), ((z0)object0), ((z0)object2), ((z0)object3));
                s0.updateRememberedValue(object5);
            }
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            p p0 = z.e(f1, s0, ((n0)object5), s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            t t0 = w.Companion;
            w w5 = P.layoutId(t0, "anchor");
            d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a1 = f1.getConstructor();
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
            p p1 = z.e(f1, s0, n00, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            q1.invoke(boxScopeInstance0, s0, ((int)((v2 << 3 & 0x1C00 | 54) >> 6 & 0x70 | 6)));
            s0.endNode();
            w w7 = P.layoutId(t0, "badge");
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p2);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            q0.invoke(boxScopeInstance0, s0, ((int)((v2 << 9 & 0x1C00 | 6) >> 6 & 0x70 | 6)));
            s0.endNode();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(q0, w1, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final q $badge;
                final q $content;
                final w $modifier;

                {
                    this.$badge = q0;
                    this.$modifier = w0;
                    this.$content = q1;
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
                    BadgeKt.BadgedBox(this.$badge, this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final float access$BadgedBox$lambda$1(z0 z00) {
        return z00.getFloatValue();
    }

    public static final float access$BadgedBox$lambda$10(z0 z00) {
        return z00.getFloatValue();
    }

    public static final void access$BadgedBox$lambda$11(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final void access$BadgedBox$lambda$2(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final float access$BadgedBox$lambda$4(z0 z00) {
        return z00.getFloatValue();
    }

    public static final void access$BadgedBox$lambda$5(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final float access$BadgedBox$lambda$7(z0 z00) {
        return z00.getFloatValue();
    }

    public static final void access$BadgedBox$lambda$8(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    public static final float getBadgeOffset() {
        return BadgeKt.d;
    }

    public static final float getBadgeWithContentHorizontalOffset() {
        return BadgeKt.b;
    }

    public static final float getBadgeWithContentHorizontalPadding() {
        return BadgeKt.a;
    }

    public static final float getBadgeWithContentVerticalOffset() {
        return BadgeKt.c;
    }
}

