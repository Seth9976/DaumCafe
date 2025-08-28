package com.kakao.kandinsky.designsystem.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.r;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material3.N1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001Ay\u0010\u0014\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\t2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\u0012\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001AS\u0010\u0016\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001Aa\u0010\u001B\u001A\u00020\u00012\u0006\u0010\u0018\u001A\u00020\u00052\u0012\u0010\u0019\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u001A2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "onClick", "Landroidx/compose/ui/w;", "modifier", "", "enabled", "Landroidx/compose/ui/graphics/w1;", "shape", "Lcom/kakao/kandinsky/designsystem/common/KDButtonColors;", "colors", "Landroidx/compose/foundation/r;", "border", "Landroidx/compose/foundation/layout/O0;", "contentPadding", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/C;", "content", "KDButton", "(LU7/a;Landroidx/compose/ui/w;ZLandroidx/compose/ui/graphics/w1;Lcom/kakao/kandinsky/designsystem/common/KDButtonColors;Landroidx/compose/foundation/r;Landroidx/compose/foundation/layout/O0;Landroidx/compose/foundation/interaction/o;LU7/q;Landroidx/compose/runtime/o;II)V", "KDIconButton", "(LU7/a;Landroidx/compose/ui/w;ZLcom/kakao/kandinsky/designsystem/common/KDButtonColors;Landroidx/compose/foundation/interaction/o;LU7/p;Landroidx/compose/runtime/o;II)V", "checked", "onCheckedChange", "Lcom/kakao/kandinsky/designsystem/common/KDToggleButtonColors;", "KDIconToggleButton", "(ZLU7/l;Landroidx/compose/ui/w;ZLcom/kakao/kandinsky/designsystem/common/KDToggleButtonColors;Landroidx/compose/foundation/interaction/o;LU7/p;Landroidx/compose/runtime/o;II)V", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KDButtonKt {
    public static final void KDButton(a a0, w w0, boolean z, w1 w10, KDButtonColors kDButtonColors0, r r0, O0 o00, o o0, q q0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        KDButtonColors kDButtonColors2;
        w1 w11;
        O0 o01;
        r r1;
        boolean z1;
        w w1;
        w1 w12;
        o o4;
        O0 o02;
        r r2;
        boolean z2;
        w w2;
        KDButtonColors kDButtonColors3;
        int v3;
        KDButtonColors kDButtonColors1;
        int v2;
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(q0, "content");
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xD6A480BC);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o2).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0x1C00) == 0) {
            v2 |= (((s)o2).changed(w10) ? 0x800 : 0x400);
        }
        if((0xE000 & v) == 0) {
            if((v1 & 16) == 0) {
                kDButtonColors1 = kDButtonColors0;
                v3 = ((s)o2).changed(kDButtonColors1) ? 0x4000 : 0x2000;
            }
            else {
                kDButtonColors1 = kDButtonColors0;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            kDButtonColors1 = kDButtonColors0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x70000 & v) == 0) {
            v2 |= (((s)o2).changed(r0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x380000) == 0) {
            v2 |= (((s)o2).changed(o00) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0x1C00000) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((0xE000000 & v) == 0) {
            v2 |= (((s)o2).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0xB6DB6DB & v2) != 0x2492492 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v1 & 2) == 0 ? w0 : w.Companion;
                w1 w13 = (v1 & 8) == 0 ? w10 : m1.getRectangleShape();
                if((v1 & 16) == 0) {
                    kDButtonColors3 = kDButtonColors1;
                }
                else {
                    kDButtonColors3 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, 0L, 0L, 0L, ((s)o2), 0x30000, 0x1F);
                    v2 &= 0xFFFF1FFF;
                }
                O0 o03 = (v1 & 0x40) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 0x80) == 0) {
                    o4 = o0;
                }
                else {
                    ((s)o2).startReplaceGroup(0x3281B098);
                    Object object0 = ((s)o2).rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        ((s)o2).updateRememberedValue(object0);
                    }
                    ((s)o2).endReplaceGroup();
                    o4 = (o)object0;
                }
                w2 = w3;
                z2 = (v1 & 4) == 0 ? z : true;
                w12 = w13;
                kDButtonColors1 = kDButtonColors3;
                r2 = (v1 & 0x20) == 0 ? r0 : null;
                o02 = o03;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w2 = w0;
                z2 = z;
                r2 = r0;
                o02 = o00;
                o4 = o0;
                w12 = w10;
            }
            ((s)o2).endDefaults();
            int v4 = v2 >> 9 & 0x70 | v2 >> 6 & 14;
            long v5 = ((b0)kDButtonColors1.containerColor$designsystem_release(z2, ((s)o2), v4).getValue()).unbox-impl();
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)kDButtonColors1.contentColor$designsystem_release(z2, ((s)o2), v4).getValue()).unbox-impl())), b.rememberComposableLambda(0x127C53FC, true, new p(w2, r2, w12, v5, o4, z2, a0, o02, q0) {
                final r $border;
                final long $containerColor;
                final q $content;
                final O0 $contentPadding;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final w1 $shape;

                {
                    this.$modifier = w0;
                    this.$border = r0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$interactionSource = o0;
                    this.$enabled = z;
                    this.$onClick = a0;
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
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    TextKt.ProvideTextStyle(W0.INSTANCE.getTypography(o0, W0.$stable).getLabelLarge(), b.rememberComposableLambda(1270533419, true, new p(this.$border, this.$shape, this.$containerColor, this.$interactionSource, this.$enabled, this.$onClick, this.$contentPadding, this.$content) {
                        final r $border;
                        final long $containerColor;
                        final q $content;
                        final O0 $contentPadding;
                        final boolean $enabled;
                        final o $interactionSource;
                        final w $modifier;
                        final a $onClick;
                        final w1 $shape;

                        {
                            this.$modifier = w0;
                            this.$border = r0;
                            this.$shape = w10;
                            this.$containerColor = v;
                            this.$interactionSource = o0;
                            this.$enabled = z;
                            this.$onClick = a0;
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
                            if((v & 11) == 2 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = SizeKt.defaultMinSize-VpY3zN4(this.$modifier, 40.0f, 40.0f);
                            r r0 = this.$border;
                            w w1 = r0 == null ? w.Companion : androidx.compose.foundation.p.border(w.Companion, r0, this.$shape);
                            w w2 = f.clip(BackgroundKt.background-bw27NRU(w0.then(w1), this.$containerColor, this.$shape), this.$shape);
                            Y y0 = N1.ripple-H2RKhps$default(false, 0.0f, 0L, 7, null);
                            w w3 = PaddingKt.padding(ClickableKt.clickable-O2vRcR0$default(w2, this.$interactionSource, y0, this.$enabled, null, null, this.$onClick, 24, null), this.$contentPadding);
                            q q0 = this.$content;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            F f0 = ((s)o0).getCurrentCompositionLocalMap();
                            w w4 = androidx.compose.ui.n.materializeModifier(((s)o0), w3);
                            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
                            Updater.set-impl(((s)o1), w4, f1.getSetModifier());
                            q0.invoke(BoxScopeInstance.INSTANCE, ((s)o0), 6);
                            ((s)o0).endNode();
                        }
                    }, o0, 54), o0, 0x30);
                }
            }, ((s)o2), 54), ((s)o2), a1.$stable | 0x30);
            w1 = w2;
            w11 = w12;
            r1 = r2;
            o01 = o02;
            o3 = o4;
            kDButtonColors2 = kDButtonColors1;
            z1 = z2;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            r1 = r0;
            o01 = o00;
            w11 = w10;
            kDButtonColors2 = kDButtonColors1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z1, w11, kDButtonColors2, r1, o01, o3, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final r $border;
                final KDButtonColors $colors;
                final q $content;
                final O0 $contentPadding;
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
                    this.$colors = kDButtonColors0;
                    this.$border = r0;
                    this.$contentPadding = o00;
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
                    KDButtonKt.KDButton(this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$colors, this.$border, this.$contentPadding, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void KDIconButton(a a0, w w0, boolean z, KDButtonColors kDButtonColors0, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        KDButtonColors kDButtonColors2;
        boolean z2;
        w w1;
        w w2;
        int v4;
        o o4;
        boolean z3;
        int v3;
        KDButtonColors kDButtonColors1;
        boolean z1;
        int v2;
        A.checkNotNullParameter(a0, "onClick");
        A.checkNotNullParameter(p0, "content");
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0xA0C2D9AC);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o2).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            z1 = z;
        }
        else if((v & 0x380) == 0) {
            z1 = z;
            v2 |= (((s)o2).changed(z1) ? 0x100 : 0x80);
        }
        else {
            z1 = z;
        }
        if((v & 0x1C00) == 0) {
            if((v1 & 8) == 0) {
                kDButtonColors1 = kDButtonColors0;
                v3 = ((s)o2).changed(kDButtonColors1) ? 0x800 : 0x400;
            }
            else {
                kDButtonColors1 = kDButtonColors0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            kDButtonColors1 = kDButtonColors0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((0xE000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x70000 & v) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((0x5B6DB & v2) != 74898 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) != 0) {
                    z1 = true;
                }
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                    kDButtonColors1 = KDButtonDefaults.INSTANCE.buttonColors-zf8z9n0(0.0f, 0L, 0L, 0L, 0L, s0, 0x30000, 0x1F);
                }
                if((v1 & 16) == 0) {
                    z3 = z1;
                    o4 = o0;
                    v4 = v2;
                    w2 = w3;
                }
                else {
                    s0.startReplaceGroup(0xD9F0A773);
                    Object object0 = s0.rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    w2 = w3;
                    o4 = (o)object0;
                    z3 = z1;
                    v4 = v2;
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
                z3 = z1;
                o4 = o0;
                v4 = v2;
                w2 = w0;
            }
            s0.endDefaults();
            int v5 = v4 >> 6 & 0x7E;
            w w4 = ClickableKt.clickable-O2vRcR0$default(BackgroundKt.background-bw27NRU(SizeKt.defaultMinSize-VpY3zN4$default(w2, 40.0f, 0.0f, 2, null), ((b0)kDButtonColors1.containerColor$designsystem_release(z3, s0, v5).getValue()).unbox-impl(), B.k.getCircleShape()), o4, N1.ripple-H2RKhps$default(false, 0.0f, 0L, 6, null), z3, null, l.box-impl(l.Companion.getButton-o7Vup1c()), a0, 8, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w4);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p1);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)kDButtonColors1.contentColor$designsystem_release(z3, s0, v5).getValue()).unbox-impl())), p0, s0, a1.$stable | v4 >> 12 & 0x70);
            s0.endNode();
            kDButtonColors2 = kDButtonColors1;
            w1 = w2;
            z2 = z3;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            kDButtonColors2 = kDButtonColors1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, z2, kDButtonColors2, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final KDButtonColors $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;

                {
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z;
                    this.$colors = kDButtonColors0;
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
                    KDButtonKt.KDIconButton(this.$onClick, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void KDIconToggleButton(boolean z, U7.l l0, w w0, boolean z1, KDToggleButtonColors kDToggleButtonColors0, o o0, p p0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        KDToggleButtonColors kDToggleButtonColors2;
        boolean z3;
        w w1;
        w w2;
        boolean z4;
        KDToggleButtonColors kDToggleButtonColors3;
        o o4;
        int v4;
        int v3;
        KDToggleButtonColors kDToggleButtonColors1;
        boolean z2;
        int v2;
        A.checkNotNullParameter(l0, "onCheckedChange");
        A.checkNotNullParameter(p0, "content");
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(0x8F930547);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o2).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z2 = z1;
        }
        else if((v & 0x1C00) == 0) {
            z2 = z1;
            v2 |= (((s)o2).changed(z2) ? 0x800 : 0x400);
        }
        else {
            z2 = z1;
        }
        if((0xE000 & v) == 0) {
            if((v1 & 16) == 0) {
                kDToggleButtonColors1 = kDToggleButtonColors0;
                v3 = ((s)o2).changed(kDToggleButtonColors1) ? 0x4000 : 0x2000;
            }
            else {
                kDToggleButtonColors1 = kDToggleButtonColors0;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            kDToggleButtonColors1 = kDToggleButtonColors0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x70000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((0x380000 & v) == 0) {
            v2 |= (((s)o2).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x2DB6DB & v2) != 0x92492 || !((s)o2).getSkipping()) {
            s s0 = (s)o2;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                if((v1 & 8) != 0) {
                    z2 = true;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    kDToggleButtonColors1 = KDButtonDefaults.INSTANCE.toggleButtonColors-dPtIKUs(0.0f, 0L, 0L, 0L, 0L, 0L, 0L, s0, 0xC00000, 0x7F);
                }
                if((v1 & 0x20) == 0) {
                    v4 = v2;
                    o4 = o0;
                }
                else {
                    s0.startReplaceGroup(-1561597730);
                    Object object0 = s0.rememberedValue();
                    if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object0 = n.MutableInteractionSource();
                        s0.updateRememberedValue(object0);
                    }
                    s0.endReplaceGroup();
                    v4 = v2;
                    o4 = (o)object0;
                }
                kDToggleButtonColors3 = kDToggleButtonColors1;
                z4 = z2;
                w2 = w3;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                v4 = v2;
                o4 = o0;
                kDToggleButtonColors3 = kDToggleButtonColors1;
                z4 = z2;
                w2 = w0;
            }
            s0.endDefaults();
            int v5 = v4 >> 9 & 14 | v4 << 3 & 0x70 | v4 >> 6 & 0x380;
            w w4 = BackgroundKt.background-bw27NRU$default(SizeKt.defaultMinSize-VpY3zN4$default(w2, 40.0f, 0.0f, 2, null), ((b0)kDToggleButtonColors3.containerColor$designsystem_release(z4, z, s0, v5).getValue()).unbox-impl(), null, 2, null);
            int v6 = l.Companion.getCheckbox-o7Vup1c();
            w w5 = ToggleableKt.toggleable-O2vRcR0(w4, z, o4, N1.ripple-H2RKhps$default(false, 0.0f, 0L, 6, null), z4, l.box-impl(v6), l0);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w6 = androidx.compose.ui.n.materializeModifier(s0, w5);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p1);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(((b0)kDToggleButtonColors3.contentColor$designsystem_release(z4, z, s0, v5).getValue()).unbox-impl())), p0, s0, a1.$stable | v4 >> 15 & 0x70);
            s0.endNode();
            w1 = w2;
            z3 = z4;
            kDToggleButtonColors2 = kDToggleButtonColors3;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z3 = z2;
            kDToggleButtonColors2 = kDToggleButtonColors1;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, l0, w1, z3, kDToggleButtonColors2, o3, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $checked;
                final KDToggleButtonColors $colors;
                final p $content;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final U7.l $onCheckedChange;

                {
                    this.$checked = z;
                    this.$onCheckedChange = l0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = kDToggleButtonColors0;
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
                    KDButtonKt.KDIconToggleButton(this.$checked, this.$onCheckedChange, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

