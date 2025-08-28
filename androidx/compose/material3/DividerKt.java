package androidx.compose.material3;

import O.r;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.w;
import g0.e;
import g0.j;
import kotlin.L;
import kotlin.f;

public abstract class DividerKt {
    @f
    public static final void Divider-9IZ8Weo(w w0, float f, long v, o o0, int v1, int v2) {
        long v4;
        float f1;
        w w1;
        long v5;
        float f2;
        w w2;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x5D216D69);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                f2 = (v2 & 2) == 0 ? f : r0.INSTANCE.getThickness-D9Ej5fM();
                v5 = (v2 & 4) == 0 ? v : r0.INSTANCE.getColor(((s)o1), 6);
            }
            else {
                ((s)o1).skipToGroupEnd();
                w2 = w0;
                f2 = f;
                v5 = v;
            }
            ((s)o1).endDefaults();
            ((s)o1).startReplaceGroup(-433645095);
            float f3 = j.equals-impl0(f2, j.Companion.getHairline-D9Ej5fM()) ? j.constructor-impl(1.0f / ((e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).getDensity()) : f2;
            ((s)o1).endReplaceGroup();
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), f3), v5, null, 2, null), ((s)o1), 0);
            w1 = w2;
            f1 = f2;
            v4 = v5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f1 = f;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, f1, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $thickness;

                {
                    this.$modifier = w0;
                    this.$thickness = f;
                    this.$color = v;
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
                    DividerKt.Divider-9IZ8Weo(this.$modifier, this.$thickness, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void HorizontalDivider-9IZ8Weo(w w0, float f, long v, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x47A9D25);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    w0 = w.Companion;
                }
                if((v2 & 2) != 0) {
                    f = r0.INSTANCE.getThickness-D9Ej5fM();
                }
                if((v2 & 4) != 0) {
                    v = r0.INSTANCE.getColor(((s)o1), 6);
                    v3 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
            }
            ((s)o1).endDefaults();
            int v4 = 1;
            w w1 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), f);
            if(((v3 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(v)) && (v3 & 0x180) != 0x100) {
                v4 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v3 & 0x70) == 0x20 ? 1 : 0) | v4) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(f, v) {
                    final long $color;
                    final float $thickness;

                    {
                        this.$thickness = f;
                        this.$color = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = drawScope0.toPx-0680j_4(this.$thickness);
                        long v = O.j.Offset(0.0f, drawScope0.toPx-0680j_4(this.$thickness) / 2.0f);
                        long v1 = O.j.Offset(r.getWidth-impl(drawScope0.getSize-NH-jbRc()), drawScope0.toPx-0680j_4(this.$thickness) / 2.0f);
                        DrawScope.drawLine-NGM6Ib0$default(drawScope0, this.$color, v, v1, f, 0, null, 0.0f, null, 0, 0x1F0, null);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w1, ((l)object0), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, f, v, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $thickness;

                {
                    this.$modifier = w0;
                    this.$thickness = f;
                    this.$color = v;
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
                    DividerKt.HorizontalDivider-9IZ8Weo(this.$modifier, this.$thickness, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void VerticalDivider-9IZ8Weo(w w0, float f, long v, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xA4840393);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    w0 = w.Companion;
                }
                if((v2 & 2) != 0) {
                    f = r0.INSTANCE.getThickness-D9Ej5fM();
                }
                if((v2 & 4) != 0) {
                    v = r0.INSTANCE.getColor(((s)o1), 6);
                    v3 &= -897;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
            }
            ((s)o1).endDefaults();
            int v4 = 1;
            w w1 = SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(w0, 0.0f, 1, null), f);
            if(((v3 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(v)) && (v3 & 0x180) != 0x100) {
                v4 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((((v3 & 0x70) == 0x20 ? 1 : 0) | v4) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(f, v) {
                    final long $color;
                    final float $thickness;

                    {
                        this.$thickness = f;
                        this.$color = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = drawScope0.toPx-0680j_4(this.$thickness);
                        long v = O.j.Offset(drawScope0.toPx-0680j_4(this.$thickness) / 2.0f, 0.0f);
                        long v1 = O.j.Offset(drawScope0.toPx-0680j_4(this.$thickness) / 2.0f, r.getHeight-impl(drawScope0.getSize-NH-jbRc()));
                        DrawScope.drawLine-NGM6Ib0$default(drawScope0, this.$color, v, v1, f, 0, null, 0.0f, null, 0, 0x1F0, null);
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w1, ((l)object0), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, f, v, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final w $modifier;
                final float $thickness;

                {
                    this.$modifier = w0;
                    this.$thickness = f;
                    this.$color = v;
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
                    DividerKt.VerticalDivider-9IZ8Weo(this.$modifier, this.$thickness, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }
}

