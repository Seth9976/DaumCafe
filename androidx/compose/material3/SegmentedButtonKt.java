package androidx.compose.material3;

import G.L;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class SegmentedButtonKt {
    public static final float a;

    static {
        SegmentedButtonKt.a = 8.0f;
    }

    public static final void MultiChoiceSegmentedButtonRow-uFdPcIQ(w w0, float f, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x94B2F8B);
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
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 2) != 0) {
                f = SegmentedButtonDefaults.INSTANCE.getBorderWidth-D9Ej5fM();
            }
            w w1 = IntrinsicKt.width(SizeKt.defaultMinSize-VpY3zN4$default(w0, 0.0f, L.INSTANCE.getContainerHeight-D9Ej5fM(), 1, null), IntrinsicSize.Min);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(-f), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w2, f2.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new m1(y00);
                ((s)o1).updateRememberedValue(object0);
            }
            q0.invoke(((m1)object0), ((s)o1), ((int)(v2 >> 3 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, f, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final w $modifier;
                final float $space;

                {
                    this.$modifier = w0;
                    this.$space = f;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SegmentedButtonKt.MultiChoiceSegmentedButtonRow-uFdPcIQ(this.$modifier, this.$space, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SegmentedButton(h2 h20, boolean z, a a0, w1 w10, w w0, boolean z1, U1 u10, r r0, androidx.compose.foundation.interaction.o o0, p p0, p p1, o o1, int v, int v1, int v2) {
        p p2;
        boolean z3;
        w w1;
        androidx.compose.foundation.interaction.o o3;
        r r1;
        U1 u11;
        androidx.compose.foundation.interaction.o o5;
        w w2;
        p p3;
        androidx.compose.foundation.interaction.o o4;
        r r2;
        U1 u12;
        r r3;
        int v4;
        boolean z2;
        int v3;
        o o2 = ((s)o1).startRestartGroup(-1016574361);
        if((0x80000000 & v2) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(h20) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 1) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x20 : 16);
        }
        if((v2 & 2) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 4) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w10) ? 0x800 : 0x400);
        }
        if((v2 & 8) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x30000;
            z2 = z1;
        }
        else if((0x30000 & v) == 0) {
            z2 = z1;
            v3 |= (((s)o2).changed(z2) ? 0x20000 : 0x10000);
        }
        else {
            z2 = z1;
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o2).changed(u10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(r0) ? 0x400000 : 0x800000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x200) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changedInstance(p1) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v2 & 8) == 0 ? w0 : w.Companion;
                if((v2 & 16) != 0) {
                    z2 = true;
                }
                if((v2 & 0x20) == 0) {
                    u12 = u10;
                }
                else {
                    u12 = SegmentedButtonDefaults.INSTANCE.colors(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x40) == 0) {
                    r3 = r0;
                }
                else {
                    long v5 = u12.borderColor-WaAFU9c$material3_release(z2, z);
                    r3 = SegmentedButtonDefaults.borderStroke-l07J4OM$default(SegmentedButtonDefaults.INSTANCE, v5, 0.0f, 2, null);
                    v3 &= 0xFE3FFFFF;
                }
                p3 = (v2 & 0x100) == 0 ? p0 : b.rememberComposableLambda(0x499D9180, true, new p(z) {
                    final boolean $selected;

                    {
                        this.$selected = z;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((o)object0), ((Number)object1).intValue());
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(o o0, int v) {
                        if((v & 3) == 2 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        SegmentedButtonDefaults.INSTANCE.Icon(this.$selected, null, null, o0, 0xC00, 6);
                    }
                }, ((s)o2), 54);
                w2 = w3;
                r2 = r3;
                o4 = (v2 & 0x80) == 0 ? o0 : null;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                u12 = u10;
                r2 = r0;
                o4 = o0;
                p3 = p0;
                w2 = w0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0x6A95FB1D);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o5 = (androidx.compose.foundation.interaction.o)object0;
            }
            else {
                o5 = o4;
            }
            ((s)o2).endReplaceGroup();
            long v6 = u12.containerColor-WaAFU9c$material3_release(z2, z);
            long v7 = u12.contentColor-WaAFU9c$material3_release(z2, z);
            A0 a00 = SegmentedButtonKt.a(o5, ((s)o2));
            SurfaceKt.Surface-d85dljk(z, a0, androidx.compose.ui.semantics.q.semantics$default(SizeKt.defaultMinSize-VpY3zN4(W.layout(X0.weight$default(h20, w2, 1.0f, false, 2, null), new SegmentedButtonKt.interactionZIndex.1(a00, z)), androidx.compose.material3.o.INSTANCE.getMinWidth-D9Ej5fM(), androidx.compose.material3.o.INSTANCE.getMinHeight-D9Ej5fM()), false, androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5.INSTANCE, 1, null), z2, w10, v6, v7, 0.0f, 0.0f, r2, o5, b.rememberComposableLambda(383378045, true, new p(p3, p1) {
                final p $icon;
                final p $label;

                {
                    this.$icon = p0;
                    this.$label = p1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    SegmentedButtonKt.access$SegmentedButtonContent(this.$icon, this.$label, o0, 0);
                }
            }, ((s)o2), 54), ((s)o2), v3 >> 3 & 0x7E | v3 >> 6 & 0x1C00 | 0xE000 & v3 << 3 | v3 << 6 & 0x70000000, 0x30, 0x180);
            p2 = p3;
            w1 = w2;
            r1 = r2;
            o3 = o4;
            u11 = u12;
            z3 = z2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            u11 = u10;
            r1 = r0;
            o3 = o0;
            w1 = w0;
            z3 = z2;
            p2 = p0;
        }
        u1 u13 = ((s)o2).endRestartGroup();
        if(u13 != null) {
            ((RecomposeScopeImpl)u13).updateScope(new p(h20, z, a0, w10, w1, z3, u11, r1, o3, p2, p1, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final U1 $colors;
                final boolean $enabled;
                final p $icon;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final boolean $selected;
                final w1 $shape;
                final h2 $this_SegmentedButton;

                {
                    this.$this_SegmentedButton = h20;
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$shape = w10;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = u10;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$icon = p0;
                    this.$label = p1;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SegmentedButtonKt.SegmentedButton(this.$this_SegmentedButton, this.$selected, this.$onClick, this.$shape, this.$modifier, this.$enabled, this.$colors, this.$border, this.$interactionSource, this.$icon, this.$label, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5 extends Lambda implements l {
            public static final androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5 INSTANCE;

            static {
                androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5.INSTANCE = new androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5();
            }

            public androidx.compose.material3.SegmentedButtonKt.SegmentedButton.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getRadioButton-o7Vup1c());
            }
        }

    }

    public static final void SegmentedButton(l1 l10, boolean z, l l0, w1 w10, w w0, boolean z1, U1 u10, r r0, androidx.compose.foundation.interaction.o o0, p p0, p p1, o o1, int v, int v1, int v2) {
        p p2;
        boolean z3;
        w w1;
        androidx.compose.foundation.interaction.o o3;
        r r1;
        U1 u11;
        androidx.compose.foundation.interaction.o o5;
        p p3;
        boolean z4;
        w w2;
        int v5;
        androidx.compose.foundation.interaction.o o4;
        r r2;
        U1 u12;
        int v7;
        r r3;
        U1 u13;
        int v4;
        boolean z2;
        int v3;
        o o2 = ((s)o1).startRestartGroup(-1596038053);
        if((0x80000000 & v2) == 0) {
            v3 = (v & 6) == 0 ? (((s)o2).changed(l10) ? 4 : 2) | v : v;
        }
        else {
            v3 = v | 6;
        }
        if((v2 & 1) != 0) {
            v3 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v3 |= (((s)o2).changed(z) ? 0x20 : 16);
        }
        if((v2 & 2) != 0) {
            v3 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 4) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w10) ? 0x800 : 0x400);
        }
        if((v2 & 8) != 0) {
            v3 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x4000 : 0x2000);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x30000;
            z2 = z1;
        }
        else if((0x30000 & v) == 0) {
            z2 = z1;
            v3 |= (((s)o2).changed(z2) ? 0x20000 : 0x10000);
        }
        else {
            z2 = z1;
        }
        if((0x180000 & v) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o2).changed(u10) ? 0x80000 : 0x100000);
        }
        if((0xC00000 & v) == 0) {
            v3 |= ((v2 & 0x40) != 0 || !((s)o2).changed(r0) ? 0x400000 : 0x800000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v3 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        if((v2 & 0x200) == 0) {
            v4 = (v1 & 6) == 0 ? v1 | (((s)o2).changedInstance(p1) ? 4 : 2) : v1;
        }
        else {
            v4 = v1 | 6;
        }
        if((v3 & 306783379) != 306783378 || (v4 & 3) != 2 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v2 & 8) == 0 ? w0 : w.Companion;
                if((v2 & 16) != 0) {
                    z2 = true;
                }
                if((v2 & 0x20) == 0) {
                    u13 = u10;
                }
                else {
                    u13 = SegmentedButtonDefaults.INSTANCE.colors(((s)o2), 6);
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x40) == 0) {
                    r3 = r0;
                }
                else {
                    long v6 = u13.borderColor-WaAFU9c$material3_release(z2, z);
                    r3 = SegmentedButtonDefaults.borderStroke-l07J4OM$default(SegmentedButtonDefaults.INSTANCE, v6, 0.0f, 2, null);
                    v3 &= 0xFE3FFFFF;
                }
                if((v2 & 0x100) == 0) {
                    v7 = v3;
                    p3 = p0;
                    w2 = w3;
                }
                else {
                    v7 = v3;
                    w2 = w3;
                    p3 = b.rememberComposableLambda(970447394, true, new p(z) {
                        final boolean $checked;

                        {
                            this.$checked = z;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((o)object0), ((Number)object1).intValue());
                            return kotlin.L.INSTANCE;
                        }

                        public final void invoke(o o0, int v) {
                            if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            SegmentedButtonDefaults.INSTANCE.Icon(this.$checked, null, null, o0, 0xC00, 6);
                        }
                    }, ((s)o2), 54);
                }
                u12 = u13;
                r2 = r3;
                o4 = (v2 & 0x80) == 0 ? o0 : null;
                z4 = z2;
                v5 = v7;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                if((v2 & 0x40) != 0) {
                    v3 &= 0xFE3FFFFF;
                }
                u12 = u10;
                r2 = r0;
                o4 = o0;
                v5 = v3;
                w2 = w0;
                z4 = z2;
                p3 = p0;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(1788099965);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o5 = (androidx.compose.foundation.interaction.o)object0;
            }
            else {
                o5 = o4;
            }
            ((s)o2).endReplaceGroup();
            long v8 = u12.containerColor-WaAFU9c$material3_release(z4, z);
            long v9 = u12.contentColor-WaAFU9c$material3_release(z4, z);
            A0 a00 = SegmentedButtonKt.a(o5, ((s)o2));
            SurfaceKt.Surface-d85dljk(z, l0, SizeKt.defaultMinSize-VpY3zN4(W.layout(X0.weight$default(l10, w2, 1.0f, false, 2, null), new SegmentedButtonKt.interactionZIndex.1(a00, z)), androidx.compose.material3.o.INSTANCE.getMinWidth-D9Ej5fM(), androidx.compose.material3.o.INSTANCE.getMinHeight-D9Ej5fM()), z4, w10, v8, v9, 0.0f, 0.0f, r2, o5, b.rememberComposableLambda(0x617EF585, true, new p(p3, p1) {
                final p $icon;
                final p $label;

                {
                    this.$icon = p0;
                    this.$label = p1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    SegmentedButtonKt.access$SegmentedButtonContent(this.$icon, this.$label, o0, 0);
                }
            }, ((s)o2), 54), ((s)o2), v5 >> 3 & 0x7E | v5 >> 6 & 0x1C00 | 0xE000 & v5 << 3 | v5 << 6 & 0x70000000, 0x30, 0x180);
            w1 = w2;
            r1 = r2;
            o3 = o4;
            p2 = p3;
            u11 = u12;
            z3 = z4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            u11 = u10;
            r1 = r0;
            o3 = o0;
            w1 = w0;
            z3 = z2;
            p2 = p0;
        }
        u1 u14 = ((s)o2).endRestartGroup();
        if(u14 != null) {
            ((RecomposeScopeImpl)u14).updateScope(new p(l10, z, l0, w10, w1, z3, u11, r1, o3, p2, p1, v, v1, v2) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final r $border;
                final boolean $checked;
                final U1 $colors;
                final boolean $enabled;
                final p $icon;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final l $onCheckedChange;
                final w1 $shape;
                final l1 $this_SegmentedButton;

                {
                    this.$this_SegmentedButton = l10;
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$shape = w10;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = u10;
                    this.$border = r0;
                    this.$interactionSource = o0;
                    this.$icon = p0;
                    this.$label = p1;
                    this.$$changed = v;
                    this.$$changed1 = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SegmentedButtonKt.SegmentedButton(this.$this_SegmentedButton, this.$checked, this.$onCheckedChange, this.$shape, this.$modifier, this.$enabled, this.$colors, this.$border, this.$interactionSource, this.$icon, this.$label, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void SingleChoiceSegmentedButtonRow-uFdPcIQ(w w0, float f, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xA55976F6);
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
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 2) != 0) {
                f = SegmentedButtonDefaults.INSTANCE.getBorderWidth-D9Ej5fM();
            }
            w w1 = IntrinsicKt.width(SizeKt.defaultMinSize-VpY3zN4$default(SelectableGroupKt.selectableGroup(w0), 0.0f, L.INSTANCE.getContainerHeight-D9Ej5fM(), 1, null), IntrinsicSize.Min);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(-f), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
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
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w2, f2.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new i2(y00);
                ((s)o1).updateRememberedValue(object0);
            }
            q0.invoke(((i2)object0), ((s)o1), ((int)(v2 >> 3 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, f, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final w $modifier;
                final float $space;

                {
                    this.$modifier = w0;
                    this.$space = f;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(this.$modifier, this.$space, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final A0 a(androidx.compose.foundation.interaction.o o0, s s0) {
        Object object0 = s0.rememberedValue();
        androidx.compose.runtime.n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = D1.mutableIntStateOf(0);
            s0.updateRememberedValue(object0);
        }
        boolean z = s0.changed(o0);
        Object object1 = s0.rememberedValue();
        if(z || object1 == n0.getEmpty()) {
            object1 = new SegmentedButtonKt.interactionCountAsState.1.1(o0, ((A0)object0), null);
            s0.updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(o0, ((p)object1), s0, 0);
        return (A0)object0;
    }

    public static final void access$SegmentedButtonContent(p p0, p p1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1464121570);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w0 = PaddingKt.padding(w.Companion, androidx.compose.material3.o.INSTANCE.getTextButtonContentPadding());
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p2);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            TextKt.ProvideTextStyle(a3.getValue(L.INSTANCE.getLabelTextFont(), ((s)o1), 6), b.rememberComposableLambda(0x54AC860B, true, new SegmentedButtonKt.SegmentedButtonContent.1.1(p0, p1), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new SegmentedButtonKt.SegmentedButtonContent.2(p0, p1, v));
        }
    }

    public static final float access$getIconSpacing$p() {
        return SegmentedButtonKt.a;
    }
}

