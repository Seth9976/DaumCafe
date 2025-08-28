package com.kakao.kandinsky.designsystem.common;

import B.e;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import g0.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A1\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\u0001\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001A\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000B\"\u0014\u0010\r\u001A\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000E\"\u0014\u0010\u000F\u001A\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000F\u0010\u000E¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/w;", "modifier", "Landroidx/compose/foundation/ScrollState;", "scrollStable", "Lkotlin/Function0;", "Lkotlin/L;", "buttonContent", "MenuList", "(Landroidx/compose/ui/w;Landroidx/compose/foundation/ScrollState;LU7/p;Landroidx/compose/runtime/o;II)V", "", "MaxVisibleCount", "I", "Lg0/j;", "MinSpace", "F", "MaxSpaceAtTable", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class MenuListKt {
    private static final float MaxSpaceAtTable = 0.0f;
    private static final int MaxVisibleCount = 6;
    private static final float MinSpace;

    static {
        MenuListKt.MinSpace = 8.5f;
        MenuListKt.MaxSpaceAtTable = 21.5f;
    }

    public static final void MenuList(w w0, ScrollState scrollState0, p p0, o o0, int v, int v1) {
        w w1;
        w w2;
        int v3;
        ScrollState scrollState1;
        int v2;
        A.checkNotNullParameter(p0, "buttonContent");
        o o1 = ((s)o0).startRestartGroup(1402599901);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x70) == 0) {
            if((v1 & 2) == 0) {
                scrollState1 = scrollState0;
                v3 = ((s)o1).changed(scrollState1) ? 0x20 : 16;
            }
            else {
                scrollState1 = scrollState0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            scrollState1 = scrollState0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                    scrollState1 = ScrollKt.rememberScrollState(0, ((s)o1), 0, 1);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            a a0 = b.rememberComposableLambda(0xFF194233, true, new q(scrollState1, p0) {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;

                    static {
                        int[] arr_v = new int[Orientation.values().length];
                        try {
                            arr_v[Orientation.Portrait.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[Orientation.Landscape.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        WhenMappings.$EnumSwitchMapping$0 = arr_v;
                    }
                }

                final p $buttonContent;
                final ScrollState $scrollStable;

                {
                    this.$scrollStable = scrollState0;
                    this.$buttonContent = p0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    A.checkNotNullParameter(d0, "$this$BoxWithConstraints");
                    if((((v & 14) == 0 ? v | (((s)o0).changed(d0) ? 4 : 2) : v) & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    s s0 = (s)o0;
                    switch(WhenMappings.$EnumSwitchMapping$0[((Orientation)s0.consume(OrientationKt.getLocalOrientation())).ordinal()]) {
                        case 1: {
                            s0.startReplaceGroup(0xF456F32F);
                            float f = j.compareTo-0680j_4(((E)d0).getMaxWidth-D9Ej5fM(), 450.0f) <= 0 ? ((j)B.coerceAtLeast(j.box-impl(j.constructor-impl(j.constructor-impl(((E)d0).getMaxWidth-D9Ej5fM() - MenuButtonKt.getMenuButtonWidth() * 6.0f) / 7.0f)), j.box-impl(MenuListKt.access$getMinSpace$p()))).unbox-impl() : MenuListKt.access$getMaxSpaceAtTable$p();
                            w w0 = PaddingKt.padding-VpY3zN4$default(ScrollKt.horizontalScroll$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 88.0f), this.$scrollStable, false, null, false, 14, null), f, 0.0f, 2, null);
                            androidx.compose.foundation.layout.s s1 = Arrangement.INSTANCE.spacedBy-D5KLDUw(f, g.Companion.getCenterHorizontally());
                            p p0 = this.$buttonContent;
                            n0 n00 = W0.rowMeasurePolicy(s1, g.Companion.getCenterVertically(), s0, 0x30);
                            int v1 = k.getCurrentCompositeKeyHash(s0, 0);
                            F f1 = s0.getCurrentCompositionLocalMap();
                            w w1 = n.materializeModifier(s0, w0);
                            f f2 = androidx.compose.ui.node.g.Companion;
                            U7.a a0 = f2.getConstructor();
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
                            p p1 = z.e(f2, s0, n00, s0, f1);
                            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                                z.w(v1, s0, v1, p1);
                            }
                            p0.invoke(s0, e.g(f2, s0, w1, 0));
                            s0.endNode();
                            s0.endReplaceGroup();
                            return;
                        }
                        case 2: {
                            s0.startReplaceGroup(0xF456F6C2);
                            w w2 = PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(FadingEdgeBoxKt.verticalFadingEdge-ziNgDLE$default(SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(w.Companion, 0.0f, 1, null), 88.0f), 8.0f, false, false, 2, null), this.$scrollStable, false, null, false, 14, null), 0.0f, 16.0f, 1, null);
                            androidx.compose.foundation.layout.A a1 = Arrangement.INSTANCE.spacedBy-D5KLDUw(14.0f, g.Companion.getCenterVertically());
                            p p2 = this.$buttonContent;
                            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(a1, g.Companion.getCenterHorizontally(), s0, 54);
                            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                            F f3 = s0.getCurrentCompositionLocalMap();
                            w w3 = n.materializeModifier(s0, w2);
                            f f4 = androidx.compose.ui.node.g.Companion;
                            U7.a a2 = f4.getConstructor();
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
                            p p3 = z.e(f4, s0, n01, s0, f3);
                            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                                z.w(v2, s0, v2, p3);
                            }
                            p2.invoke(s0, e.g(f4, s0, w3, 0));
                            s0.endNode();
                            s0.endReplaceGroup();
                            return;
                        }
                        default: {
                            s0.startReplaceGroup(0xF456F942);
                            s0.endReplaceGroup();
                        }
                    }
                }
            }, ((s)o1), 54);
            BoxWithConstraintsKt.BoxWithConstraints(w2, g.Companion.getCenterStart(), false, a0, ((s)o1), v2 & 14 | 0xC30, 4);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, scrollState1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final p $buttonContent;
                final w $modifier;
                final ScrollState $scrollStable;

                {
                    this.$modifier = w0;
                    this.$scrollStable = scrollState0;
                    this.$buttonContent = p0;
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
                    MenuListKt.MenuList(this.$modifier, this.$scrollStable, this.$buttonContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final float access$getMaxSpaceAtTable$p() {
        return MenuListKt.MaxSpaceAtTable;
    }

    public static final float access$getMinSpace$p() {
        return MenuListKt.MinSpace;
    }
}

