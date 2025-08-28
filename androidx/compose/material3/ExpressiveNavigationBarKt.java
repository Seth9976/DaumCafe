package androidx.compose.material3;

import B.e;
import U7.a;
import U7.p;
import W7.d;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class ExpressiveNavigationBarKt {
    public static final float a;
    public static final TypographyKeyTokens b;
    public static final ShapeKeyTokens c;
    public static final ColorSchemeKeyTokens d;
    public static final ColorSchemeKeyTokens e;
    public static final ColorSchemeKeyTokens f;
    public static final ColorSchemeKeyTokens g;
    public static final ColorSchemeKeyTokens h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;

    static {
        ExpressiveNavigationBarKt.a = 56.0f;
        ExpressiveNavigationBarKt.b = TypographyKeyTokens.LabelMedium;
        ExpressiveNavigationBarKt.c = ShapeKeyTokens.CornerFull;
        ExpressiveNavigationBarKt.d = ColorSchemeKeyTokens.Secondary;
        ExpressiveNavigationBarKt.e = ColorSchemeKeyTokens.Secondary;
        ExpressiveNavigationBarKt.f = ColorSchemeKeyTokens.SecondaryContainer;
        ExpressiveNavigationBarKt.g = ColorSchemeKeyTokens.OnSurfaceVariant;
        ExpressiveNavigationBarKt.h = ColorSchemeKeyTokens.OnSurfaceVariant;
        ExpressiveNavigationBarKt.i = 64.0f;
        ExpressiveNavigationBarKt.j = 6.0f;
        ExpressiveNavigationBarKt.k = 4.0f;
        ExpressiveNavigationBarKt.l = 16.0f;
        ExpressiveNavigationBarKt.m = 8.0f;
        ExpressiveNavigationBarKt.n = 4.0f;
        ExpressiveNavigationBarKt.o = 16.0f;
        ExpressiveNavigationBarKt.p = 4.0f;
    }

    public static final void ExpressiveNavigationBar-NiJtXQ4(w w0, long v, long v1, p1 p10, int v2, p p0, o o0, int v3, int v4) {
        w w1;
        w w2;
        int v12;
        int v11;
        int v10;
        p1 p11;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-1171105467);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            if((v4 & 2) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x20 : 16;
            }
            else {
                v6 = v;
                v7 = 16;
            }
            v5 |= v7;
        }
        else {
            v6 = v;
        }
        if((v3 & 0x180) == 0) {
            if((v4 & 4) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x100 : 0x80;
            }
            else {
                v8 = v1;
                v9 = 0x80;
            }
            v5 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                p11 = p10;
                v10 = ((s)o1).changed(p11) ? 0x800 : 0x400;
            }
            else {
                p11 = p10;
                v10 = 0x400;
            }
            v5 |= v10;
        }
        else {
            p11 = p10;
        }
        if((v3 & 0x6000) == 0) {
            if((v4 & 16) == 0) {
                v11 = v2;
                v12 = ((s)o1).changed(v11) ? 0x4000 : 0x2000;
            }
            else {
                v11 = v2;
                v12 = 0x2000;
            }
            v5 |= v12;
        }
        else {
            v11 = v2;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((74899 & v5) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 2) != 0) {
                    v6 = y0.INSTANCE.getContainerColor(((s)o1), 6);
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v8 = y0.INSTANCE.getContentColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                    p11 = y0.INSTANCE.getWindowInsets(((s)o1), 6);
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                    v11 = y0.INSTANCE.getArrangement-Ebr7WPU();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 2) != 0) {
                    v5 &= 0xFFFFFF8F;
                }
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(null, null, v6, v8, 0.0f, 0.0f, null, b.rememberComposableLambda(0x5DCCB94A, true, new p(w2, p11, v11, p0) {
                final int $arrangement;
                final p $content;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$windowInsets = p10;
                    this.$arrangement = v;
                    this.$content = p0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    EqualWeightContentMeasurePolicy equalWeightContentMeasurePolicy0;
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w0 = SelectableGroupKt.selectableGroup(SizeKt.defaultMinSize-VpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(this.$modifier, this.$windowInsets), 0.0f, ExpressiveNavigationBarKt.access$getNavigationBarHeight$p(), 1, null));
                    int v1 = this.$arrangement;
                    n1 n10 = o1.Companion;
                    if(o1.equals-impl0(v1, n10.getEqualWeight-Ebr7WPU())) {
                        equalWeightContentMeasurePolicy0 = new EqualWeightContentMeasurePolicy();
                    }
                    else if(o1.equals-impl0(v1, n10.getCentered-Ebr7WPU())) {
                        equalWeightContentMeasurePolicy0 = new CenteredContentMeasurePolicy();
                    }
                    else {
                        throw new IllegalArgumentException("Invalid ItemsArrangement value.");
                    }
                    p p0 = this.$content;
                    int v2 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w1 = n.materializeModifier(((s)o0), w0);
                    f f1 = g.Companion;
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
                    p p1 = z.e(f1, o1, equalWeightContentMeasurePolicy0, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p1);
                    }
                    boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
                }
            }, ((s)o1), 54), ((s)o1), v5 << 3 & 0x380 | 0xC00000 | v5 << 3 & 0x1C00, 0x73);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, v6, v8, p11, v11, p0, v3, v4) {
                final int $$changed;
                final int $$default;
                final int $arrangement;
                final long $containerColor;
                final p $content;
                final long $contentColor;
                final w $modifier;
                final p1 $windowInsets;

                {
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$contentColor = v1;
                    this.$windowInsets = p10;
                    this.$arrangement = v2;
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
                    ExpressiveNavigationBarKt.ExpressiveNavigationBar-NiJtXQ4(this.$modifier, this.$containerColor, this.$contentColor, this.$windowInsets, this.$arrangement, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ExpressiveNavigationBarItem-pli-t6k(boolean z, a a0, p p0, w w0, boolean z1, p p1, p p2, int v, w1 w10, androidx.compose.foundation.interaction.o o0, o o1, int v1, int v2) {
        androidx.compose.foundation.interaction.o o3;
        int v4;
        p p5;
        boolean z2;
        w w1;
        w1 w11;
        p p4;
        androidx.compose.foundation.interaction.o o5;
        w1 w12;
        p p7;
        p p6;
        androidx.compose.foundation.interaction.o o4;
        int v5;
        p p3;
        int v3;
        o o2 = ((s)o1).startRestartGroup(1250474866);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
        }
        else if((v1 & 0x180) == 0) {
            v3 |= (((s)o2).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o2).changed(w0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o2).changed(z1) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
            p3 = p1;
        }
        else if((0x30000 & v1) == 0) {
            p3 = p1;
            v3 |= (((s)o2).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((0x180000 & v1) == 0) {
            v3 |= (((s)o2).changedInstance(p2) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o2).changed(v) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= ((v2 & 0x100) != 0 || !((s)o2).changed(w10) ? 0x2000000 : 0x4000000);
        }
        if((v2 & 0x200) != 0) {
            v3 |= 0x30000000;
        }
        else if((v1 & 0x30000000) == 0) {
            v3 |= (((s)o2).changed(o0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v3) != 306783378 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v1 & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w1 = (v2 & 8) == 0 ? w0 : w.Companion;
                z2 = (v2 & 16) == 0 ? z1 : true;
                o4 = null;
                if((v2 & 0x20) != 0) {
                    p3 = null;
                }
                p7 = (v2 & 0x40) == 0 ? p2 : null;
                v5 = (v2 & 0x80) == 0 ? v : y1.Companion.getTop--xw1Ddg();
                if((v2 & 0x100) == 0) {
                    w12 = w10;
                }
                else {
                    w12 = z0.INSTANCE.colors(((s)o2), 6);
                    v3 &= 0xF1FFFFFF;
                }
                if((v2 & 0x200) == 0) {
                    o4 = o0;
                }
                p6 = p3;
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v2 & 0x100) != 0) {
                    v3 &= 0xF1FFFFFF;
                }
                v5 = v;
                o4 = o0;
                w1 = w0;
                z2 = z1;
                p6 = p3;
                p7 = p2;
                w12 = w10;
            }
            ((s)o2).endDefaults();
            ((s)o2).startReplaceGroup(0xC532A5E3);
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
            boolean z3 = y1.equals-impl0(v5, y1.Companion.getTop--xw1Ddg());
            NavigationItemKt.NavigationItem-SHbi2eg(z, a0, p0, a3.getValue(ExpressiveNavigationBarKt.b, ((s)o2), 6), f2.getValue(ExpressiveNavigationBarKt.c, ((s)o2), 6), ExpressiveNavigationBarKt.a, (z3 ? ExpressiveNavigationBarKt.l : ExpressiveNavigationBarKt.o), (z3 ? ExpressiveNavigationBarKt.k : ExpressiveNavigationBarKt.m), ExpressiveNavigationBarKt.n, ExpressiveNavigationBarKt.p, ExpressiveNavigationBarKt.j, w12, w1, z2, p6, p7, v5, o5, ((s)o2), v3 & 14 | 0x36030000 | v3 & 0x70 | v3 & 0x380, 6 | v3 >> 21 & 0x70 | v3 >> 3 & 0x380 | v3 >> 3 & 0x1C00 | 0xE000 & v3 >> 3 | 0x70000 & v3 >> 3 | v3 >> 3 & 0x380000);
            p5 = p6;
            o3 = o4;
            p4 = p7;
            v4 = v5;
            w11 = w12;
        }
        else {
            ((s)o2).skipToGroupEnd();
            p4 = p2;
            w11 = w10;
            w1 = w0;
            z2 = z1;
            p5 = p3;
            v4 = v;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, p0, w1, z2, p5, p4, v4, w11, o3, v1, v2) {
                final int $$changed;
                final int $$default;
                final p $badge;
                final w1 $colors;
                final boolean $enabled;
                final p $icon;
                final int $iconPosition;
                final androidx.compose.foundation.interaction.o $interactionSource;
                final p $label;
                final w $modifier;
                final a $onClick;
                final boolean $selected;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$icon = p0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$label = p1;
                    this.$badge = p2;
                    this.$iconPosition = v;
                    this.$colors = w10;
                    this.$interactionSource = o0;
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
                    ExpressiveNavigationBarKt.ExpressiveNavigationBarItem-pli-t6k(this.$selected, this.$onClick, this.$icon, this.$modifier, this.$enabled, this.$label, this.$badge, this.$iconPosition, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final int access$calculateCenteredContentHorizontalPadding(int v, int v1) {
        return v <= 6 ? d.roundToInt(((float)(100 - (v + 3) * 10)) / 2.0f / 100.0f * ((float)v1)) : 0;
    }

    public static final float access$getNavigationBarHeight$p() {
        return ExpressiveNavigationBarKt.i;
    }

    public static final float getStartIconIndicatorHorizontalPadding() {
        return ExpressiveNavigationBarKt.o;
    }

    public static final float getStartIconIndicatorVerticalPadding() {
        return ExpressiveNavigationBarKt.m;
    }

    public static final float getStartIconToLabelPadding() {
        return ExpressiveNavigationBarKt.p;
    }

    public static final float getTopIconIndicatorHorizontalPadding() {
        return ExpressiveNavigationBarKt.l;
    }

    public static final float getTopIconIndicatorToLabelPadding() {
        return ExpressiveNavigationBarKt.n;
    }

    public static final float getTopIconIndicatorVerticalPadding() {
        return ExpressiveNavigationBarKt.k;
    }

    public static final float getTopIconItemVerticalPadding() {
        return ExpressiveNavigationBarKt.j;
    }
}

