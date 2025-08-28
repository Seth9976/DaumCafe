package androidx.compose.material3;

import B.e;
import G.B;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class ListItemKt {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;

    static {
        ListItemKt.a = 8.0f;
        ListItemKt.b = 12.0f;
        ListItemKt.c = 16.0f;
        ListItemKt.d = 16.0f;
        ListItemKt.e = 16.0f;
        ListItemKt.f = 16.0f;
    }

    public static final void ListItem-HXNGIdc(p p0, w w0, p p1, p p2, p p3, p p4, Q0 q00, float f, float f1, o o0, int v, int v1) {
        p p10;
        p p9;
        float f3;
        float f2;
        Q0 q01;
        p p8;
        p p7;
        w w1;
        p p15;
        a a4;
        p p14;
        a a3;
        p p13;
        float f5;
        float f4;
        Q0 q02;
        p p12;
        p p11;
        w w2;
        p p6;
        p p5;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x9DC9F98D);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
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
            v2 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            p5 = p2;
        }
        else if((v & 0xC00) == 0) {
            p5 = p2;
            v2 |= (((s)o1).changedInstance(p5) ? 0x800 : 0x400);
        }
        else {
            p5 = p2;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p6 = p3;
        }
        else if((v & 0x6000) == 0) {
            p6 = p3;
            v2 |= (((s)o1).changedInstance(p6) ? 0x4000 : 0x2000);
        }
        else {
            p6 = p3;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p4) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(q00) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            a a0 = null;
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                p11 = (v1 & 4) == 0 ? p1 : null;
                if((v1 & 8) != 0) {
                    p5 = null;
                }
                if((v1 & 16) != 0) {
                    p6 = null;
                }
                p12 = (v1 & 0x20) == 0 ? p4 : null;
                if((v1 & 0x40) == 0) {
                    q02 = q00;
                }
                else {
                    q02 = R0.INSTANCE.colors-J08w3-E(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, s0, 0x30000000, 0x1FF);
                    v2 &= 0xFFC7FFFF;
                }
                f4 = (v1 & 0x80) == 0 ? f : R0.INSTANCE.getElevation-D9Ej5fM();
                f5 = (v1 & 0x100) == 0 ? f1 : R0.INSTANCE.getElevation-D9Ej5fM();
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                p11 = p1;
                p12 = p4;
                q02 = q00;
                f4 = f;
                f5 = f1;
            }
            s0.endDefaults();
            a a1 = b.rememberComposableLambda(0xE7F6E615, true, new p(q02, p0) {
                final Q0 $colors;
                final p $headlineContent;

                {
                    this.$colors = q00;
                    this.$headlineContent = p0;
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
                    ListItemKt.access$ProvideTextStyleFromToken-3J-VO9M(this.$colors.headlineColor-vNxB06k$material3_release(true), B.INSTANCE.getListItemLabelTextFont(), this.$headlineContent, o0, 0x30);
                }
            }, s0, 54);
            s0.startReplaceGroup(0x61CF38FC);
            a a2 = p5 == null ? null : b.rememberComposableLambda(-1020860251, true, new p(q02, p5) {
                final Q0 $colors;
                final p $it;

                {
                    this.$colors = q00;
                    this.$it = p0;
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
                    ListItemKt.access$ProvideTextStyleFromToken-3J-VO9M(this.$colors.supportingColor-0d7_KjU$material3_release(), B.INSTANCE.getListItemSupportingTextFont(), this.$it, o0, 0x30);
                }
            }, s0, 54);
            s0.endReplaceGroup();
            s0.startReplaceGroup(0x61CF60F4);
            if(p11 == null) {
                p13 = null;
                a3 = null;
            }
            else {
                p13 = p11;
                a3 = b.rememberComposableLambda(0xD26F8D70, true, new p(q02, p11) {
                    final Q0 $colors;
                    final p $it;

                    {
                        this.$colors = q00;
                        this.$it = p0;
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
                        ListItemKt.access$ProvideTextStyleFromToken-3J-VO9M(this.$colors.overlineColor-0d7_KjU$material3_release(), B.INSTANCE.getListItemOverlineFont(), this.$it, o0, 0x30);
                    }
                }, s0, 54);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(1640990750);
            if(p6 == null) {
                p14 = p5;
                a4 = null;
            }
            else {
                p14 = p5;
                a4 = b.rememberComposableLambda(1400509200, true, new p(q02, p6) {
                    final Q0 $colors;
                    final p $it;

                    {
                        this.$colors = q00;
                        this.$it = p0;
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
                        w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, ListItemKt.getLeadingContentEndPadding(), 0.0f, 11, null);
                        Q0 q00 = this.$colors;
                        p p0 = this.$it;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = n.materializeModifier(((s)o0), w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        U7.a a0 = f1.getConstructor();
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
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(q00.leadingIconColor-vNxB06k$material3_release(true))), p0, ((s)o0), a1.$stable);
                        ((s)o0).endNode();
                    }
                }, s0, 54);
            }
            s0.endReplaceGroup();
            s0.startReplaceGroup(1641004177);
            if(p12 == null) {
                p15 = null;
            }
            else {
                p15 = p12;
                a0 = b.rememberComposableLambda(0x5A23F69C, true, new p(q02, p12) {
                    final Q0 $colors;
                    final p $it;

                    {
                        this.$colors = q00;
                        this.$it = p0;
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
                        w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, ListItemKt.getTrailingContentStartPadding(), 0.0f, 0.0f, 0.0f, 14, null);
                        Q0 q00 = this.$colors;
                        p p0 = this.$it;
                        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                        F f0 = ((s)o0).getCurrentCompositionLocalMap();
                        w w1 = n.materializeModifier(((s)o0), w0);
                        f f1 = androidx.compose.ui.node.g.Companion;
                        U7.a a0 = f1.getConstructor();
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
                        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                        ListItemKt.access$ProvideTextStyleFromToken-3J-VO9M(q00.trailingIconColor-vNxB06k$material3_release(true), B.INSTANCE.getListItemTrailingSupportingTextFont(), p0, ((s)o0), 0x30);
                        ((s)o0).endNode();
                    }
                }, s0, 54);
            }
            s0.endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(q.semantics(w.Companion, true, androidx.compose.material3.ListItemKt.ListItem.1.INSTANCE).then(w2), R0.INSTANCE.getShape(s0, 6), q02.containerColor-0d7_KjU$material3_release(), q02.headlineColor-vNxB06k$material3_release(true), f4, f5, null, b.rememberComposableLambda(1502590376, true, new p(a4, a0, a1, a3, a2) {
                final p $decoratedHeadlineContent;
                final p $decoratedLeadingContent;
                final p $decoratedOverlineContent;
                final p $decoratedSupportingContent;
                final p $decoratedTrailingContent;

                {
                    this.$decoratedLeadingContent = p0;
                    this.$decoratedTrailingContent = p1;
                    this.$decoratedHeadlineContent = p2;
                    this.$decoratedOverlineContent = p3;
                    this.$decoratedSupportingContent = p4;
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
                    ListItemKt.access$ListItemLayout(this.$decoratedLeadingContent, this.$decoratedTrailingContent, this.$decoratedHeadlineContent, this.$decoratedOverlineContent, this.$decoratedSupportingContent, o0, 0x180);
                }
            }, s0, 54), s0, 0xE000 & v2 >> 9 | 0xC00000 | v2 >> 9 & 0x70000, 0x40);
            p7 = p13;
            p8 = p15;
            q01 = q02;
            f2 = f4;
            p10 = p6;
            f3 = f5;
            w1 = w2;
            p9 = p14;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p7 = p1;
            p8 = p4;
            q01 = q00;
            f2 = f;
            f3 = f1;
            p9 = p5;
            p10 = p6;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, w1, p7, p9, p10, p8, q01, f2, f3, v, v1) {
                final int $$changed;
                final int $$default;
                final Q0 $colors;
                final p $headlineContent;
                final p $leadingContent;
                final w $modifier;
                final p $overlineContent;
                final float $shadowElevation;
                final p $supportingContent;
                final float $tonalElevation;
                final p $trailingContent;

                {
                    this.$headlineContent = p0;
                    this.$modifier = w0;
                    this.$overlineContent = p1;
                    this.$supportingContent = p2;
                    this.$leadingContent = p3;
                    this.$trailingContent = p4;
                    this.$colors = q00;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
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
                    ListItemKt.ListItem-HXNGIdc(this.$headlineContent, this.$modifier, this.$overlineContent, this.$supportingContent, this.$leadingContent, this.$trailingContent, this.$colors, this.$tonalElevation, this.$shadowElevation, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.ListItemKt.ListItem.1 extends Lambda implements l {
            public static final androidx.compose.material3.ListItemKt.ListItem.1 INSTANCE;

            static {
                androidx.compose.material3.ListItemKt.ListItem.1.INSTANCE = new androidx.compose.material3.ListItemKt.ListItem.1();
            }

            public androidx.compose.material3.ListItemKt.ListItem.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
            }
        }

    }

    public static final void access$ListItemLayout(p p0, p p1, p p2, p p3, p p4, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(2052297037);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p2) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(p3) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(p4) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new ListItemMeasurePolicy();
                ((s)o1).updateRememberedValue(object0);
            }
            List list0 = h0.listOf(new p[]{p2, (p3 == null ? O.INSTANCE.getLambda-1$material3_release() : p3), (p4 == null ? O.INSTANCE.getLambda-2$material3_release() : p4), (p0 == null ? O.INSTANCE.getLambda-3$material3_release() : p0), (p1 == null ? O.INSTANCE.getLambda-4$material3_release() : p1)});
            t t0 = w.Companion;
            p p5 = LayoutKt.combineAsVirtualLayouts(list0);
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = y0.createMeasurePolicy(((ListItemMeasurePolicy)object0));
                ((s)o1).updateRememberedValue(object1);
            }
            int v2 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(((s)o1), t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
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
            p p6 = z.e(f1, o2, ((n0)object1), o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p6);
            }
            boolean z = !j0.A(p5, ((s)o1), e.g(f1, ((s)o2), w0, 0));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ListItemKt.ListItemLayout.1(p0, p1, p2, p3, p4, v));
        }
    }

    public static final void access$ProvideTextStyleFromToken-3J-VO9M(long v, TypographyKeyTokens typographyKeyTokens0, p p0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0x4396F9B3);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(typographyKeyTokens0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ProvideContentColorTextStyleKt.ProvideContentColorTextStyle-3J-VO9M(v, a3.getValue(typographyKeyTokens0, o1, v2 >> 3 & 14), p0, o1, v2 & 910);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ListItemKt.ProvideTextStyleFromToken.1(v, typographyKeyTokens0, p0, v1));
        }
    }

    public static final int access$calculateHeight-N4Jib3Y(K k0, int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7) {
        S0 s00 = T0.Companion;
        if(T0.equals-impl0(v5, s00.getOneLine-AlXitO8())) {
            return Z7.B.coerceAtMost(Math.max(Math.max(c.getMinHeight-impl(v7), k0.roundToPx-0680j_4(B.INSTANCE.getListItemOneLineContainerHeight-D9Ej5fM())), Math.max(v, Math.max(v2 + v3 + v4, v1)) + v6), c.getMaxHeight-impl(v7));
        }
        return T0.equals-impl0(v5, s00.getTwoLine-AlXitO8()) ? Z7.B.coerceAtMost(Math.max(Math.max(c.getMinHeight-impl(v7), k0.roundToPx-0680j_4(B.INSTANCE.getListItemTwoLineContainerHeight-D9Ej5fM())), Math.max(v, Math.max(v2 + v3 + v4, v1)) + v6), c.getMaxHeight-impl(v7)) : Z7.B.coerceAtMost(Math.max(Math.max(c.getMinHeight-impl(v7), k0.roundToPx-0680j_4(B.INSTANCE.getListItemThreeLineContainerHeight-D9Ej5fM())), Math.max(v, Math.max(v2 + v3 + v4, v1)) + v6), c.getMaxHeight-impl(v7));
    }

    // 去混淆评级： 低(20)
    public static final int access$calculateWidth-yeHjK3Y(K k0, int v, int v1, int v2, int v3, int v4, int v5, long v6) {
        return c.getHasBoundedWidth-impl(v6) ? c.getMaxWidth-impl(v6) : v5 + v + Math.max(v2, Math.max(v3, v4)) + v1;
    }

    public static final boolean access$isSupportingMultilineHeuristic(g0.e e0, int v) {
        return v > e0.roundToPx--R2X_6o(g0.F.getSp(30));
    }

    public static final o0 access$place(q0 q00, int v, int v1, N0 n00, N0 n01, N0 n02, N0 n03, N0 n04, boolean z, int v2, int v3, int v4) {
        return q0.layout$default(q00, v, v1, null, new ListItemKt.place.1(n00, n01, v2, z, v4, n02, n03, n04, v1, v, v3), 4, null);
    }

    public static final int access$subtractConstraintSafely(int v, int v1) {
        return v == 0x7FFFFFFF ? 0x7FFFFFFF : v - v1;
    }

    // 去混淆评级： 低(20)
    public static final float access$verticalPadding-yh95HIg(int v) {
        return T0.equals-impl0(v, T0.Companion.getThreeLine-AlXitO8()) ? ListItemKt.b : ListItemKt.a;
    }

    public static final float getLeadingContentEndPadding() {
        return ListItemKt.e;
    }

    public static void getLeadingContentEndPadding$annotations() {
    }

    public static final float getListItemEndPadding() {
        return ListItemKt.d;
    }

    public static void getListItemEndPadding$annotations() {
    }

    public static final float getListItemStartPadding() {
        return ListItemKt.c;
    }

    public static void getListItemStartPadding$annotations() {
    }

    public static final float getListItemThreeLineVerticalPadding() {
        return ListItemKt.b;
    }

    public static void getListItemThreeLineVerticalPadding$annotations() {
    }

    public static final float getListItemVerticalPadding() {
        return ListItemKt.a;
    }

    public static void getListItemVerticalPadding$annotations() {
    }

    public static final float getTrailingContentStartPadding() {
        return ListItemKt.f;
    }

    public static void getTrailingContentStartPadding$annotations() {
    }
}

