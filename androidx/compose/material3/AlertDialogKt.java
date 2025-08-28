package androidx.compose.material3;

import B.e;
import G.h;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.P;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.i;
import com.google.common.base.z;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class AlertDialogKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final O0 e;
    public static final O0 f;
    public static final O0 g;
    public static final O0 h;

    static {
        AlertDialogKt.a = 280.0f;
        AlertDialogKt.b = 560.0f;
        AlertDialogKt.c = 8.0f;
        AlertDialogKt.d = 12.0f;
        AlertDialogKt.e = PaddingKt.PaddingValues-0680j_4(24.0f);
        AlertDialogKt.f = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, 16.0f, 7, null);
        AlertDialogKt.g = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, 16.0f, 7, null);
        AlertDialogKt.h = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, 24.0f, 7, null);
    }

    @f
    public static final void AlertDialog(a a0, w w0, i i0, p p0, o o0, int v, int v1) {
        w w1;
        i i1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x1362E9D9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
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
            i1 = i0;
        }
        else if((v & 0x180) == 0) {
            i1 = i0;
            v2 |= (((s)o1).changed(i1) ? 0x100 : 0x80);
        }
        else {
            i1 = i0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            i i2 = (v1 & 4) == 0 ? i1 : new i(false, false, false, 7, null);
            AlertDialogKt.BasicAlertDialog(a0, w2, i2, p0, o1, v2 & 0x1FFE, 0);
            w1 = w2;
            i1 = i2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, i1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final w $modifier;
                final a $onDismissRequest;
                final i $properties;

                {
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$properties = i0;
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
                    AlertDialogKt.AlertDialog(this.$onDismissRequest, this.$modifier, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void AlertDialogContent-4hvqGtA(p p0, w w0, p p1, p p2, p p3, w1 w10, long v, float f, long v1, long v2, long v3, long v4, o o0, int v5, int v6, int v7) {
        w w1;
        int v11;
        int v10;
        int v8;
        o o1 = ((s)o0).startRestartGroup(0x5AC0A9B7);
        if((v7 & 1) == 0) {
            v8 = (v5 & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v5 : v5;
        }
        else {
            v8 = v5 | 6;
        }
        int v9 = 0x20;
        if((v7 & 2) != 0) {
            v8 |= 0x30;
        }
        else if((v5 & 0x30) == 0) {
            v8 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v7 & 4) != 0) {
            v8 |= 0x180;
        }
        else if((v5 & 0x180) == 0) {
            v8 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v7 & 8) != 0) {
            v8 |= 0xC00;
        }
        else if((v5 & 0xC00) == 0) {
            v8 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        if((v7 & 16) != 0) {
            v8 |= 0x6000;
        }
        else if((v5 & 0x6000) == 0) {
            v8 |= (((s)o1).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        if((v7 & 0x20) != 0) {
            v8 |= 0x30000;
        }
        else if((v5 & 0x30000) == 0) {
            v8 |= (((s)o1).changed(w10) ? 0x20000 : 0x10000);
        }
        if((v7 & 0x40) == 0) {
            v10 = (v5 & 0x180000) == 0 ? v8 | (((s)o1).changed(v) ? 0x100000 : 0x80000) : v8;
        }
        else {
            v10 = v8 | 0x180000;
        }
        if((v7 & 0x80) != 0) {
            v10 |= 0xC00000;
        }
        else if((v5 & 0xC00000) == 0) {
            v10 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((v7 & 0x100) != 0) {
            v10 |= 0x6000000;
        }
        else if((v5 & 0x6000000) == 0) {
            v10 |= (((s)o1).changed(v1) ? 0x4000000 : 0x2000000);
        }
        if((v7 & 0x200) != 0) {
            v10 |= 0x30000000;
        }
        else if((v5 & 0x30000000) == 0) {
            v10 |= (((s)o1).changed(v2) ? 0x20000000 : 0x10000000);
        }
        if((v7 & 0x400) == 0) {
            v11 = (v6 & 6) == 0 ? v6 | (((s)o1).changed(v3) ? 4 : 2) : v6;
        }
        else {
            v11 = v6 | 6;
        }
        if((v7 & 0x800) != 0) {
            v11 |= 0x30;
        }
        else if((v6 & 0x30) == 0) {
            if(!((s)o1).changed(v4)) {
                v9 = 16;
            }
            v11 |= v9;
        }
        if((306783379 & v10) != 306783378 || (v11 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v7 & 2) == 0 ? w0 : w.Companion;
            SurfaceKt.Surface-T9BRK9s(w2, w10, v, 0L, f, 0.0f, null, b.rememberComposableLambda(-2126308228, true, new p(p1, p2, p3, v2, v3, v4, v1, p0) {
                final long $buttonContentColor;
                final p $buttons;
                final p $icon;
                final long $iconContentColor;
                final p $text;
                final long $textContentColor;
                final p $title;
                final long $titleContentColor;

                {
                    this.$icon = p0;
                    this.$title = p1;
                    this.$text = p2;
                    this.$iconContentColor = v;
                    this.$titleContentColor = v1;
                    this.$textContentColor = v2;
                    this.$buttonContentColor = v3;
                    this.$buttons = p3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    p p5;
                    androidx.compose.ui.node.f f2;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    t t0 = w.Companion;
                    w w0 = PaddingKt.padding(t0, AlertDialogKt.access$getDialogPadding$p());
                    p p0 = this.$icon;
                    p p1 = this.$title;
                    p p2 = this.$text;
                    long v1 = this.$iconContentColor;
                    long v2 = this.$titleContentColor;
                    d d0 = g.Companion;
                    p p3 = this.$buttons;
                    long v3 = this.$textContentColor;
                    n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), o0, 0);
                    int v4 = k.getCurrentCompositeKeyHash(o0, 0);
                    s s0 = (s)o0;
                    androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(s0, w0);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    long v5 = this.$buttonContentColor;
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
                    p p4 = z.e(f1, s0, n00, s0, f0);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p4);
                    }
                    Updater.set-impl(s0, w1, f1.getSetModifier());
                    H h0 = H.INSTANCE;
                    s0.startReplaceGroup(0x8D4344E5);
                    if(p0 != null) {
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(v1)), b.rememberComposableLambda(0x37B5BEE5, true, new p(p0) {
                            final p $icon;
                            final G $this_Column;

                            {
                                this.$this_Column = g0;
                                this.$icon = p0;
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
                                w w0 = PaddingKt.padding(w.Companion, AlertDialogKt.access$getIconPadding$p());
                                w w1 = this.$this_Column.align(w0, g.Companion.getCenterHorizontally());
                                p p0 = this.$icon;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                w w2 = n.materializeModifier(((s)o0), w1);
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
                                o o1 = Updater.constructor-impl(((s)o0));
                                p p1 = z.e(f1, o1, n00, o1, f0);
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w2, 0));
                            }
                        }, s0, 54), s0, a1.$stable | 0x30);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0x8D436B39);
                    if(p1 == null) {
                        f2 = f1;
                        p5 = p3;
                    }
                    else {
                        p5 = p3;
                        f2 = f1;
                        ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v2, a3.getValue(h.INSTANCE.getHeadlineFont(), s0, 6), b.rememberComposableLambda(0x19E52984, true, new p(p0, p1) {
                            final p $icon;
                            final G $this_Column;
                            final p $title;

                            {
                                this.$this_Column = g0;
                                this.$icon = p0;
                                this.$title = p1;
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
                                w w0 = PaddingKt.padding(w.Companion, AlertDialogKt.access$getTitlePadding$p());
                                w w1 = this.$this_Column.align(w0, (this.$icon == null ? g.Companion.getStart() : g.Companion.getCenterHorizontally()));
                                p p0 = this.$title;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                w w2 = n.materializeModifier(((s)o0), w1);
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
                                o o1 = Updater.constructor-impl(((s)o0));
                                p p1 = z.e(f1, o1, n00, o1, f0);
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w2, 0));
                            }
                        }, s0, 54), s0, 0x180);
                    }
                    s0.endReplaceGroup();
                    s0.startReplaceGroup(0x8D43CD11);
                    if(p2 != null) {
                        ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v3, a3.getValue(h.INSTANCE.getSupportingTextFont(), s0, 6), b.rememberComposableLambda(0xD0812105, true, new p(p2) {
                            final p $text;
                            final G $this_Column;

                            {
                                this.$this_Column = g0;
                                this.$text = p0;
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
                                w w0 = PaddingKt.padding(this.$this_Column.weight(w.Companion, 1.0f, false), AlertDialogKt.access$getTextPadding$p());
                                w w1 = this.$this_Column.align(w0, g.Companion.getStart());
                                p p0 = this.$text;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                                w w2 = n.materializeModifier(((s)o0), w1);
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
                                o o1 = Updater.constructor-impl(((s)o0));
                                p p1 = z.e(f1, o1, n00, o1, f0);
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w2, 0));
                            }
                        }, s0, 54), s0, 0x180);
                    }
                    s0.endReplaceGroup();
                    w w2 = h0.align(t0, d0.getEnd());
                    n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                    int v6 = k.getCurrentCompositeKeyHash(s0, 0);
                    androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                    w w3 = n.materializeModifier(s0, w2);
                    a a1 = f2.getConstructor();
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
                    p p6 = z.e(f2, s0, n01, s0, f3);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                        z.w(v6, s0, v6, p6);
                    }
                    Updater.set-impl(s0, w3, f2.getSetModifier());
                    ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v5, a3.getValue(h.INSTANCE.getActionLabelTextFont(), s0, 6), p5, s0, 0);
                    boolean z = !j0.B(s0);
                }
            }, o1, 54), o1, v10 >> 3 & 14 | 0xC00000 | v10 >> 12 & 0x70 | v10 >> 12 & 0x380 | v10 >> 9 & 0xE000, 104);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p1, p2, p3, w10, v, f, v1, v2, v3, v4, v5, v6, v7) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final long $buttonContentColor;
                final p $buttons;
                final long $containerColor;
                final p $icon;
                final long $iconContentColor;
                final w $modifier;
                final w1 $shape;
                final p $text;
                final long $textContentColor;
                final p $title;
                final long $titleContentColor;
                final float $tonalElevation;

                {
                    this.$buttons = p0;
                    this.$modifier = w0;
                    this.$icon = p1;
                    this.$title = p2;
                    this.$text = p3;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$tonalElevation = f;
                    this.$buttonContentColor = v1;
                    this.$iconContentColor = v2;
                    this.$titleContentColor = v3;
                    this.$textContentColor = v4;
                    this.$$changed = v5;
                    this.$$changed1 = v6;
                    this.$$default = v7;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AlertDialogKt.AlertDialogContent-4hvqGtA(this.$buttons, this.$modifier, this.$icon, this.$title, this.$text, this.$shape, this.$containerColor, this.$tonalElevation, this.$buttonContentColor, this.$iconContentColor, this.$titleContentColor, this.$textContentColor, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void AlertDialogFlowRow-ixp7dh8(float f, float f1, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x22FA2EE9);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(f) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(f1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        int v2 = 1;
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 0x70) != 0x20) {
                v2 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v1 & 14) == 4 ? 1 : 0) | v2) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AlertDialogKt.AlertDialogFlowRow.1.1(f, f1);
                ((s)o1).updateRememberedValue(object0);
            }
            int v3 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f2 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), w.Companion);
            androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
            a a0 = f3.getConstructor();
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
            p p1 = z.e(f3, o2, ((n0)object0), o2, f2);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p1);
            }
            Updater.set-impl(((s)o2), w0, f3.getSetModifier());
            p0.invoke(((s)o1), ((int)(((v1 >> 6 & 14) << 6 & 0x380 | 6) >> 6 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(f, f1, p0, v) {
                final int $$changed;
                final p $content;
                final float $crossAxisSpacing;
                final float $mainAxisSpacing;

                {
                    this.$mainAxisSpacing = f;
                    this.$crossAxisSpacing = f1;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AlertDialogKt.AlertDialogFlowRow-ixp7dh8(this.$mainAxisSpacing, this.$crossAxisSpacing, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void AlertDialogImpl-wrnwzgE(a a0, p p0, w w0, p p1, p p2, p p3, p p4, w1 w10, long v, long v1, long v2, long v3, float f, i i0, o o0, int v4, int v5) {
        int v10;
        o o1 = ((s)o0).startRestartGroup(0xC92C90A4);
        int v6 = 2;
        int v7 = (v4 & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v4 : v4;
        int v8 = 16;
        if((v4 & 0x30) == 0) {
            v7 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v4 & 0x180) == 0) {
            v7 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        int v9 = 0x800;
        if((v4 & 0xC00) == 0) {
            v7 |= (((s)o1).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v4 & 0x6000) == 0) {
            v7 |= (((s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v4) == 0) {
            v7 |= (((s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v4) == 0) {
            v7 |= (((s)o1).changedInstance(p4) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v4) == 0) {
            v7 |= (((s)o1).changed(w10) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v4) == 0) {
            v7 |= (((s)o1).changed(v) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v4) == 0) {
            v7 |= (((s)o1).changed(v1) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 6) == 0) {
            if(((s)o1).changed(v2)) {
                v6 = 4;
            }
            v10 = v6 | v5;
        }
        else {
            v10 = v5;
        }
        if((v5 & 0x30) == 0) {
            if(((s)o1).changed(v3)) {
                v8 = 0x20;
            }
            v10 |= v8;
        }
        if((v5 & 0x180) == 0) {
            v10 |= (((s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v5 & 0xC00) == 0) {
            if(!((s)o1).changed(i0)) {
                v9 = 0x400;
            }
            v10 |= v9;
        }
        if((306783379 & v7) != 306783378 || (v10 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            AlertDialogKt.BasicAlertDialog(a0, w0, i0, b.rememberComposableLambda(0x918FE6DE, true, new p(p2, p3, p4, w10, v, f, v1, v2, v3, p1, p0) {
                final p $confirmButton;
                final long $containerColor;
                final p $dismissButton;
                final p $icon;
                final long $iconContentColor;
                final w1 $shape;
                final p $text;
                final long $textContentColor;
                final p $title;
                final long $titleContentColor;
                final float $tonalElevation;

                {
                    this.$icon = p0;
                    this.$title = p1;
                    this.$text = p2;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$tonalElevation = f;
                    this.$iconContentColor = v1;
                    this.$titleContentColor = v2;
                    this.$textContentColor = v3;
                    this.$dismissButton = p3;
                    this.$confirmButton = p4;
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
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0x455A457C, true, new p(this.$confirmButton) {
                        final p $confirmButton;
                        final p $dismissButton;

                        {
                            this.$dismissButton = p0;
                            this.$confirmButton = p1;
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
                            AlertDialogKt.AlertDialogFlowRow-ixp7dh8(AlertDialogKt.access$getButtonsMainAxisSpacing$p(), AlertDialogKt.access$getButtonsCrossAxisSpacing$p(), b.rememberComposableLambda(0x707B6565, true, new p(this.$confirmButton) {
                                final p $confirmButton;
                                final p $dismissButton;

                                {
                                    this.$dismissButton = p0;
                                    this.$confirmButton = p1;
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
                                    p p0 = this.$dismissButton;
                                    ((s)o0).startReplaceGroup(1497073862);
                                    if(p0 != null) {
                                        p0.invoke(((s)o0), 0);
                                    }
                                    ((s)o0).endReplaceGroup();
                                    this.$confirmButton.invoke(((s)o0), 0);
                                }
                            }, o0, 54), o0, 438);
                        }
                    }, o0, 54);
                    long v1 = I.getValue(h.INSTANCE.getActionLabelTextColor(), o0, 6);
                    AlertDialogKt.AlertDialogContent-4hvqGtA(a0, null, this.$icon, this.$title, this.$text, this.$shape, this.$containerColor, this.$tonalElevation, v1, this.$iconContentColor, this.$titleContentColor, this.$textContentColor, o0, 6, 0, 2);
                }
            }, o1, 54), o1, v7 & 14 | 0xC00 | v7 >> 3 & 0x70 | v10 >> 3 & 0x380, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, p0, w0, p1, p2, p3, p4, w10, v, v1, v2, v3, f, i0, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final p $confirmButton;
                final long $containerColor;
                final p $dismissButton;
                final p $icon;
                final long $iconContentColor;
                final w $modifier;
                final a $onDismissRequest;
                final i $properties;
                final w1 $shape;
                final p $text;
                final long $textContentColor;
                final p $title;
                final long $titleContentColor;
                final float $tonalElevation;

                {
                    this.$onDismissRequest = a0;
                    this.$confirmButton = p0;
                    this.$modifier = w0;
                    this.$dismissButton = p1;
                    this.$icon = p2;
                    this.$title = p3;
                    this.$text = p4;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$iconContentColor = v1;
                    this.$titleContentColor = v2;
                    this.$textContentColor = v3;
                    this.$tonalElevation = f;
                    this.$properties = i0;
                    this.$$changed = v4;
                    this.$$changed1 = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AlertDialogKt.AlertDialogImpl-wrnwzgE(this.$onDismissRequest, this.$confirmButton, this.$modifier, this.$dismissButton, this.$icon, this.$title, this.$text, this.$shape, this.$containerColor, this.$iconContentColor, this.$titleContentColor, this.$textContentColor, this.$tonalElevation, this.$properties, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1));
                }
            });
        }
    }

    public static final void BasicAlertDialog(a a0, w w0, i i0, p p0, o o0, int v, int v1) {
        w w1;
        i i1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-1922902937);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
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
            i1 = i0;
        }
        else if((v & 0x180) == 0) {
            i1 = i0;
            v2 |= (((s)o1).changed(i1) ? 0x100 : 0x80);
        }
        else {
            i1 = i0;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 2) == 0 ? w0 : w.Companion;
            i i2 = (v1 & 4) == 0 ? i1 : new i(false, false, false, 7, null);
            AndroidDialog_androidKt.Dialog(a0, i2, b.rememberComposableLambda(905289008, true, new p(w2, p0) {
                final p $content;
                final w $modifier;

                {
                    this.$modifier = w0;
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
                    String s = P.getString-2EP1pXo(G1.m3c_dialog, o0, 0);
                    w w0 = SizeKt.sizeIn-qDBjuR0$default(this.$modifier, AlertDialogKt.getDialogMinWidth(), 0.0f, AlertDialogKt.getDialogMaxWidth(), 0.0f, 10, null);
                    t t0 = w.Companion;
                    boolean z = ((s)o0).changed(s);
                    Object object0 = ((s)o0).rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new l() {
                            final String $dialogPaneDescription;

                            {
                                this.$dialogPaneDescription = s;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.semantics.w)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.semantics.w w0) {
                                SemanticsPropertiesKt.setPaneTitle(w0, this.$dialogPaneDescription);
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    w w1 = w0.then(q.semantics$default(t0, false, ((l)object0), 1, null));
                    p p0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), true);
                    int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = n.materializeModifier(((s)o0), w1);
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
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p1 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p1);
                    }
                    boolean z1 = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w2, 0));
                }
            }, o1, 54), o1, v2 & 14 | 0x180 | v2 >> 3 & 0x70, 0);
            w1 = w2;
            i1 = i2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a0, w1, i1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $content;
                final w $modifier;
                final a $onDismissRequest;
                final i $properties;

                {
                    this.$onDismissRequest = a0;
                    this.$modifier = w0;
                    this.$properties = i0;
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
                    AlertDialogKt.BasicAlertDialog(this.$onDismissRequest, this.$modifier, this.$properties, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final float access$getButtonsCrossAxisSpacing$p() {
        return AlertDialogKt.d;
    }

    public static final float access$getButtonsMainAxisSpacing$p() {
        return AlertDialogKt.c;
    }

    public static final O0 access$getDialogPadding$p() {
        return AlertDialogKt.e;
    }

    public static final O0 access$getIconPadding$p() {
        return AlertDialogKt.f;
    }

    public static final O0 access$getTextPadding$p() {
        return AlertDialogKt.h;
    }

    public static final O0 access$getTitlePadding$p() {
        return AlertDialogKt.g;
    }

    public static final float getDialogMaxWidth() {
        return AlertDialogKt.b;
    }

    public static final float getDialogMinWidth() {
        return AlertDialogKt.a;
    }
}

