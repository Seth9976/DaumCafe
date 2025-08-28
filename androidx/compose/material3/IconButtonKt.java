package androidx.compose.material3;

import B.e;
import G.K;
import G.u;
import G.x;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.r;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class IconButtonKt {
    public static final void FilledIconButton(a a0, w w0, boolean z, w1 w10, I0 i00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        I0 i02;
        w1 w12;
        boolean z2;
        w w2;
        o o4;
        I0 i03;
        boolean z3;
        int v5;
        int v4;
        I0 i01;
        int v3;
        w1 w11;
        boolean z1;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x5F0DA61B);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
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
                i01 = i00;
                v4 = ((s)o2).changed(i01) ? 0x4000 : 0x2000;
            }
            else {
                i01 = i00;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            i01 = i00;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w11 = J0.INSTANCE.getFilledShape(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    i01 = J0.INSTANCE.filledIconButtonColors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                label_92:
                    v5 = v2;
                    z3 = z1;
                    w12 = w11;
                    i03 = i01;
                    o4 = o0;
                }
                else {
                    v5 = v2;
                    z3 = z1;
                    w12 = w11;
                    i03 = i01;
                    o4 = null;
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
                goto label_92;
            }
            ((s)o2).endDefaults();
            SurfaceKt.Surface-o_FOJdg(a0, q.semantics$default(w1, false, androidx.compose.material3.IconButtonKt.FilledIconButton.1.INSTANCE, 1, null), z3, w12, i03.containerColor-vNxB06k$material3_release(z3), i03.contentColor-vNxB06k$material3_release(z3), 0.0f, 0.0f, null, o4, b.rememberComposableLambda(0xA2FAC4F0, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-VpY3zN4(w.Companion, u.INSTANCE.getContainerWidth-D9Ej5fM(), u.INSTANCE.getContainerHeight-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), v5 & 8078 | v5 << 12 & 0x70000000, 6, 0x1C0);
            i02 = i03;
            z2 = z3;
            w2 = w1;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z2 = z1;
            w12 = w11;
            i02 = i01;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z2, w12, i02, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final I0 $colors;
                final p $content;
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
                    this.$colors = i00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.FilledIconButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.FilledIconButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.FilledIconButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.FilledIconButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.FilledIconButton.1();
            }

            public androidx.compose.material3.IconButtonKt.FilledIconButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c());
            }
        }

    }

    public static final void FilledIconToggleButton(boolean z, l l0, w w0, boolean z1, w1 w10, K0 k00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        K0 k02;
        w1 w12;
        boolean z3;
        w w2;
        o o4;
        K0 k03;
        w1 w13;
        w w3;
        int v5;
        int v4;
        K0 k01;
        int v3;
        w1 w11;
        boolean z2;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x9A2F19A0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z1;
        }
        else if((v & 0xC00) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                w11 = w10;
                v3 = ((s)o2).changed(w11) ? 0x4000 : 0x2000;
            }
            else {
                w11 = w10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                k01 = k00;
                v4 = ((s)o2).changed(k01) ? 0x20000 : 0x10000;
            }
            else {
                k01 = k00;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            k01 = k00;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    w11 = J0.INSTANCE.getFilledShape(((s)o2), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    k01 = J0.INSTANCE.filledIconToggleButtonColors(((s)o2), 6);
                }
                if((v1 & 0x40) == 0) {
                label_97:
                    w13 = w11;
                    k03 = k01;
                    o4 = o0;
                    v5 = v2;
                    w3 = w1;
                }
                else {
                    v5 = v2;
                    w3 = w1;
                    w13 = w11;
                    k03 = k01;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_97;
            }
            ((s)o2).endDefaults();
            int v6 = v5 >> 9 & 14 | v5 << 3 & 0x70 | v5 >> 9 & 0x380;
            SurfaceKt.Surface-d85dljk(z, l0, q.semantics$default(w3, false, androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1.INSTANCE, 1, null), z2, w13, ((b0)k03.containerColor$material3_release(z2, z, ((s)o2), v6).getValue()).unbox-impl(), ((b0)k03.contentColor$material3_release(z2, z, ((s)o2), v6).getValue()).unbox-impl(), 0.0f, 0.0f, null, o4, b.rememberComposableLambda(1235871670, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-VpY3zN4(w.Companion, u.INSTANCE.getContainerWidth-D9Ej5fM(), u.INSTANCE.getContainerHeight-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), 0xFC7E & v5, v5 >> 18 & 14 | 0x30, 0x380);
            w2 = w3;
            w12 = w13;
            o3 = o4;
            k02 = k03;
            z3 = z2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z3 = z2;
            w12 = w11;
            k02 = k01;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w2, z3, w12, k02, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final K0 $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;
                final w1 $shape;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$shape = w10;
                    this.$colors = k00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.FilledIconToggleButton(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1();
            }

            public androidx.compose.material3.IconButtonKt.FilledIconToggleButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getCheckbox-o7Vup1c());
            }
        }

    }

    public static final void FilledTonalIconButton(a a0, w w0, boolean z, w1 w10, I0 i00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        I0 i02;
        w1 w12;
        boolean z2;
        w w2;
        o o4;
        I0 i03;
        boolean z3;
        int v5;
        int v4;
        I0 i01;
        int v3;
        w1 w11;
        boolean z1;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xD1460F19);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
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
                i01 = i00;
                v4 = ((s)o2).changed(i01) ? 0x4000 : 0x2000;
            }
            else {
                i01 = i00;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            i01 = i00;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w11 = J0.INSTANCE.getFilledShape(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    i01 = J0.INSTANCE.filledTonalIconButtonColors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                label_92:
                    v5 = v2;
                    z3 = z1;
                    w12 = w11;
                    i03 = i01;
                    o4 = o0;
                }
                else {
                    v5 = v2;
                    z3 = z1;
                    w12 = w11;
                    i03 = i01;
                    o4 = null;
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
                goto label_92;
            }
            ((s)o2).endDefaults();
            SurfaceKt.Surface-o_FOJdg(a0, q.semantics$default(w1, false, androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1.INSTANCE, 1, null), z3, w12, i03.containerColor-vNxB06k$material3_release(z3), i03.contentColor-vNxB06k$material3_release(z3), 0.0f, 0.0f, null, o4, b.rememberComposableLambda(0x9653ED64, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-VpY3zN4(w.Companion, x.INSTANCE.getContainerWidth-D9Ej5fM(), x.INSTANCE.getContainerHeight-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), v5 & 8078 | v5 << 12 & 0x70000000, 6, 0x1C0);
            i02 = i03;
            z2 = z3;
            w2 = w1;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z2 = z1;
            w12 = w11;
            i02 = i01;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z2, w12, i02, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final I0 $colors;
                final p $content;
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
                    this.$colors = i00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.FilledTonalIconButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1();
            }

            public androidx.compose.material3.IconButtonKt.FilledTonalIconButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c());
            }
        }

    }

    public static final void FilledTonalIconToggleButton(boolean z, l l0, w w0, boolean z1, w1 w10, K0 k00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        K0 k02;
        w1 w12;
        boolean z3;
        w w2;
        o o4;
        K0 k03;
        w1 w13;
        w w3;
        int v5;
        int v4;
        K0 k01;
        int v3;
        w1 w11;
        boolean z2;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1676089246);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z1;
        }
        else if((v & 0xC00) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                w11 = w10;
                v3 = ((s)o2).changed(w11) ? 0x4000 : 0x2000;
            }
            else {
                w11 = w10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                k01 = k00;
                v4 = ((s)o2).changed(k01) ? 0x20000 : 0x10000;
            }
            else {
                k01 = k00;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            k01 = k00;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    w11 = J0.INSTANCE.getFilledShape(((s)o2), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    k01 = J0.INSTANCE.filledTonalIconToggleButtonColors(((s)o2), 6);
                }
                if((v1 & 0x40) == 0) {
                label_97:
                    w13 = w11;
                    k03 = k01;
                    o4 = o0;
                    v5 = v2;
                    w3 = w1;
                }
                else {
                    v5 = v2;
                    w3 = w1;
                    w13 = w11;
                    k03 = k01;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                goto label_97;
            }
            ((s)o2).endDefaults();
            int v6 = v5 >> 9 & 14 | v5 << 3 & 0x70 | v5 >> 9 & 0x380;
            SurfaceKt.Surface-d85dljk(z, l0, q.semantics$default(w3, false, androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1.INSTANCE, 1, null), z2, w13, ((b0)k03.containerColor$material3_release(z2, z, ((s)o2), v6).getValue()).unbox-impl(), ((b0)k03.contentColor$material3_release(z2, z, ((s)o2), v6).getValue()).unbox-impl(), 0.0f, 0.0f, null, o4, b.rememberComposableLambda(-58218680, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-VpY3zN4(w.Companion, x.INSTANCE.getContainerWidth-D9Ej5fM(), x.INSTANCE.getContainerHeight-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), 0xFC7E & v5, v5 >> 18 & 14 | 0x30, 0x380);
            w2 = w3;
            w12 = w13;
            o3 = o4;
            k02 = k03;
            z3 = z2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z3 = z2;
            w12 = w11;
            k02 = k01;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w2, z3, w12, k02, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final K0 $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;
                final w1 $shape;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$shape = w10;
                    this.$colors = k00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.FilledTonalIconToggleButton(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1();
            }

            public androidx.compose.material3.IconButtonKt.FilledTonalIconToggleButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getCheckbox-o7Vup1c());
            }
        }

    }

    public static final void IconButton(a a0, w w0, boolean z, I0 i00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        boolean z2;
        w w2;
        boolean z3;
        o o4;
        int v4;
        int v3;
        I0 i01;
        boolean z1;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xBBE0CA0E);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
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
                i01 = i00;
                v3 = ((s)o2).changed(i01) ? 0x800 : 0x400;
            }
            else {
                i01 = i00;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            i01 = i00;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    i01 = J0.INSTANCE.iconButtonColors(((s)o2), 6);
                }
                if((v1 & 16) == 0) {
                label_71:
                    v4 = v2;
                    w2 = w1;
                    z3 = z1;
                    o4 = o0;
                }
                else {
                    v4 = v2;
                    o4 = null;
                    w2 = w1;
                    z3 = z1;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                goto label_71;
            }
            ((s)o2).endDefaults();
            w w3 = ClickableKt.clickable-O2vRcR0$default(BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(SizeKt.size-3ABfNKs(O0.minimumInteractiveComponentSize(w2), G.z.INSTANCE.getStateLayerSize-D9Ej5fM()), f2.getValue(G.z.INSTANCE.getStateLayerShape(), ((s)o2), 6)), i01.containerColor-vNxB06k$material3_release(z3), null, 2, null), o4, N1.rippleOrFallbackImplementation-9IZ8Weo(false, j.constructor-impl(G.z.INSTANCE.getStateLayerSize-D9Ej5fM() / 2.0f), 0L, ((s)o2), 54, 4), z3, null, androidx.compose.ui.semantics.l.box-impl(androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c()), a0, 8, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v5 = k.getCurrentCompositeKeyHash(((s)o2), 0);
            F f0 = ((s)o2).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o2), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o2).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o2).startReusableNode();
            if(((s)o2).getInserting()) {
                ((s)o2).createNode(a1);
            }
            else {
                ((s)o2).useNode();
            }
            androidx.compose.runtime.o o5 = Updater.constructor-impl(((s)o2));
            p p1 = z.e(f1, o5, n00, o5, f0);
            if(((s)o5).getInserting() || !A.areEqual(((s)o5).rememberedValue(), v5)) {
                z.w(v5, ((s)o5), v5, p1);
            }
            Updater.set-impl(((s)o5), w4, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(i01.contentColor-vNxB06k$material3_release(z3))), p0, ((s)o2), v4 >> 12 & 0x70 | a1.$stable);
            ((s)o2).endNode();
            z2 = z3;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z2 = z1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z2, i01, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final I0 $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = i00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.IconButton(this.$onClick, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void IconToggleButton(boolean z, l l0, w w0, boolean z1, K0 k00, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        K0 k02;
        boolean z3;
        w w1;
        int v4;
        w w2;
        boolean z4;
        o o4;
        K0 k03;
        int v3;
        K0 k01;
        boolean z2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x2947A793);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z1;
        }
        else if((v & 0xC00) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                k01 = k00;
                v3 = ((s)o2).changed(k01) ? 0x4000 : 0x2000;
            }
            else {
                k01 = k00;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            k01 = k00;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    k01 = J0.INSTANCE.iconToggleButtonColors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                    v4 = v2;
                    k03 = k01;
                    o4 = o0;
                }
                else {
                    v4 = v2;
                    o4 = null;
                    k03 = k01;
                }
                z4 = z2;
                w2 = w3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                k03 = k01;
                o4 = o0;
                z4 = z2;
                w2 = w0;
                v4 = v2;
            }
            ((s)o2).endDefaults();
            int v5 = v4 >> 9 & 14 | v4 << 3 & 0x70 | v4 >> 6 & 0x380;
            w w4 = BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(SizeKt.size-3ABfNKs(O0.minimumInteractiveComponentSize(w2), G.z.INSTANCE.getStateLayerSize-D9Ej5fM()), f2.getValue(G.z.INSTANCE.getStateLayerShape(), ((s)o2), 6)), ((b0)k03.containerColor$material3_release(z4, z, ((s)o2), v5).getValue()).unbox-impl(), null, 2, null);
            int v6 = androidx.compose.ui.semantics.l.Companion.getCheckbox-o7Vup1c();
            w w5 = ToggleableKt.toggleable-O2vRcR0(w4, z, o4, N1.rippleOrFallbackImplementation-9IZ8Weo(false, j.constructor-impl(G.z.INSTANCE.getStateLayerSize-D9Ej5fM() / 2.0f), 0L, ((s)o2), 54, 4), z4, androidx.compose.ui.semantics.l.box-impl(v6), l0);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v7 = k.getCurrentCompositeKeyHash(((s)o2), 0);
            F f0 = ((s)o2).getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(((s)o2), w5);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o2).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o2).startReusableNode();
            if(((s)o2).getInserting()) {
                ((s)o2).createNode(a0);
            }
            else {
                ((s)o2).useNode();
            }
            androidx.compose.runtime.o o5 = Updater.constructor-impl(((s)o2));
            p p1 = z.e(f1, o5, n00, o5, f0);
            if(((s)o5).getInserting() || !A.areEqual(((s)o5).rememberedValue(), v7)) {
                z.w(v7, ((s)o5), v7, p1);
            }
            Updater.set-impl(((s)o5), w6, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)k03.contentColor$material3_release(z4, z, ((s)o2), v5).getValue()).unbox-impl())), p0, ((s)o2), a1.$stable | v4 >> 15 & 0x70);
            ((s)o2).endNode();
            w1 = w2;
            z3 = z4;
            k02 = k03;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z2;
            k02 = k01;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w1, z3, k02, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final K0 $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = k00;
                    this.$interactionSource = o0;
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
                    IconButtonKt.IconToggleButton(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedIconButton(a a0, w w0, boolean z, w1 w10, I0 i00, r r0, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        r r2;
        I0 i02;
        w1 w12;
        boolean z2;
        w w2;
        o o3;
        o o4;
        r r4;
        I0 i03;
        int v5;
        r r1;
        int v4;
        I0 i01;
        int v3;
        w1 w11;
        boolean z1;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-1746603025);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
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
                i01 = i00;
                v4 = ((s)o2).changed(i01) ? 0x4000 : 0x2000;
            }
            else {
                i01 = i00;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            i01 = i00;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                r1 = r0;
                v5 = ((s)o2).changed(r1) ? 0x20000 : 0x10000;
            }
            else {
                r1 = r0;
                v5 = 0x10000;
            }
            v2 |= v5;
        }
        else {
            r1 = r0;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x180000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 2) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w11 = J0.INSTANCE.getOutlinedShape(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    i01 = J0.INSTANCE.outlinedIconButtonColors(((s)o2), 6);
                }
                if((v1 & 0x20) != 0) {
                    r r3 = J0.INSTANCE.outlinedIconButtonBorder(z1, ((s)o2), v2 >> 6 & 14 | 0x30);
                    v2 &= 0xFFF8FFFF;
                    r1 = r3;
                }
                if((v1 & 0x40) == 0) {
                label_111:
                    o4 = o0;
                    w12 = w11;
                    i03 = i01;
                    r4 = r1;
                }
                else {
                    w12 = w11;
                    i03 = i01;
                    r4 = r1;
                    o4 = null;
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
                goto label_111;
            }
            ((s)o2).endDefaults();
            SurfaceKt.Surface-o_FOJdg(a0, q.semantics$default(w1, false, androidx.compose.material3.IconButtonKt.OutlinedIconButton.1.INSTANCE, 1, null), z1, w12, i03.containerColor-vNxB06k$material3_release(z1), i03.contentColor-vNxB06k$material3_release(z1), 0.0f, 0.0f, r4, o4, b.rememberComposableLambda(0x22B5B07A, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-3ABfNKs(w.Companion, K.INSTANCE.getContainerSize-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), v2 & 8078 | 0xE000000 & v2 << 9 | v2 << 9 & 0x70000000, 6, 0xC0);
            i02 = i03;
            z2 = z1;
            w2 = w1;
            r2 = r4;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            o3 = o0;
            w2 = w1;
            z2 = z1;
            w12 = w11;
            i02 = i01;
            r2 = r1;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w2, z2, w12, i02, r2, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final I0 $colors;
                final p $content;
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
                    this.$colors = i00;
                    this.$border = r0;
                    this.$interactionSource = o0;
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
                    IconButtonKt.OutlinedIconButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$border, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.OutlinedIconButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.OutlinedIconButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.OutlinedIconButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.OutlinedIconButton.1();
            }

            public androidx.compose.material3.IconButtonKt.OutlinedIconButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c());
            }
        }

    }

    public static final void OutlinedIconToggleButton(boolean z, l l0, w w0, boolean z1, w1 w10, K0 k00, r r0, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        r r2;
        K0 k02;
        w1 w12;
        boolean z3;
        w w2;
        int v6;
        o o4;
        int v5;
        r r1;
        int v4;
        K0 k01;
        int v3;
        w1 w11;
        boolean z2;
        w w1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(1470292106);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            w1 = w0;
        }
        else if((v & 0x180) == 0) {
            w1 = w0;
            v2 |= (((s)o2).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z1;
        }
        else if((v & 0xC00) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                w11 = w10;
                v3 = ((s)o2).changed(w11) ? 0x4000 : 0x2000;
            }
            else {
                w11 = w10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            w11 = w10;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                k01 = k00;
                v4 = ((s)o2).changed(k01) ? 0x20000 : 0x10000;
            }
            else {
                k01 = k00;
                v4 = 0x10000;
            }
            v2 |= v4;
        }
        else {
            k01 = k00;
        }
        if((0x180000 & v) == 0) {
            if((v1 & 0x40) == 0) {
                r1 = r0;
                v5 = ((s)o2).changed(r1) ? 0x100000 : 0x80000;
            }
            else {
                r1 = r0;
                v5 = 0x80000;
            }
            v2 |= v5;
        }
        else {
            r1 = r0;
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
            v2 |= (((s)o2).changedInstance(p0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                if((v1 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    w11 = J0.INSTANCE.getOutlinedShape(((s)o2), 6);
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    k01 = J0.INSTANCE.outlinedIconToggleButtonColors(((s)o2), 6);
                }
                if((v1 & 0x40) != 0) {
                    r r3 = J0.INSTANCE.outlinedIconToggleButtonBorder(z2, z, ((s)o2), v2 >> 9 & 14 | 0x180 | v2 << 3 & 0x70);
                    v2 &= 0xFFC7FFFF;
                    r1 = r3;
                }
                if((v1 & 0x80) == 0) {
                    o4 = o0;
                    v6 = v2;
                }
                else {
                    v6 = v2;
                    o4 = null;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                o4 = o0;
                v6 = v2;
            }
            ((s)o2).endDefaults();
            int v7 = v6 >> 9 & 14 | v6 << 3 & 0x70 | v6 >> 9 & 0x380;
            SurfaceKt.Surface-d85dljk(z, l0, q.semantics$default(w1, false, androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1.INSTANCE, 1, null), z2, w11, ((b0)k01.containerColor$material3_release(z2, z, ((s)o2), v7).getValue()).unbox-impl(), ((b0)k01.contentColor$material3_release(z2, z, ((s)o2), v7).getValue()).unbox-impl(), 0.0f, 0.0f, r1, o4, b.rememberComposableLambda(0x47FB63B4, true, new p(p0) {
                final p $content;

                {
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
                    w w0 = SizeKt.size-3ABfNKs(w.Companion, K.INSTANCE.getContainerSize-D9Ej5fM());
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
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
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o2), 54), ((s)o2), 0xFC7E & v6 | 0x70000000 & v6 << 9, v6 >> 21 & 14 | 0x30, 0x180);
            w12 = w11;
            r2 = r1;
            o3 = o4;
            k02 = k01;
            z3 = z2;
            w2 = w1;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w2 = w1;
            z3 = z2;
            w12 = w11;
            k02 = k01;
            r2 = r1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w2, z3, w12, k02, r2, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final boolean $checked;
                final K0 $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final l $onCheckedChange;
                final w1 $shape;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$shape = w10;
                    this.$colors = k00;
                    this.$border = r0;
                    this.$interactionSource = o0;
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
                    IconButtonKt.OutlinedIconToggleButton(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$border, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1 extends Lambda implements l {
            public static final androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1 INSTANCE;

            static {
                androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1.INSTANCE = new androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1();
            }

            public androidx.compose.material3.IconButtonKt.OutlinedIconToggleButton.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getCheckbox-o7Vup1c());
            }
        }

    }
}

