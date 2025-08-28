package androidx.compose.material3;

import G.S;
import U7.a;
import U7.p;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.U;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.m;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.w;
import g0.j;
import kotlin.L;

public abstract class RadioButtonKt {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        RadioButtonKt.a = 2.0f;
        RadioButtonKt.b = 12.0f;
        RadioButtonKt.c = 2.0f;
    }

    public static final void RadioButton(boolean z, a a0, w w0, boolean z1, I1 i10, o o0, androidx.compose.runtime.o o1, int v, int v1) {
        o o3;
        I1 i12;
        boolean z2;
        w w1;
        w w4;
        a2 a22;
        boolean z3;
        w w2;
        o o4;
        I1 i13;
        int v3;
        I1 i11;
        int v2;
        androidx.compose.runtime.o o2 = ((s)o1).startRestartGroup(408580840);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o2).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o2).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o2).changed(w0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o2).changed(z1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                i11 = i10;
                v3 = ((s)o2).changed(i11) ? 0x4000 : 0x2000;
            }
            else {
                i11 = i10;
                v3 = 0x2000;
            }
            v2 |= v3;
        }
        else {
            i11 = i10;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o2).changed(o0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o2).getSkipping()) {
            ((s)o2).startDefaults();
            if((v & 1) == 0 || ((s)o2).getDefaultsInvalid()) {
                w w3 = (v1 & 4) == 0 ? w0 : w.Companion;
                boolean z4 = (v1 & 8) == 0 ? z1 : true;
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    i11 = J1.INSTANCE.colors(((s)o2), 6);
                }
                if((v1 & 0x20) == 0) {
                    i13 = i11;
                    o4 = o0;
                    w2 = w3;
                    z3 = z4;
                }
                else {
                    z3 = z4;
                    i13 = i11;
                    o4 = null;
                    w2 = w3;
                }
            }
            else {
                ((s)o2).skipToGroupEnd();
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                i13 = i11;
                o4 = o0;
                w2 = w0;
                z3 = z1;
            }
            ((s)o2).endDefaults();
            a2 a20 = AnimateAsStateKt.animateDpAsState-AjpBEmI((z ? RadioButtonKt.b / 2.0f : 0.0f), f.tween$default(100, 0, null, 6, null), null, null, ((s)o2), 0x30, 12);
            a2 a21 = i13.radioColor$material3_release(z3, z, ((s)o2), v2 >> 6 & 0x380 | (v2 >> 9 & 14 | v2 << 3 & 0x70));
            ((s)o2).startReplaceGroup(0x4F1A0A60);
            if(a0 == null) {
                a22 = a20;
                w4 = w.Companion;
            }
            else {
                int v4 = l.Companion.getRadioButton-o7Vup1c();
                U u0 = N1.rippleOrFallbackImplementation-9IZ8Weo(false, j.constructor-impl(S.INSTANCE.getStateLayerSize-D9Ej5fM() / 2.0f), 0L, ((s)o2), 54, 4);
                l l0 = l.box-impl(v4);
                a22 = a20;
                w4 = SelectableKt.selectable-O2vRcR0(w.Companion, z, o4, u0, z3, l0, a0);
            }
            ((s)o2).endReplaceGroup();
            w w5 = a0 == null ? w.Companion : O0.minimumInteractiveComponentSize(w.Companion);
            w w6 = SizeKt.requiredSize-3ABfNKs(PaddingKt.padding-3ABfNKs(SizeKt.wrapContentSize$default(w2.then(w5).then(w4), g.Companion.getCenter(), false, 2, null), RadioButtonKt.a), S.INSTANCE.getIconSize-D9Ej5fM());
            boolean z5 = ((s)o2).changed(a21);
            boolean z6 = ((s)o2).changed(a22);
            Object object0 = ((s)o2).rememberedValue();
            if((z5 | z6) != 0 || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new U7.l(a21, a22) {
                    final a2 $dotRadius;
                    final a2 $radioColor;

                    {
                        this.$radioColor = a20;
                        this.$dotRadius = a21;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((DrawScope)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(DrawScope drawScope0) {
                        float f = drawScope0.toPx-0680j_4(RadioButtonKt.access$getRadioStrokeWidth$p());
                        DrawScope.drawCircle-VaOC9Bg$default(drawScope0, ((b0)this.$radioColor.getValue()).unbox-impl(), drawScope0.toPx-0680j_4(j.constructor-impl(S.INSTANCE.getIconSize-D9Ej5fM() / 2.0f)) - f / 2.0f, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.o(f, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
                        if(j.compareTo-0680j_4(((j)this.$dotRadius.getValue()).unbox-impl(), 0.0f) > 0) {
                            DrawScope.drawCircle-VaOC9Bg$default(drawScope0, ((b0)this.$radioColor.getValue()).unbox-impl(), drawScope0.toPx-0680j_4(((j)this.$dotRadius.getValue()).unbox-impl()) - f / 2.0f, 0L, 0.0f, m.INSTANCE, null, 0, 108, null);
                        }
                    }
                };
                ((s)o2).updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w6, ((U7.l)object0), ((s)o2), 0);
            w1 = w2;
            z2 = z3;
            i12 = i13;
            o3 = o4;
        }
        else {
            ((s)o2).skipToGroupEnd();
            w1 = w0;
            z2 = z1;
            i12 = i11;
            o3 = o0;
        }
        u1 u10 = ((s)o2).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, w1, z2, i12, o3, v, v1) {
                final int $$changed;
                final int $$default;
                final I1 $colors;
                final boolean $enabled;
                final o $interactionSource;
                final w $modifier;
                final a $onClick;
                final boolean $selected;

                {
                    this.$selected = z;
                    this.$onClick = a0;
                    this.$modifier = w0;
                    this.$enabled = z1;
                    this.$colors = i10;
                    this.$interactionSource = o0;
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
                    RadioButtonKt.RadioButton(this.$selected, this.$onClick, this.$modifier, this.$enabled, this.$colors, this.$interactionSource, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final float access$getRadioStrokeWidth$p() {
        return RadioButtonKt.c;
    }
}

