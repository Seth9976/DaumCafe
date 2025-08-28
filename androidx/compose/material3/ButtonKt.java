package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class ButtonKt {
    public static final void Button(a a0, w w0, boolean z, w1 w10, n n0, q q0, r r0, O0 o00, o o0, U7.q q1, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        O0 o01;
        q q2;
        n n2;
        w1 w12;
        boolean z1;
        r r1;
        w w1;
        o o5;
        O0 o02;
        int v5;
        q q3;
        n n3;
        o o4;
        boolean z2;
        w w2;
        int v4;
        n n1;
        int v3;
        w1 w11;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x26C01063);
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
                n1 = n0;
                v4 = ((s)o2).changed(n1) ? 0x4000 : 0x2000;
            }
            else {
                n1 = n0;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            n1 = n0;
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(q0) ? 0x10000 : 0x20000);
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
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    w11 = androidx.compose.material3.o.INSTANCE.getShape(((s)o2), 6);
                }
                if((v1 & 16) != 0) {
                    n1 = androidx.compose.material3.o.INSTANCE.buttonColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    q3 = q0;
                }
                else {
                    q3 = androidx.compose.material3.o.INSTANCE.buttonElevation-R_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x30000, 0x1F);
                    v2 &= 0xFFF8FFFF;
                }
                r1 = (v1 & 0x40) == 0 ? r0 : null;
                O0 o03 = (v1 & 0x80) == 0 ? o00 : androidx.compose.material3.o.INSTANCE.getContentPadding();
                if((v1 & 0x100) == 0) {
                    o4 = o0;
                    n3 = n1;
                }
                else {
                    n3 = n1;
                    o4 = null;
                }
                v5 = v2;
                o02 = o03;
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
                w2 = w0;
                z2 = z;
                r1 = r0;
                o4 = o0;
                n3 = n1;
                q3 = q0;
                v5 = v2;
                o02 = o00;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0xF1BEC271);
            if(o4 == null) {
                Object object0 = ((s)o2).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                    ((s)o2).updateRememberedValue(object0);
                }
                o5 = (o)object0;
            }
            else {
                o5 = o4;
            }
            ((s)o2).endReplaceGroup();
            long v6 = n3.containerColor-vNxB06k$material3_release(z2);
            long v7 = n3.contentColor-vNxB06k$material3_release(z2);
            ((s)o2).startReplaceGroup(-239150048);
            a2 a20 = q3 == null ? null : q3.shadowElevation$material3_release(z2, o5, ((s)o2), v5 >> 6 & 14 | v5 >> 9 & 0x380);
            ((s)o2).endReplaceGroup();
            float f = a20 == null ? 0.0f : ((j)a20.getValue()).unbox-impl();
            SurfaceKt.Surface-o_FOJdg(a0, androidx.compose.ui.semantics.q.semantics$default(w2, false, androidx.compose.material3.ButtonKt.Button.1.INSTANCE, 1, null), z2, w11, v6, v7, 0.0f, f, r1, o5, b.rememberComposableLambda(0x3902DB2E, true, new p(v7, o02, q1) {
                final U7.q $content;
                final long $contentColor;
                final O0 $contentPadding;

                {
                    this.$contentColor = v;
                    this.$contentPadding = o00;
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
                    k0 k00 = W0.INSTANCE.getTypography(o0, 6).getLabelLarge();
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x4F204156, true, new p(this.$content) {
                        final U7.q $content;
                        final O0 $contentPadding;

                        {
                            this.$contentPadding = o00;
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
                            w w0 = PaddingKt.padding(SizeKt.defaultMinSize-VpY3zN4(w.Companion, androidx.compose.material3.o.INSTANCE.getMinWidth-D9Ej5fM(), androidx.compose.material3.o.INSTANCE.getMinHeight-D9Ej5fM()), this.$contentPadding);
                            U7.q q0 = this.$content;
                            n0 n00 = androidx.compose.foundation.layout.W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), o0, 54);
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
                            androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
                            p p0 = z.e(f1, o1, n00, o1, f0);
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p0);
                            }
                            Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                            q0.invoke(Y0.INSTANCE, ((s)o0), 6);
                            ((s)o0).endNode();
                        }
                    }, o0, 54);
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(this.$contentColor, k00, a0, o0, 0x180);
                }
            }, ((s)o2), 54), ((s)o2), v5 & 8078 | v5 << 6 & 0xE000000, 6, 0x40);
            q2 = q3;
            o01 = o02;
            w1 = w2;
            z1 = z2;
            w12 = w11;
            o3 = o4;
            n2 = n3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            r1 = r0;
            z1 = z;
            w12 = w11;
            n2 = n1;
            q2 = q0;
            o01 = o00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w12, n2, q2, r1, o01, o3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final n $colors;
                final U7.q $content;
                final O0 $contentPadding;
                final q $elevation;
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
                    this.$colors = n0;
                    this.$elevation = q0;
                    this.$border = r0;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$content = q1;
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
                    ButtonKt.Button(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ButtonKt.Button.1 extends Lambda implements l {
            public static final androidx.compose.material3.ButtonKt.Button.1 INSTANCE;

            static {
                androidx.compose.material3.ButtonKt.Button.1.INSTANCE = new androidx.compose.material3.ButtonKt.Button.1();
            }

            public androidx.compose.material3.ButtonKt.Button.1() {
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

    public static final void ElevatedButton(a a0, w w0, boolean z, w1 w10, n n0, q q0, r r0, O0 o00, o o0, U7.q q1, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        O0 o01;
        r r2;
        q q2;
        w1 w11;
        boolean z1;
        n n1;
        w w1;
        o o4;
        int v3;
        n n2;
        r r3;
        q q3;
        w1 w12;
        boolean z2;
        O0 o02;
        w w2;
        r r1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x576EECD9);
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
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(n0) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(q0) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
            r1 = r0;
        }
        else if((0x180000 & v) == 0) {
            r1 = r0;
            v2 |= (((s)o2).changed(r1) ? 0x100000 : 0x80000);
        }
        else {
            r1 = r0;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = androidx.compose.material3.o.INSTANCE.getElevatedShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    n2 = n0;
                }
                else {
                    n2 = androidx.compose.material3.o.INSTANCE.elevatedButtonColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    q3 = q0;
                }
                else {
                    q3 = androidx.compose.material3.o.INSTANCE.elevatedButtonElevation-R_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x30000, 0x1F);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    r1 = null;
                }
                o02 = (v1 & 0x80) == 0 ? o00 : androidx.compose.material3.o.INSTANCE.getContentPadding();
                if((v1 & 0x100) == 0) {
                    v3 = v2;
                    r3 = r1;
                    o4 = o0;
                }
                else {
                    r3 = r1;
                    v3 = v2;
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
                w2 = w0;
                o02 = o00;
                z2 = z;
                w12 = w10;
                q3 = q0;
                r3 = r1;
                n2 = n0;
                v3 = v2;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ButtonKt.Button(a0, w2, z2, w12, n2, q3, r3, o02, o4, q1, ((s)o2), v3 & 0x7FFFFFFE, 0);
            z1 = z2;
            n1 = n2;
            o01 = o02;
            r2 = r3;
            o3 = o4;
            w1 = w2;
            w11 = w12;
            q2 = q3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            n1 = n0;
            z1 = z;
            w11 = w10;
            q2 = q0;
            r2 = r1;
            o01 = o00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w11, n1, q2, r2, o01, o3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final n $colors;
                final U7.q $content;
                final O0 $contentPadding;
                final q $elevation;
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
                    this.$colors = n0;
                    this.$elevation = q0;
                    this.$border = r0;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$content = q1;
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
                    ButtonKt.ElevatedButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void FilledTonalButton(a a0, w w0, boolean z, w1 w10, n n0, q q0, r r0, O0 o00, o o0, U7.q q1, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        O0 o01;
        r r2;
        q q2;
        w1 w11;
        boolean z1;
        n n1;
        w w1;
        o o4;
        int v3;
        n n2;
        r r3;
        q q3;
        w1 w12;
        boolean z2;
        O0 o02;
        w w2;
        r r1;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x999A8DE3);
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
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(n0) ? 0x2000 : 0x4000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((s)o2).changed(q0) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
            r1 = r0;
        }
        else if((0x180000 & v) == 0) {
            r1 = r0;
            v2 |= (((s)o2).changed(r1) ? 0x100000 : 0x80000);
        }
        else {
            r1 = r0;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = androidx.compose.material3.o.INSTANCE.getFilledTonalShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    n2 = n0;
                }
                else {
                    n2 = androidx.compose.material3.o.INSTANCE.filledTonalButtonColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    q3 = q0;
                }
                else {
                    q3 = androidx.compose.material3.o.INSTANCE.filledTonalButtonElevation-R_JCAzs(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o2), 0x30000, 0x1F);
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x40) != 0) {
                    r1 = null;
                }
                o02 = (v1 & 0x80) == 0 ? o00 : androidx.compose.material3.o.INSTANCE.getContentPadding();
                if((v1 & 0x100) == 0) {
                    v3 = v2;
                    r3 = r1;
                    o4 = o0;
                }
                else {
                    r3 = r1;
                    v3 = v2;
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
                w2 = w0;
                o02 = o00;
                z2 = z;
                w12 = w10;
                q3 = q0;
                r3 = r1;
                n2 = n0;
                v3 = v2;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ButtonKt.Button(a0, w2, z2, w12, n2, q3, r3, o02, o4, q1, ((s)o2), v3 & 0x7FFFFFFE, 0);
            z1 = z2;
            n1 = n2;
            o01 = o02;
            r2 = r3;
            o3 = o4;
            w1 = w2;
            w11 = w12;
            q2 = q3;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            n1 = n0;
            z1 = z;
            w11 = w10;
            q2 = q0;
            r2 = r1;
            o01 = o00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w11, n1, q2, r2, o01, o3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final n $colors;
                final U7.q $content;
                final O0 $contentPadding;
                final q $elevation;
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
                    this.$colors = n0;
                    this.$elevation = q0;
                    this.$border = r0;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$content = q1;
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
                    ButtonKt.FilledTonalButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void OutlinedButton(a a0, w w0, boolean z, w1 w10, n n0, q q0, r r0, O0 o00, o o0, U7.q q1, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        O0 o01;
        r r1;
        q q3;
        w1 w11;
        boolean z1;
        n n1;
        w w1;
        o o4;
        O0 o02;
        n n2;
        q q4;
        w1 w12;
        boolean z2;
        int v3;
        w w2;
        q q2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x9AFB4721);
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
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(n0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            q2 = q0;
        }
        else if((0x30000 & v) == 0) {
            q2 = q0;
            v2 |= (((s)o2).changed(q2) ? 0x20000 : 0x10000);
        }
        else {
            q2 = q0;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o2).changed(r0) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = androidx.compose.material3.o.INSTANCE.getOutlinedShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    n2 = n0;
                }
                else {
                    n2 = androidx.compose.material3.o.INSTANCE.outlinedButtonColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) != 0) {
                    q2 = null;
                }
                if((v1 & 0x40) == 0) {
                    r1 = r0;
                }
                else {
                    r1 = androidx.compose.material3.o.INSTANCE.outlinedButtonBorder(z2, ((s)o2), v2 >> 6 & 14 | 0x30, 0);
                    v2 &= 0xFFC7FFFF;
                }
                o02 = (v1 & 0x80) == 0 ? o00 : androidx.compose.material3.o.INSTANCE.getContentPadding();
                v3 = v2;
                if((v1 & 0x100) == 0) {
                    q4 = q2;
                    o4 = o0;
                }
                else {
                    q4 = q2;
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
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                v3 = v2;
                z2 = z;
                w12 = w10;
                q4 = q2;
                r1 = r0;
                n2 = n0;
                o02 = o00;
                o4 = o0;
            }
            ((s)o2).endDefaults();
            ButtonKt.Button(a0, w2, z2, w12, n2, q4, r1, o02, o4, q1, ((s)o2), v3 & 0x7FFFFFFE, 0);
            z1 = z2;
            n1 = n2;
            o01 = o02;
            o3 = o4;
            w1 = w2;
            w11 = w12;
            q3 = q4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            n1 = n0;
            z1 = z;
            w11 = w10;
            q3 = q2;
            r1 = r0;
            o01 = o00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w11, n1, q3, r1, o01, o3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final n $colors;
                final U7.q $content;
                final O0 $contentPadding;
                final q $elevation;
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
                    this.$colors = n0;
                    this.$elevation = q0;
                    this.$border = r0;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$content = q1;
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
                    ButtonKt.OutlinedButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TextButton(a a0, w w0, boolean z, w1 w10, n n0, q q0, r r0, O0 o00, o o0, U7.q q1, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        O0 o01;
        q q3;
        w1 w11;
        boolean z1;
        r r1;
        n n1;
        w w1;
        O0 o02;
        n n2;
        q q4;
        w1 w12;
        boolean z2;
        int v3;
        w w2;
        q q2;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(-2106428362);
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
            v2 |= ((v1 & 16) != 0 || !((s)o2).changed(n0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            q2 = q0;
        }
        else if((0x30000 & v) == 0) {
            q2 = q0;
            v2 |= (((s)o2).changed(q2) ? 0x20000 : 0x10000);
        }
        else {
            q2 = q0;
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
            v2 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o2).changedInstance(q1) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                z2 = (v1 & 4) == 0 ? z : true;
                if((v1 & 8) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = androidx.compose.material3.o.INSTANCE.getTextShape(((s)o2), 6);
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) == 0) {
                    n2 = n0;
                }
                else {
                    n2 = androidx.compose.material3.o.INSTANCE.textButtonColors(((s)o2), 6);
                    v2 &= 0xFFFF1FFF;
                }
                o3 = null;
                if((v1 & 0x20) != 0) {
                    q2 = null;
                }
                r1 = (v1 & 0x40) == 0 ? r0 : null;
                O0 o03 = (v1 & 0x80) == 0 ? o00 : androidx.compose.material3.o.INSTANCE.getTextButtonContentPadding();
                if((v1 & 0x100) == 0) {
                    o3 = o0;
                }
                q4 = q2;
                v3 = v2;
                o02 = o03;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w2 = w0;
                r1 = r0;
                v3 = v2;
                z2 = z;
                w12 = w10;
                q4 = q2;
                n2 = n0;
                o02 = o00;
                o3 = o0;
            }
            ((s)o2).endDefaults();
            ButtonKt.Button(a0, w2, z2, w12, n2, q4, r1, o02, o3, q1, ((s)o2), v3 & 0x7FFFFFFE, 0);
            z1 = z2;
            n1 = n2;
            o01 = o02;
            w1 = w2;
            w11 = w12;
            q3 = q4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            n1 = n0;
            r1 = r0;
            z1 = z;
            w11 = w10;
            q3 = q2;
            o01 = o00;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w11, n1, q3, r1, o01, o3, q1, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final n $colors;
                final U7.q $content;
                final O0 $contentPadding;
                final q $elevation;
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
                    this.$colors = n0;
                    this.$elevation = q0;
                    this.$border = r0;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$content = q1;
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
                    ButtonKt.TextButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$elevation, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

