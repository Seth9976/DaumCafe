package androidx.compose.material3;

import U7.p;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import kotlin.L;

public abstract class MaterialThemeKt {
    public static final float TextSelectionBackgroundOpacity = 0.4f;
    public static final Z0 a;

    static {
        MaterialThemeKt.a = CompositionLocalKt.staticCompositionLocalOf(MaterialThemeKt.LocalUsingExpressiveTheme.1.INSTANCE);
    }

    public static final void MaterialExpressiveTheme(G g0, d2 d20, Y2 y20, p p0, o o0, int v, int v1) {
        Y2 y22;
        d2 d21;
        G g1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xAC95FA3A);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(g0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(d20) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(y20) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        Y2 y21 = null;
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            G g2 = (v1 & 1) == 0 ? g0 : null;
            d2 d22 = (v1 & 2) == 0 ? d20 : null;
            if((v1 & 4) == 0) {
                y21 = y20;
            }
            Z0 z00 = MaterialThemeKt.a;
            if(((Boolean)((s)o1).consume(z00)).booleanValue()) {
                ((s)o1).startReplaceGroup(0x209B78CB);
                ((s)o1).startReplaceGroup(0x431DCF9F);
                G g3 = g2 == null ? W0.INSTANCE.getColorScheme(((s)o1), 6) : g2;
                ((s)o1).endReplaceGroup();
                ((s)o1).startReplaceGroup(1126029309);
                Y2 y23 = y21 == null ? W0.INSTANCE.getTypography(((s)o1), 6) : y21;
                ((s)o1).endReplaceGroup();
                ((s)o1).startReplaceGroup(0x431DDF95);
                d2 d23 = d22 == null ? W0.INSTANCE.getShapes(((s)o1), 6) : d22;
                ((s)o1).endReplaceGroup();
                MaterialThemeKt.MaterialTheme(g3, d23, y23, p0, ((s)o1), v2 & 0x1C00, 0);
            }
            else {
                ((s)o1).startReplaceGroup(0x209F8CDD);
                CompositionLocalKt.CompositionLocalProvider(z00.provides(Boolean.TRUE), b.rememberComposableLambda(2050809758, true, new p(g2, d22, y21, p0) {
                    final G $colorScheme;
                    final p $content;
                    final d2 $shapes;
                    final Y2 $typography;

                    {
                        this.$colorScheme = g0;
                        this.$shapes = d20;
                        this.$typography = y20;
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
                        MaterialThemeKt.MaterialTheme((this.$colorScheme == null ? I.expressiveLightColorScheme() : this.$colorScheme), (this.$shapes == null ? new d2(null, null, null, null, null, 0x1F, null) : this.$shapes), (this.$typography == null ? new Y2(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFF, null) : this.$typography), this.$content, o0, 0, 0);
                    }
                }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
            }
            ((s)o1).endReplaceGroup();
            y22 = y21;
            g1 = g2;
            d21 = d22;
        }
        else {
            ((s)o1).skipToGroupEnd();
            g1 = g0;
            d21 = d20;
            y22 = y20;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g1, d21, y22, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final G $colorScheme;
                final p $content;
                final d2 $shapes;
                final Y2 $typography;

                {
                    this.$colorScheme = g0;
                    this.$shapes = d20;
                    this.$typography = y20;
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
                    MaterialThemeKt.MaterialExpressiveTheme(this.$colorScheme, this.$shapes, this.$typography, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void MaterialTheme(G g0, d2 d20, Y2 y20, p p0, o o0, int v, int v1) {
        int v5;
        Y2 y21;
        int v4;
        d2 d21;
        int v3;
        int v2;
        G g1;
        o o1 = ((s)o0).startRestartGroup(0x81360482);
        if((v & 6) == 0) {
            if((v1 & 1) == 0) {
                g1 = g0;
                v2 = ((s)o1).changed(g1) ? 4 : 2;
            }
            else {
                g1 = g0;
                v2 = 2;
            }
            v3 = v2 | v;
        }
        else {
            g1 = g0;
            v3 = v;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                d21 = d20;
                v4 = ((s)o1).changed(d21) ? 0x20 : 16;
            }
            else {
                d21 = d20;
                v4 = 16;
            }
            v3 |= v4;
        }
        else {
            d21 = d20;
        }
        if((v & 0x180) == 0) {
            if((v1 & 4) == 0) {
                y21 = y20;
                v5 = ((s)o1).changed(y21) ? 0x100 : 0x80;
            }
            else {
                y21 = y20;
                v5 = 0x80;
            }
            v3 |= v5;
        }
        else {
            y21 = y20;
        }
        if((v1 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v1 & 1) != 0) {
                    g1 = W0.INSTANCE.getColorScheme(((s)o1), 6);
                    v3 &= -15;
                }
                if((v1 & 2) != 0) {
                    d21 = W0.INSTANCE.getShapes(((s)o1), 6);
                    v3 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    y21 = W0.INSTANCE.getTypography(((s)o1), 6);
                    v3 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 1) != 0) {
                    v3 &= -15;
                }
                if((v1 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    v3 &= -897;
                }
            }
            ((s)o1).endDefaults();
            U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, 0.0f, 0L, ((s)o1), 0, 7);
            W w0 = MaterialThemeKt.rememberTextSelectionColors(g1, ((s)o1), v3 & 14);
            CompositionLocalKt.CompositionLocalProvider(new a1[]{I.getLocalColorScheme().provides(g1), IndicationKt.getLocalIndication().provides(u0), androidx.compose.material.ripple.p.getLocalRippleTheme().provides(J.INSTANCE), f2.getLocalShapes().provides(d21), X.getLocalTextSelectionColors().provides(w0), a3.getLocalTypography().provides(y21)}, b.rememberComposableLambda(0xC06D8942, true, new p(y21, p0) {
                final p $content;
                final Y2 $typography;

                {
                    this.$typography = y20;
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
                    TextKt.ProvideTextStyle(this.$typography.getBodyLarge(), this.$content, o0, 0);
                }
            }, ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(g1, d21, y21, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final G $colorScheme;
                final p $content;
                final d2 $shapes;
                final Y2 $typography;

                {
                    this.$colorScheme = g0;
                    this.$shapes = d20;
                    this.$typography = y20;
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
                    MaterialThemeKt.MaterialTheme(this.$colorScheme, this.$shapes, this.$typography, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final Z0 getLocalUsingExpressiveTheme() {
        return MaterialThemeKt.a;
    }

    public static final W rememberTextSelectionColors(G g0, o o0, int v) {
        long v1 = g0.getPrimary-0d7_KjU();
        boolean z = ((s)o0).changed(v1);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new W(v1, b0.copy-wmQWz5c$default(v1, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            ((s)o0).updateRememberedValue(object0);
        }
        return (W)object0;
    }
}

