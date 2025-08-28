package androidx.compose.material3;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.r;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class CardKt {
    public static final void Card(a a0, w w0, boolean z, w1 w10, t t0, androidx.compose.material3.w w1, r r0, o o0, q q0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        androidx.compose.material3.w w3;
        t t1;
        w1 w11;
        boolean z2;
        w w2;
        r r1;
        o o5;
        t t2;
        int v3;
        androidx.compose.material3.w w5;
        o o4;
        w w4;
        t t3;
        boolean z1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x8757EAE0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            z1 = z;
        }
        else if((v & 0x180) == 0) {
            z1 = z;
            v2 |= (((s)o2).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o2).changed(w10) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(t0) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w1) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changed(r0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w4 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) == 0) {
                    w11 = w10;
                }
                else {
                    w11 = u.INSTANCE.getShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    t3 = t0;
                }
                else {
                    t3 = u.INSTANCE.cardColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    w5 = w1;
                }
                else {
                    w5 = u.INSTANCE.cardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFFF8FFFF;
                }
                r1 = (v1 & 0x40) == 0 ? r0 : null;
                o4 = (v1 & 0x80) == 0 ? o0 : null;
                v3 = v2;
                t2 = t3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                w4 = w0;
                r1 = r0;
                o4 = o0;
                w11 = w10;
                w5 = w1;
                v3 = v2;
                t2 = t0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0x75CF5E8F);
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
            SurfaceKt.Surface-o_FOJdg(a0, w4, z1, w11, t2.containerColor-vNxB06k$material3_release(z1), t2.contentColor-vNxB06k$material3_release(z1), 0.0f, ((j)w5.shadowElevation$material3_release(z1, o5, ((s)o2), v3 >> 6 & 14 | v3 >> 9 & 0x380).getValue()).unbox-impl(), r1, o5, b.rememberComposableLambda(0x2E4EDFEB, true, new p(q0) {
                final q $content;

                {
                    this.$content = q0;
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
                    q q0 = this.$content;
                    n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w0 = androidx.compose.ui.n.materializeModifier(((s)o0), w.Companion);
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
                    androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w0, f1.getSetModifier());
                    q0.invoke(H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o2), 54), ((s)o2), v3 & 0x1FFE | 0xE000000 & v3 << 6, 6, 0x40);
            w2 = w4;
            w3 = w5;
            z2 = z1;
            o3 = o4;
            t1 = t2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            r1 = r0;
            w2 = w0;
            z2 = z1;
            w11 = w10;
            t1 = t0;
            w3 = w1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z2, w11, t1, w3, r1, o3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$content = q0;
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
                    CardKt.Card(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void Card(w w0, w1 w10, t t0, androidx.compose.material3.w w1, r r0, q q0, androidx.compose.runtime.o o0, int v, int v1) {
        w w3;
        w w4;
        r r1;
        int v5;
        androidx.compose.material3.w w2;
        int v4;
        t t1;
        int v3;
        w1 w11;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x464F98B1);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                w11 = w10;
                v3 = ((s)o1).changed(w11) ? 0x20 : 16;
            }
            else {
                w11 = w10;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                t1 = t0;
                v4 = ((s)o1).changed(t1) ? 0x100 : 0x80;
            }
            else {
                t1 = t0;
                v4 = 0x80;
            }
            v2 |= v4;
        }
        else {
            t1 = t0;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                w2 = w1;
                v5 = ((s)o1).changed(w2) ? 0x800 : 0x400;
            }
            else {
                w2 = w1;
                v5 = 0x400;
            }
            v2 |= v5;
        }
        else {
            w2 = w1;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            r1 = r0;
        }
        else if((v & 0x6000) == 0) {
            r1 = r0;
            v2 |= (((s)o1).changed(r1) ? 0x4000 : 0x2000);
        }
        else {
            r1 = r0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w4 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                    w11 = u.INSTANCE.getShape(((s)o1), 6);
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    t1 = u.INSTANCE.cardColors(((s)o1), 6);
                }
                if((v1 & 8) != 0) {
                    w2 = u.INSTANCE.cardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o1), 0x180000, 0x3F);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    r1 = null;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                w4 = w0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(w4, w11, t1.containerColor-vNxB06k$material3_release(true), t1.contentColor-vNxB06k$material3_release(true), 0.0f, ((j)w2.shadowElevation$material3_release(true, null, ((s)o1), v2 >> 3 & 0x380 | 54).getValue()).unbox-impl(), r1, b.rememberComposableLambda(664103990, true, new p(q0) {
                final q $content;

                {
                    this.$content = q0;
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
                    q q0 = this.$content;
                    n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w0 = androidx.compose.ui.n.materializeModifier(((s)o0), w.Companion);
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
                    androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w0, f1.getSetModifier());
                    q0.invoke(H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v2 & 14 | 0xC00000 | v2 & 0x70 | v2 << 6 & 0x380000, 16);
            w3 = w4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w3 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w3, w11, t1, w2, r1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final w $modifier;
                final w1 $shape;

                {
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$border = r0;
                    this.$content = q0;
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
                    CardKt.Card(this.$modifier, this.$shape, this.$colors, this.$elevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ElevatedCard(a a0, w w0, boolean z, w1 w10, t t0, androidx.compose.material3.w w1, o o0, q q0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        androidx.compose.material3.w w5;
        t t2;
        w1 w12;
        w w4;
        androidx.compose.material3.w w6;
        t t3;
        int v5;
        androidx.compose.material3.w w3;
        int v4;
        t t1;
        int v3;
        w1 w11;
        boolean z1;
        w w2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x91AC5208);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            w2 = w0;
        }
        else if((v & 0x30) == 0) {
            w2 = w0;
            v2 |= (((s)o2).changed(w2) ? 0x20 : 16);
        }
        else {
            w2 = w0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            z1 = z;
        }
        else if((v & 0x180) == 0) {
            z1 = z;
            v2 |= (((s)o2).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                w11 = w10;
                v3 = ((s)o2).changed(w11) ? 0x800 : 0x400;
            }
            else {
                w11 = w10;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                t1 = t0;
                v4 = ((s)o2).changed(t1) ? 0x4000 : 0x2000;
            }
            else {
                t1 = t0;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            t1 = t0;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                w3 = w1;
                v5 = ((s)o2).changed(w3) ? 0x20000 : 0x10000;
            }
            else {
                w3 = w1;
                v5 = 0x10000;
            }
            v2 |= v5;
        }
        else {
            w3 = w1;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w2 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w11 = u.INSTANCE.getElevatedShape(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    t1 = u.INSTANCE.elevatedCardColors(((s)o2), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    w3 = u.INSTANCE.elevatedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                }
                if((v1 & 0x40) == 0) {
                label_108:
                    t3 = t1;
                    w6 = w3;
                    o3 = o0;
                }
                else {
                    o3 = null;
                    t3 = t1;
                    w6 = w3;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_108;
            }
            ((s)o2).endDefaults();
            CardKt.Card(a0, w2, z1, w11, t3, w6, null, o3, q0, ((s)o2), v2 & 14 | 0x180000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0xE000 & v2 | 0x70000 & v2 | 0x1C00000 & v2 << 3 | v2 << 3 & 0xE000000, 0);
            w12 = w11;
            w4 = w2;
            w5 = w6;
            t2 = t3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w4 = w2;
            w12 = w11;
            t2 = t1;
            w5 = w3;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w4, z1, w12, t2, w5, o3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$interactionSource = o0;
                    this.$content = q0;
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
                    CardKt.ElevatedCard(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ElevatedCard(w w0, w1 w10, t t0, androidx.compose.material3.w w1, q q0, androidx.compose.runtime.o o0, int v, int v1) {
        androidx.compose.material3.w w3;
        t t2;
        w1 w11;
        w w2;
        int v4;
        androidx.compose.material3.w w5;
        w1 w12;
        w w4;
        int v3;
        t t1;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(895940201);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(w10) ? 16 : 0x20);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                t1 = t0;
                v3 = ((s)o1).changed(t1) ? 0x100 : 0x80;
            }
            else {
                t1 = t0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            t1 = t0;
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o1).changed(w1) ? 0x400 : 0x800);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w4 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = u.INSTANCE.getElevatedShape(((s)o1), 6);
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    t1 = u.INSTANCE.elevatedCardColors(((s)o1), 6);
                }
                if((v1 & 8) == 0) {
                    v4 = v2;
                    t2 = t1;
                    w5 = w1;
                }
                else {
                    w5 = u.INSTANCE.elevatedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o1), 0x180000, 0x3F);
                    v4 = v2 & 0xFFFFE3FF;
                    t2 = t1;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                w4 = w0;
                w12 = w10;
                w5 = w1;
                v4 = v2;
                t2 = t1;
            }
            ((s)o1).endDefaults();
            CardKt.Card(w4, w12, t2, w5, null, q0, ((s)o1), v4 & 14 | 0x6000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00 | v4 << 3 & 0x70000, 0);
            w2 = w4;
            w11 = w12;
            w3 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w0;
            w11 = w10;
            t2 = t1;
            w3 = w1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w2, w11, t2, w3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final w $modifier;
                final w1 $shape;

                {
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$content = q0;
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
                    CardKt.ElevatedCard(this.$modifier, this.$shape, this.$colors, this.$elevation, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedCard(a a0, w w0, boolean z, w1 w10, t t0, androidx.compose.material3.w w1, r r0, o o0, q q0, androidx.compose.runtime.o o1, int v, int v1) {
        r r1;
        androidx.compose.material3.w w3;
        t t1;
        boolean z1;
        w w2;
        o o3;
        w1 w11;
        androidx.compose.material3.w w5;
        int v3;
        w1 w12;
        w w4;
        r r2;
        androidx.compose.material3.w w6;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-727137250);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= ((v1 & 8) != 0 || !((s)o2).changed(w10) ? 0x400 : 0x800);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(t0) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(w1) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(r0) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((0xC00000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w4 = (v1 & 2) == 0 ? w0 : w.Companion;
                z1 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = u.INSTANCE.getOutlinedShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    t1 = t0;
                }
                else {
                    t1 = u.INSTANCE.outlinedCardColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    w6 = w1;
                }
                else {
                    w6 = u.INSTANCE.outlinedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x180000, 0x3F);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) == 0) {
                    r2 = r0;
                }
                else {
                    r2 = u.INSTANCE.outlinedCardBorder(z1, ((s)o2), v2 >> 6 & 14 | 0x30, 0);
                    v2 &= 0xFFC7FFFF;
                }
                o3 = (v1 & 0x80) == 0 ? o0 : null;
                r1 = r2;
                v3 = v2;
                w5 = w6;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                o3 = o0;
                w4 = w0;
                z1 = z;
                t1 = t0;
                r1 = r0;
                w12 = w10;
                v3 = v2;
                w5 = w1;
            }
            ((s)o2).endDefaults();
            CardKt.Card(a0, w4, z1, w12, t1, w5, r1, o3, q0, ((s)o2), v3 & 0xFFFFFFE, 0);
            w3 = w5;
            w2 = w4;
            w11 = w12;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w11 = w10;
            o3 = o0;
            w2 = w0;
            z1 = z;
            t1 = t0;
            w3 = w1;
            r1 = r0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z1, w11, t1, w3, r1, o3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$content = q0;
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
                    CardKt.OutlinedCard(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedCard(w w0, w1 w10, t t0, androidx.compose.material3.w w1, r r0, q q0, androidx.compose.runtime.o o0, int v, int v1) {
        r r1;
        androidx.compose.material3.w w4;
        t t2;
        w1 w11;
        w w3;
        r r2;
        androidx.compose.material3.w w6;
        w1 w12;
        w w5;
        int v4;
        androidx.compose.material3.w w2;
        int v3;
        t t1;
        int v2;
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x2C20A233);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(w10) ? 16 : 0x20);
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                t1 = t0;
                v3 = ((s)o1).changed(t1) ? 0x100 : 0x80;
            }
            else {
                t1 = t0;
                v3 = 0x80;
            }
            v2 |= v3;
        }
        else {
            t1 = t0;
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                w2 = w1;
                v4 = ((s)o1).changed(w2) ? 0x800 : 0x400;
            }
            else {
                w2 = w1;
                v4 = 0x400;
            }
            v2 |= v4;
        }
        else {
            w2 = w1;
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(r0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w5 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = u.INSTANCE.getOutlinedShape(((s)o1), 6);
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                    t1 = u.INSTANCE.outlinedCardColors(((s)o1), 6);
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w2 = u.INSTANCE.outlinedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o1), 0x180000, 0x3F);
                }
                if((v1 & 16) == 0) {
                    w6 = w2;
                    r2 = r0;
                }
                else {
                    v2 &= 0xFFFF1FFF;
                    r2 = u.INSTANCE.outlinedCardBorder(false, ((s)o1), 0x30, 1);
                    w6 = w2;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w5 = w0;
                w12 = w10;
                w6 = w2;
                r2 = r0;
            }
            t2 = t1;
            ((s)o1).endDefaults();
            CardKt.Card(w5, w12, t2, w6, r2, q0, ((s)o1), 0x7FFFE & v2, 0);
            w3 = w5;
            w11 = w12;
            w4 = w6;
            r1 = r2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w3 = w0;
            w11 = w10;
            t2 = t1;
            w4 = w2;
            r1 = r0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w3, w11, t2, w4, r1, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final t $colors;
                final q $content;
                final androidx.compose.material3.w $elevation;
                final w $modifier;
                final w1 $shape;

                {
                    this.$modifier = w0;
                    this.$shape = w10;
                    this.$colors = t0;
                    this.$elevation = w1;
                    this.$border = r0;
                    this.$content = q0;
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
                    CardKt.OutlinedCard(this.$modifier, this.$shape, this.$colors, this.$elevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

