package androidx.compose.material3;

import G.O;
import G.T;
import G.l;
import O.i;
import O.r;
import U7.a;
import U7.p;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import g0.q;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class Tooltip_androidKt {
    public static final void PlainTooltip-7QI4Sbk(R2 r20, w w0, long v, w1 w10, long v1, long v2, float f, float f1, p p0, o o0, int v3, int v4) {
        float f4;
        w1 w12;
        float f3;
        long v11;
        long v10;
        long v9;
        w w1;
        w w4;
        long v20;
        int v19;
        float f8;
        w1 w14;
        long v18;
        w w3;
        float f7;
        float f5;
        long v15;
        long v14;
        int v13;
        long v12;
        w w2;
        long v17;
        w1 w13;
        long v16;
        float f2;
        int v8;
        long v7;
        int v6;
        w1 w11;
        int v5;
        o o1 = ((s)o0).startRestartGroup(1407069716);
        if((0x80000000 & v4) == 0) {
            v5 = (v3 & 6) == 0 ? (((v3 & 8) == 0 ? ((s)o1).changed(r20) : ((s)o1).changedInstance(r20)) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 1) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 2) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 4) == 0) {
                w11 = w10;
                v6 = ((s)o1).changed(w11) ? 0x800 : 0x400;
            }
            else {
                w11 = w10;
                v6 = 0x400;
            }
            v5 |= v6;
        }
        else {
            w11 = w10;
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 8) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x4000 : 0x2000;
            }
            else {
                v7 = v1;
                v8 = 0x2000;
            }
            v5 |= v8;
        }
        else {
            v7 = v1;
        }
        if((v3 & 0x30000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x10000 : 0x20000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x180000;
            f2 = f;
        }
        else if((v3 & 0x180000) == 0) {
            f2 = f;
            v5 |= (((s)o1).changed(f2) ? 0x100000 : 0x80000);
        }
        else {
            f2 = f;
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 2) == 0) {
                    v16 = v;
                }
                else {
                    v16 = q.Companion.getUnspecified-MYxV2XQ();
                    v5 &= -897;
                }
                if((v4 & 4) == 0) {
                    w13 = w11;
                }
                else {
                    w13 = Q2.INSTANCE.getPlainTooltipContainerShape(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 8) != 0) {
                    v7 = Q2.INSTANCE.getPlainTooltipContentColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 16) == 0) {
                    v17 = v2;
                }
                else {
                    v17 = Q2.INSTANCE.getPlainTooltipContainerColor(((s)o1), 6);
                    v5 &= 0xFFF8FFFF;
                }
                float f6 = (v4 & 0x20) == 0 ? f2 : 0.0f;
                if((v4 & 0x40) == 0) {
                    v13 = v5;
                    w11 = w13;
                    f2 = f6;
                    v12 = v17;
                    f5 = f1;
                }
                else {
                    v13 = v5;
                    f2 = f6;
                    f5 = 0.0f;
                    v12 = v17;
                    w11 = w13;
                }
                v14 = v7;
                v15 = v16;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 2) != 0) {
                    v5 &= -897;
                }
                if((v4 & 4) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFF8FFFF;
                }
                w2 = w0;
                v12 = v2;
                v13 = v5;
                v14 = v7;
                v15 = v;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            ((s)o1).startReplaceGroup(0xEC19D8D1);
            if(v15 == 0x7FC000007FC00000L) {
                f7 = f5;
                w3 = w2;
                w14 = w11;
                f8 = f2;
                v18 = v12;
                v20 = v14;
                w4 = w3;
            }
            else {
                e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
                Configuration configuration0 = (Configuration)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
                t t0 = w.Companion;
                boolean z = ((s)o1).changed(e0);
                boolean z1 = ((s)o1).changedInstance(configuration0);
                f7 = f5;
                if((v13 & 0x70000 ^ 0x30000) > 0x20000) {
                    w3 = w2;
                    v18 = v12;
                    if(((s)o1).changed(v18)) {
                        w14 = w11;
                        f8 = f2;
                        v19 = 1;
                    }
                    else {
                        f8 = f2;
                        goto label_146;
                    }
                }
                else {
                    w3 = w2;
                    v18 = v12;
                    f8 = f2;
                label_146:
                    w14 = w11;
                    v19 = (v13 & 0x30000) == 0x20000 ? 1 : 0;
                }
                v20 = v14;
                int v21 = ((v13 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(v15)) && (v13 & 0x180) != 0x100 ? 0 : 1;
                Object object0 = ((s)o1).rememberedValue();
                if((z | z1 | v19 | v21) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new p(e0, configuration0, v18, v15) {
                        final long $caretSize;
                        final Configuration $configuration;
                        final long $containerColor;
                        final e $density;

                        {
                            this.$density = e0;
                            this.$configuration = configuration0;
                            this.$containerColor = v;
                            this.$caretSize = v1;
                            super(2);
                        }

                        public final j invoke(CacheDrawScope cacheDrawScope0, N n0) {
                            return Tooltip_androidKt.access$drawCaretWithPath-JKu-mZY(cacheDrawScope0, CaretType.Plain, this.$density, this.$configuration, this.$containerColor, this.$caretSize, n0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((CacheDrawScope)object0), ((N)object1));
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                w4 = ((TooltipScopeImpl)r20).drawCaret(t0, ((p)object0)).then(w3);
            }
            ((s)o1).endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(w4, w14, v18, 0L, f8, f7, null, b.rememberComposableLambda(0x553DDA6F, true, new p(v20, p0) {
                final p $content;
                final long $contentColor;

                {
                    this.$contentColor = v;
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
                    w w0 = PaddingKt.padding(SizeKt.sizeIn-qDBjuR0$default(w.Companion, TooltipKt.getTooltipMinWidth(), TooltipKt.getTooltipMinHeight(), TooltipKt.getPlainTooltipMaxWidth(), 0.0f, 8, null), TooltipKt.getPlainTooltipContentPadding());
                    long v1 = this.$contentColor;
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(o0, 0);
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    k0 k00 = a3.getValue(O.INSTANCE.getSupportingTextFont(), ((s)o0), 6);
                    CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(v1)), TextKt.getLocalTextStyle().provides(k00)}, p0, ((s)o0), a1.$stable);
                    ((s)o0).endNode();
                }
            }, ((s)o1), 54), ((s)o1), v13 >> 6 & 0x70 | 0xC00000 | v13 >> 9 & 0x380 | 0xE000 & v13 >> 6 | v13 >> 6 & 0x70000, 72);
            f3 = f7;
            f4 = f8;
            w1 = w3;
            w12 = w14;
            v10 = v20;
            v11 = v18;
            v9 = v15;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v9 = v;
            v10 = v7;
            v11 = v2;
            f3 = f1;
            w12 = w11;
            f4 = f2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(r20, w1, v9, w12, v10, v11, f4, f3, p0, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $caretSize;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final w $modifier;
                final float $shadowElevation;
                final w1 $shape;
                final R2 $this_PlainTooltip;
                final float $tonalElevation;

                {
                    this.$this_PlainTooltip = r20;
                    this.$modifier = w0;
                    this.$caretSize = v;
                    this.$shape = w10;
                    this.$contentColor = v1;
                    this.$containerColor = v2;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$content = p0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    Tooltip_androidKt.PlainTooltip-7QI4Sbk(this.$this_PlainTooltip, this.$modifier, this.$caretSize, this.$shape, this.$contentColor, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void RichTooltip-yDvdmqw(R2 r20, w w0, p p0, p p1, long v, w1 w10, K1 k10, float f, float f1, p p2, o o0, int v1, int v2) {
        float f3;
        long v6;
        p p4;
        float f2;
        K1 k11;
        w1 w11;
        p p3;
        w w1;
        w w3;
        p p7;
        w1 w13;
        float f7;
        float f5;
        int v7;
        float f4;
        K1 k12;
        w1 w12;
        p p6;
        p p5;
        int v5;
        long v4;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x6F4F19C9);
        if((0x80000000 & v2) == 0) {
            v3 = (v1 & 6) == 0 ? (((v1 & 8) == 0 ? ((s)o1).changed(r20) : ((s)o1).changedInstance(r20)) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 1) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v2 & 2) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 4) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 8) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x4000 : 0x2000;
            }
            else {
                v4 = v;
                v5 = 0x2000;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((0x30000 & v1) == 0) {
            v3 |= ((v2 & 16) != 0 || !((s)o1).changed(w10) ? 0x10000 : 0x20000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= ((v2 & 0x20) != 0 || !((s)o1).changed(k10) ? 0x80000 : 0x100000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0x6000000;
        }
        else if((v1 & 0x6000000) == 0) {
            v3 |= (((s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v3 |= (((s)o1).changedInstance(p2) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                p6 = null;
                p5 = (v2 & 2) == 0 ? p0 : null;
                if((v2 & 4) == 0) {
                    p6 = p1;
                }
                if((v2 & 8) != 0) {
                    v4 = q.Companion.getUnspecified-MYxV2XQ();
                    v3 &= 0xFFFF1FFF;
                }
                if((v2 & 16) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = Q2.INSTANCE.getRichTooltipContainerShape(((s)o1), 6);
                    v3 &= 0xFFF8FFFF;
                }
                if((v2 & 0x20) == 0) {
                    k12 = k10;
                }
                else {
                    k12 = Q2.INSTANCE.richTooltipColors(((s)o1), 6);
                    v3 &= 0xFFC7FFFF;
                }
                f4 = (v2 & 0x40) == 0 ? f : l.INSTANCE.getLevel0-D9Ej5fM();
                if((v2 & 0x80) == 0) {
                    w1 = w2;
                    v7 = v3;
                    f5 = f1;
                }
                else {
                    v7 = v3;
                    f5 = T.INSTANCE.getContainerElevation-D9Ej5fM();
                    w1 = w2;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFF8FFFF;
                }
                if((v2 & 0x20) != 0) {
                    v3 &= 0xFFC7FFFF;
                }
                w1 = w0;
                p5 = p0;
                p6 = p1;
                w12 = w10;
                k12 = k10;
                f4 = f;
                v7 = v3;
                f5 = f1;
            }
            ((s)o1).endDefaults();
            float f6 = g0.j.constructor-impl(((g0.j)((s)o1).consume(SurfaceKt.getLocalAbsoluteTonalElevation())).unbox-impl() + f4);
            long v8 = I.applyTonalElevation-RFCenO8(W0.INSTANCE.getColorScheme(((s)o1), 6), k12.getContainerColor-0d7_KjU(), f6, ((s)o1), 0);
            ((s)o1).startReplaceGroup(0x57C853B7);
            if(Long.compare(v4, 0x7FC000007FC00000L) == 0) {
                p7 = p5;
                w13 = w12;
                f7 = f4;
                w3 = w1;
            }
            else {
                e e0 = (e)((s)o1).consume(CompositionLocalsKt.getLocalDensity());
                Configuration configuration0 = (Configuration)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
                f7 = f4;
                t t0 = w.Companion;
                boolean z = ((s)o1).changed(e0);
                boolean z1 = ((s)o1).changedInstance(configuration0);
                boolean z2 = ((s)o1).changed(v8);
                w13 = w12;
                p7 = p5;
                int v9 = ((v7 & 0xE000 ^ 0x6000) <= 0x4000 || !((s)o1).changed(v4)) && (v7 & 0x6000) != 0x4000 ? 0 : 1;
                Object object0 = ((s)o1).rememberedValue();
                if((z | z1 | z2 | v9) != 0 || object0 == o.Companion.getEmpty()) {
                    object0 = new p(e0, configuration0, v8, v4) {
                        final long $caretSize;
                        final Configuration $configuration;
                        final e $density;
                        final long $elevatedColor;

                        {
                            this.$density = e0;
                            this.$configuration = configuration0;
                            this.$elevatedColor = v;
                            this.$caretSize = v1;
                            super(2);
                        }

                        public final j invoke(CacheDrawScope cacheDrawScope0, N n0) {
                            return Tooltip_androidKt.access$drawCaretWithPath-JKu-mZY(cacheDrawScope0, CaretType.Rich, this.$density, this.$configuration, this.$elevatedColor, this.$caretSize, n0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((CacheDrawScope)object0), ((N)object1));
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                w3 = ((TooltipScopeImpl)r20).drawCaret(t0, ((p)object0)).then(w1);
            }
            ((s)o1).endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(SizeKt.sizeIn-qDBjuR0$default(w3, TooltipKt.getTooltipMinWidth(), TooltipKt.getTooltipMinHeight(), TooltipKt.getRichTooltipMaxWidth(), 0.0f, 8, null), w13, k12.getContainerColor-0d7_KjU(), 0L, f7, f5, null, b.rememberComposableLambda(317290958, true, new p(p7, p6, k12, p2) {
                final p $action;
                final K1 $colors;
                final p $text;
                final p $title;

                {
                    this.$title = p0;
                    this.$action = p1;
                    this.$colors = k10;
                    this.$text = p2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    k0 k03;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    k0 k00 = a3.getValue(T.INSTANCE.getActionLabelTextFont(), o0, 6);
                    k0 k01 = a3.getValue(T.INSTANCE.getSubheadFont(), o0, 6);
                    k0 k02 = a3.getValue(T.INSTANCE.getSupportingTextFont(), o0, 6);
                    t t0 = w.Companion;
                    w w0 = PaddingKt.padding-VpY3zN4$default(t0, TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                    p p0 = this.$title;
                    p p1 = this.$action;
                    K1 k10 = this.$colors;
                    p p2 = this.$text;
                    d d0 = g.Companion;
                    n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(s0, w0);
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
                    p p3 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting()) {
                        k03 = k00;
                        z.w(v1, s0, v1, p3);
                    }
                    else {
                        k03 = k00;
                        if(!A.areEqual(s0.rememberedValue(), v1)) {
                            z.w(v1, s0, v1, p3);
                        }
                    }
                    B.e.B(f1, s0, w1, s0, 955016030);
                    if(p0 != null) {
                        w w2 = AlignmentLineKt.paddingFromBaseline-VpY3zN4$default(t0, TooltipKt.getHeightToSubheadFirstLine(), 0.0f, 2, null);
                        n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                        F f2 = s0.getCurrentCompositionLocalMap();
                        w w3 = n.materializeModifier(s0, w2);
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
                        p p4 = z.e(f1, s0, n01, s0, f2);
                        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                            z.w(v2, s0, v2, p4);
                        }
                        Updater.set-impl(s0, w3, f1.getSetModifier());
                        CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(k10.getTitleContentColor-0d7_KjU())), TextKt.getLocalTextStyle().provides(k01)}, p0, s0, a1.$stable);
                        s0.endNode();
                    }
                    s0.endReplaceGroup();
                    w w4 = TooltipKt.textVerticalPadding(t0, p0 != null, p1 != null);
                    n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                    int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f3 = s0.getCurrentCompositionLocalMap();
                    w w5 = n.materializeModifier(s0, w4);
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
                    p p5 = z.e(f1, s0, n02, s0, f3);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                        z.w(v3, s0, v3, p5);
                    }
                    Updater.set-impl(s0, w5, f1.getSetModifier());
                    CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(k10.getContentColor-0d7_KjU())), TextKt.getLocalTextStyle().provides(k02)}, p2, s0, a1.$stable);
                    s0.endNode();
                    s0.startReplaceGroup(0x38ECBF82);
                    if(p1 != null) {
                        w w6 = PaddingKt.padding-qDBjuR0$default(SizeKt.requiredHeightIn-VpY3zN4$default(t0, TooltipKt.getActionLabelMinHeight(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TooltipKt.getActionLabelBottomPadding(), 7, null);
                        n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                        int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                        F f4 = s0.getCurrentCompositionLocalMap();
                        w w7 = n.materializeModifier(s0, w6);
                        a a3 = f1.getConstructor();
                        if(s0.getApplier() == null) {
                            k.invalidApplier();
                        }
                        s0.startReusableNode();
                        if(s0.getInserting()) {
                            s0.createNode(a3);
                        }
                        else {
                            s0.useNode();
                        }
                        p p6 = z.e(f1, s0, n03, s0, f4);
                        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                            z.w(v4, s0, v4, p6);
                        }
                        Updater.set-impl(s0, w7, f1.getSetModifier());
                        CompositionLocalKt.CompositionLocalProvider(new a1[]{Z.getLocalContentColor().provides(b0.box-impl(k10.getActionContentColor-0d7_KjU())), TextKt.getLocalTextStyle().provides(k03)}, p1, s0, 8);
                        s0.endNode();
                    }
                    boolean z = !z.B(s0);
                }
            }, ((s)o1), 54), ((s)o1), v7 >> 12 & 0x70 | 0xC00000 | 0xE000 & v7 >> 9 | v7 >> 9 & 0x70000, 72);
            f3 = f5;
            p3 = p7;
            v6 = v4;
            f2 = f7;
            w11 = w13;
            k11 = k12;
            p4 = p6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p3 = p0;
            w11 = w10;
            k11 = k10;
            f2 = f;
            p4 = p1;
            v6 = v4;
            f3 = f1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(r20, w1, p3, p4, v6, w11, k11, f2, f3, p2, v1, v2) {
                final int $$changed;
                final int $$default;
                final p $action;
                final long $caretSize;
                final K1 $colors;
                final w $modifier;
                final float $shadowElevation;
                final w1 $shape;
                final p $text;
                final R2 $this_RichTooltip;
                final p $title;
                final float $tonalElevation;

                {
                    this.$this_RichTooltip = r20;
                    this.$modifier = w0;
                    this.$title = p0;
                    this.$action = p1;
                    this.$caretSize = v;
                    this.$shape = w10;
                    this.$colors = k10;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$text = p2;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    Tooltip_androidKt.RichTooltip-yDvdmqw(this.$this_RichTooltip, this.$modifier, this.$title, this.$action, this.$caretSize, this.$shape, this.$colors, this.$tonalElevation, this.$shadowElevation, this.$text, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final j access$drawCaretWithPath-JKu-mZY(CacheDrawScope cacheDrawScope0, CaretType caretType0, e e0, Configuration configuration0, long v, long v1, N n0) {
        long v6;
        U0 u00 = B.Path();
        if(n0 != null) {
            int v2 = e0.roundToPx-0680j_4(q.getHeight-D9Ej5fM(v1));
            int v3 = e0.roundToPx-0680j_4(q.getWidth-D9Ej5fM(v1));
            int v4 = e0.roundToPx-0680j_4(((float)configuration0.screenWidthDp));
            int v5 = e0.roundToPx-0680j_4(TooltipKt.getSpacingBetweenTooltipAndAnchor());
            O.l l0 = androidx.compose.ui.layout.O.boundsInWindow(n0);
            float f = l0.getLeft();
            float f1 = l0.getRight();
            float f2 = (f1 + f) / 2.0f;
            float f3 = f1 - f;
            float f4 = r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc());
            float f5 = r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc());
            boolean z = l0.getTop() - f5 - ((float)v5) < 0.0f;
            if(z) {
                f5 = 0.0f;
            }
            if(caretType0 != CaretType.Plain) {
                long v7 = O.j.Offset(f2 - f, f5);
                if(f + f4 > ((float)v4)) {
                    float f6 = f1 - f4;
                    v7 = O.j.Offset(f2 - f6, f5);
                    if(f6 >= 0.0f) {
                        v6 = v7;
                    }
                    else if(f - f4 / 2.0f + f3 / 2.0f <= 0.0f) {
                        v6 = O.j.Offset(f2, f5);
                    }
                    else if(f1 + f4 / 2.0f - f3 / 2.0f >= ((float)v4)) {
                        v6 = O.j.Offset(f4 - (((float)v4) - f2), f5);
                    }
                    else {
                        v6 = O.j.Offset(f4 / 2.0f, f5);
                    }
                }
                else {
                    v6 = v7;
                }
            }
            else if(f4 / 2.0f + f2 > ((float)v4)) {
                v6 = O.j.Offset(f4 - (((float)v4) - f2), f5);
            }
            else {
                v6 = O.j.Offset(f2 - Math.max(f - (r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc()) / 2.0f - f3 / 2.0f), 0.0f), f5);
            }
            if(z) {
                ((androidx.compose.ui.graphics.r)u00).moveTo(i.getX-impl(v6), i.getY-impl(v6));
                ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6) + ((float)(v3 / 2)), i.getY-impl(v6));
                ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6), i.getY-impl(v6) - ((float)v2));
                ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6) - ((float)(v3 / 2)), i.getY-impl(v6));
                ((androidx.compose.ui.graphics.r)u00).close();
                return cacheDrawScope0.onDrawWithContent(new Tooltip_androidKt.drawCaretWithPath.4(n0, u00, v));
            }
            ((androidx.compose.ui.graphics.r)u00).moveTo(i.getX-impl(v6), i.getY-impl(v6));
            ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6) + ((float)(v3 / 2)), i.getY-impl(v6));
            ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6), i.getY-impl(v6) + ((float)v2));
            ((androidx.compose.ui.graphics.r)u00).lineTo(i.getX-impl(v6) - ((float)(v3 / 2)), i.getY-impl(v6));
            ((androidx.compose.ui.graphics.r)u00).close();
        }
        return cacheDrawScope0.onDrawWithContent(new Tooltip_androidKt.drawCaretWithPath.4(n0, u00, v));
    }
}

