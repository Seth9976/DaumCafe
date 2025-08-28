package androidx.compose.material3;

import B.e;
import G.B;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.M0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.x;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

public abstract class MenuKt {
    public static final float ClosedAlphaTarget = 0.0f;
    public static final float ClosedScaleTarget = 0.8f;
    public static final float ExpandedAlphaTarget = 1.0f;
    public static final float ExpandedScaleTarget = 1.0f;
    public static final int InTransitionDuration = 120;
    public static final int OutTransitionDuration = 75;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;

    static {
        MenuKt.a = 48.0f;
        MenuKt.b = 48.0f;
        MenuKt.c = 12.0f;
        MenuKt.d = 8.0f;
        MenuKt.e = 112.0f;
        MenuKt.f = 280.0f;
    }

    public static final void DropdownMenuContent-Qj0Zi0g(w w0, b0 b00, D0 d00, ScrollState scrollState0, w1 w10, long v, float f, float f1, r r0, q q0, o o0, int v1) {
        int v4;
        s s0;
        o o1 = ((s)o0).startRestartGroup(0xF6F912C8);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((v1 & 0x40) == 0 ? ((s)o1).changed(b00) : ((s)o1).changedInstance(b00)) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(d00) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(scrollState0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changed(w10) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((v1 & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v2 |= (((s)o1).changed(r0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            Transition transition0 = TransitionKt.updateTransition(b00, "DropDownMenu", o1, b0.$stable | 0x30 | v2 >> 3 & 14, 0);
            boolean z = ((Boolean)transition0.getCurrentState()).booleanValue();
            ((s)o1).startReplaceGroup(0x7F7EFBE4);
            ((s)o1).endReplaceGroup();
            boolean z1 = ((Boolean)transition0.getTargetState()).booleanValue();
            ((s)o1).startReplaceGroup(0x7F7EFBE4);
            ((s)o1).endReplaceGroup();
            a2 a20 = TransitionKt.createTransitionAnimation(transition0, ((float)(z ? 1.0f : 0.8f)), ((float)(z1 ? 1.0f : 0.8f)), ((H)androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2.INSTANCE.invoke(transition0.getSegment(), ((s)o1), 0)), H0.getVectorConverter(u.INSTANCE), "FloatAnimation", ((s)o1), 0);
            boolean z2 = ((Boolean)transition0.getCurrentState()).booleanValue();
            ((s)o1).startReplaceGroup(0xF12241F8);
            ((s)o1).endReplaceGroup();
            boolean z3 = ((Boolean)transition0.getTargetState()).booleanValue();
            ((s)o1).startReplaceGroup(0xF12241F8);
            ((s)o1).endReplaceGroup();
            a2 a21 = TransitionKt.createTransitionAnimation(transition0, ((float)(z2 ? 1.0f : 0.0f)), ((float)(z3 ? 1.0f : 0.0f)), ((H)androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2.INSTANCE.invoke(transition0.getSegment(), ((s)o1), 0)), H0.getVectorConverter(u.INSTANCE), "FloatAnimation", ((s)o1), 0);
            boolean z4 = ((Boolean)((s)o1).consume(M0.getLocalInspectionMode())).booleanValue();
            t t0 = w.Companion;
            boolean z5 = ((s)o1).changed(z4);
            boolean z6 = ((s)o1).changed(a20);
            int v3 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && ((s)o1).changedInstance(b00) ? 1 : 0;
            boolean z7 = ((s)o1).changed(a21);
            Object object0 = ((s)o1).rememberedValue();
            if((z5 | z6 | v3 | z7 | ((v2 & 0x380) == 0x100 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                s0 = (s)o1;
                v4 = v2;
                object0 = new l(z4, b00, d00, a20, a21) {
                    final a2 $alpha$delegate;
                    final b0 $expandedState;
                    final boolean $isInspecting;
                    final a2 $scale$delegate;
                    final D0 $transformOriginState;

                    {
                        this.$isInspecting = z;
                        this.$expandedState = b00;
                        this.$transformOriginState = d00;
                        this.$scale$delegate = a20;
                        this.$alpha$delegate = a21;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        float f2;
                        float f = 0.8f;
                        float f1 = 1.0f;
                        if(this.$isInspecting) {
                            f2 = ((Boolean)this.$expandedState.getTargetState()).booleanValue() ? 1.0f : 0.8f;
                        }
                        else {
                            f2 = MenuKt.access$DropdownMenuContent_Qj0Zi0g$lambda$1(this.$scale$delegate);
                        }
                        ((q1)x00).setScaleX(f2);
                        if(!this.$isInspecting) {
                            f = MenuKt.access$DropdownMenuContent_Qj0Zi0g$lambda$1(this.$scale$delegate);
                        }
                        else if(((Boolean)this.$expandedState.getTargetState()).booleanValue()) {
                            f = 1.0f;
                        }
                        ((q1)x00).setScaleY(f);
                        if(!this.$isInspecting) {
                            f1 = MenuKt.access$DropdownMenuContent_Qj0Zi0g$lambda$3(this.$alpha$delegate);
                        }
                        else if(!((Boolean)this.$expandedState.getTargetState()).booleanValue()) {
                            f1 = 0.0f;
                        }
                        ((q1)x00).setAlpha(f1);
                        ((q1)x00).setTransformOrigin-__ExYCQ(((J1)this.$transformOriginState.getValue()).unbox-impl());
                    }
                };
                s0.updateRememberedValue(object0);
            }
            else {
                s0 = (s)o1;
                v4 = v2;
            }
            SurfaceKt.Surface-T9BRK9s(w0.graphicsLayer(t0, ((l)object0)), w10, v, 0L, f, f1, r0, b.rememberComposableLambda(0x5DCA9B0D, true, new p(w0, scrollState0, q0) {
                final q $content;
                final w $modifier;
                final ScrollState $scrollState;

                {
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$content = q0;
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
                    w w0 = ScrollKt.verticalScroll$default(IntrinsicKt.width(PaddingKt.padding-VpY3zN4$default(this.$modifier, 0.0f, MenuKt.getDropdownMenuVerticalPadding(), 1, null), IntrinsicSize.Max), this.$scrollState, false, null, false, 14, null);
                    q q0 = this.$content;
                    n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o0, 0);
                    int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                    androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                        z.w(v1, ((s)o1), v1, p0);
                    }
                    Updater.set-impl(((s)o1), w1, f1.getSetModifier());
                    q0.invoke(androidx.compose.foundation.layout.H.INSTANCE, ((s)o0), 6);
                    ((s)o0).endNode();
                }
            }, s0, 54), s0, v4 >> 9 & 0x380 | (v4 >> 9 & 0x70 | 0xC00000) | 0xE000 & v4 >> 6 | 0x70000 & v4 >> 6 | v4 >> 6 & 0x380000, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, b00, d00, scrollState0, w10, v, f, f1, r0, q0, v1) {
                final int $$changed;
                final r $border;
                final long $containerColor;
                final q $content;
                final b0 $expandedState;
                final w $modifier;
                final ScrollState $scrollState;
                final float $shadowElevation;
                final w1 $shape;
                final float $tonalElevation;
                final D0 $transformOriginState;

                {
                    this.$modifier = w0;
                    this.$expandedState = b00;
                    this.$transformOriginState = d00;
                    this.$scrollState = scrollState0;
                    this.$shape = w10;
                    this.$containerColor = v;
                    this.$tonalElevation = f;
                    this.$shadowElevation = f1;
                    this.$border = r0;
                    this.$content = q0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MenuKt.DropdownMenuContent-Qj0Zi0g(this.$modifier, this.$expandedState, this.$transformOriginState, this.$scrollState, this.$shape, this.$containerColor, this.$tonalElevation, this.$shadowElevation, this.$border, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2 extends Lambda implements q {
            public static final androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2 INSTANCE;

            static {
                androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2.INSTANCE = new androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2();
            }

            public androidx.compose.material3.MenuKt.DropdownMenuContent.alpha.2() {
                super(3);
            }

            public final H invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0xAF35F5D3);
                H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(30, 0, null, 6, null) : androidx.compose.animation.core.f.tween$default(75, 0, null, 6, null);
                ((s)o0).endReplaceGroup();
                return h0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }


        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2 extends Lambda implements q {
            public static final androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2 INSTANCE;

            static {
                androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2.INSTANCE = new androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2();
            }

            public androidx.compose.material3.MenuKt.DropdownMenuContent.scale.2() {
                super(3);
            }

            public final H invoke(u0 u00, o o0, int v) {
                ((s)o0).startReplaceGroup(0x3D92AFBF);
                H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? androidx.compose.animation.core.f.tween$default(120, 0, G.getLinearOutSlowInEasing(), 2, null) : androidx.compose.animation.core.f.tween$default(1, 74, null, 4, null);
                ((s)o0).endReplaceGroup();
                return h0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
            }
        }

    }

    public static final void DropdownMenuItemContent(p p0, a a0, w w0, p p1, p p2, boolean z, a1 a10, O0 o00, androidx.compose.foundation.interaction.o o0, o o1, int v) {
        o o2 = ((s)o1).startRestartGroup(0xA2BC5117);
        int v1 = (v & 6) == 0 ? (((s)o2).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o2).changedInstance(p1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o2).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v1 |= (((s)o2).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v1 |= (((s)o2).changed(a10) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v1 |= (((s)o2).changed(o00) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v1 |= (((s)o2).changed(o0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v1) != 0x2492492 || !((s)o2).getSkipping()) {
            w w1 = PaddingKt.padding(SizeKt.sizeIn-qDBjuR0$default(SizeKt.fillMaxWidth$default(ClickableKt.clickable-O2vRcR0$default(w0, o0, N1.rippleOrFallbackImplementation-9IZ8Weo(true, 0.0f, 0L, o2, 6, 6), z, null, null, a0, 24, null), 0.0f, 1, null), MenuKt.e, MenuKt.b, MenuKt.f, 0.0f, 8, null), o00);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o2, 0x30);
            int v2 = k.getCurrentCompositeKeyHash(o2, 0);
            androidx.compose.runtime.F f0 = ((s)o2).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o2), w1);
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
            o o3 = Updater.constructor-impl(((s)o2));
            p p3 = z.e(f1, o3, n00, o3, f0);
            if(((s)o3).getInserting() || !A.areEqual(((s)o3).rememberedValue(), v2)) {
                z.w(v2, ((s)o3), v2, p3);
            }
            Updater.set-impl(((s)o3), w2, f1.getSetModifier());
            TextKt.ProvideTextStyle(androidx.compose.material3.W0.INSTANCE.getTypography(((s)o2), 6).getLabelLarge(), b.rememberComposableLambda(1065051884, true, new p(p1, a10, z, p2, Y0.INSTANCE, p0) {
                final a1 $colors;
                final boolean $enabled;
                final p $leadingIcon;
                final p $text;
                final X0 $this_Row;
                final p $trailingIcon;

                {
                    this.$leadingIcon = p0;
                    this.$colors = a10;
                    this.$enabled = z;
                    this.$trailingIcon = p1;
                    this.$this_Row = x00;
                    this.$text = p2;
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
                    ((s)o0).startReplaceGroup(1264683960);
                    if(this.$leadingIcon != null) {
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(this.$colors.leadingIconColor-vNxB06k$material3_release(this.$enabled))), b.rememberComposableLambda(0x79540FC7, true, new p() {
                            final p $leadingIcon;

                            {
                                this.$leadingIcon = p0;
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
                                w w0 = SizeKt.defaultMinSize-VpY3zN4$default(w.Companion, B.INSTANCE.getListItemLeadingIconSize-D9Ej5fM(), 0.0f, 2, null);
                                p p0 = this.$leadingIcon;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                            }
                        }, ((s)o0), 54), ((s)o0), androidx.compose.runtime.a1.$stable | 0x30);
                    }
                    ((s)o0).endReplaceGroup();
                    CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(this.$colors.textColor-vNxB06k$material3_release(this.$enabled))), b.rememberComposableLambda(0x98F32BAC, true, new p(this.$leadingIcon, this.$trailingIcon, this.$text) {
                        final p $leadingIcon;
                        final p $text;
                        final X0 $this_Row;
                        final p $trailingIcon;

                        {
                            this.$this_Row = x00;
                            this.$leadingIcon = p0;
                            this.$trailingIcon = p1;
                            this.$text = p2;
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
                            w w0 = PaddingKt.padding-qDBjuR0$default(X0.weight$default(this.$this_Row, w.Companion, 1.0f, false, 2, null), (this.$leadingIcon == null ? 0.0f : MenuKt.access$getDropdownMenuItemHorizontalPadding$p()), 0.0f, (this.$trailingIcon == null ? 0.0f : MenuKt.access$getDropdownMenuItemHorizontalPadding$p()), 0.0f, 10, null);
                            p p0 = this.$text;
                            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                            int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                            androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                            if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                z.w(v1, ((s)o1), v1, p1);
                            }
                            boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                        }
                    }, ((s)o0), 54), ((s)o0), androidx.compose.runtime.a1.$stable | 0x30);
                    if(this.$trailingIcon != null) {
                        CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(androidx.compose.ui.graphics.b0.box-impl(this.$colors.trailingIconColor-vNxB06k$material3_release(this.$enabled))), b.rememberComposableLambda(580312062, true, new p() {
                            final p $trailingIcon;

                            {
                                this.$trailingIcon = p0;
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
                                w w0 = SizeKt.defaultMinSize-VpY3zN4$default(w.Companion, B.INSTANCE.getListItemTrailingIconSize-D9Ej5fM(), 0.0f, 2, null);
                                p p0 = this.$trailingIcon;
                                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                                int v1 = k.getCurrentCompositeKeyHash(o0, 0);
                                androidx.compose.runtime.F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
                                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
                                    z.w(v1, ((s)o1), v1, p1);
                                }
                                boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                            }
                        }, ((s)o0), 54), ((s)o0), 56);
                    }
                }
            }, ((s)o2), 54), ((s)o2), 0x30);
            ((s)o2).endNode();
        }
        else {
            ((s)o2).skipToGroupEnd();
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, a0, w0, p1, p2, z, a10, o00, o0, v) {
                final int $$changed;
                final a1 $colors;
                final O0 $contentPadding;
                final boolean $enabled;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $leadingIcon;
                final w $modifier;
                final a $onClick;
                final p $text;
                final p $trailingIcon;

                {
                    this.$text = p0;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$leadingIcon = p1;
                    this.$trailingIcon = p2;
                    this.$enabled = z;
                    this.$colors = a10;
                    this.$contentPadding = o00;
                    this.$interactionSource = o0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    MenuKt.DropdownMenuItemContent(this.$text, this.$onClick, this.$modifier, this.$leadingIcon, this.$trailingIcon, this.$enabled, this.$colors, this.$contentPadding, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final float access$DropdownMenuContent_Qj0Zi0g$lambda$1(a2 a20) {
        return ((Number)a20.getValue()).floatValue();
    }

    public static final float access$DropdownMenuContent_Qj0Zi0g$lambda$3(a2 a20) {
        return ((Number)a20.getValue()).floatValue();
    }

    public static final long calculateTransformOrigin(x x0, x x1) {
        float f1;
        float f = 1.0f;
        if(x1.getLeft() >= x0.getRight()) {
            f1 = 0.0f;
        }
        else if(x1.getRight() <= x0.getLeft()) {
            f1 = 1.0f;
        }
        else if(x1.getWidth() == 0) {
            f1 = 0.0f;
        }
        else {
            f1 = ((float)((Math.min(x0.getRight(), x1.getRight()) + Math.max(x0.getLeft(), x1.getLeft())) / 2 - x1.getLeft())) / ((float)x1.getWidth());
        }
        if(x1.getTop() < x0.getBottom()) {
            boolean z = false;
            if(x1.getBottom() <= x0.getTop()) {
                z = true;
            }
            else if(x1.getHeight() != 0) {
                z = true;
                f = ((float)((Math.min(x0.getBottom(), x1.getBottom()) + Math.max(x0.getTop(), x1.getTop())) / 2 - x1.getTop())) / ((float)x1.getHeight());
            }
            if(z) {
                return K1.TransformOrigin(f1, f);
            }
        }
        return K1.TransformOrigin(f1, 0.0f);
    }

    public static final float getDropdownMenuVerticalPadding() {
        return MenuKt.d;
    }

    public static final float getMenuVerticalMargin() {
        return MenuKt.a;
    }
}

