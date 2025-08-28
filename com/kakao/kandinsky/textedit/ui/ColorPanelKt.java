package com.kakao.kandinsky.textedit.ui;

import U7.a;
import U7.p;
import U7.r;
import W7.d;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.s;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import com.kakao.kandinsky.designsystem.common.FunctionStateKt;
import com.kakao.kandinsky.designsystem.common.ItemSliderKt;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import com.kakao.kandinsky.textedit.contract.InputState;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001AM\u0010\n\u001A\u00020\b2\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00002\u0006\u0010\u0005\u001A\u00020\u00012\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000B\"\u001A\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/textedit/contract/InputState;", "", "alpha", "Landroidx/compose/ui/graphics/b0;", "color", "alphaDefaultValue", "Lkotlin/Function2;", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "onDragStopped", "ColorPanel", "(Lcom/kakao/kandinsky/textedit/contract/InputState;Lcom/kakao/kandinsky/textedit/contract/InputState;FLU7/p;Landroidx/compose/runtime/o;I)V", "", "Lcom/kakao/kandinsky/textedit/ui/PaletteColor;", "PALETTE_COLOR_LIST", "Ljava/util/List;", "textedit_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ColorPanelKt {
    private static final List PALETTE_COLOR_LIST;

    static {
        ColorPanelKt.PALETTE_COLOR_LIST = h0.listOf(new PaletteColor[]{new PaletteColor(e0.Color(0xFFFFFFFFL), false, null, 6, null), new PaletteColor(e0.Color(0xFFDDDDDDL), false, null, 6, null), new PaletteColor(e0.Color(0xFF9D9D9DL), false, null, 6, null), new PaletteColor(e0.Color(0xFF666666L), false, null, 6, null), new PaletteColor(e0.Color(0xFF444444L), true, null, 4, null), new PaletteColor(e0.Color(0xFF171717L), true, s.BorderStroke-cXLIe8U(1.0f, e0.Color(0xFF2D2D2DL)), null), new PaletteColor(e0.Color(0xFFEE2323L), false, null, 6, null), new PaletteColor(e0.Color(0xFFF89009L), false, null, 6, null), new PaletteColor(e0.Color(0xFFF3C000L), false, null, 6, null), new PaletteColor(e0.Color(0xFF0DB4A0L), false, null, 6, null), new PaletteColor(e0.Color(0xFF006DD7L), false, null, 6, null), new PaletteColor(e0.Color(0xFF8A3DB6L), false, null, 6, null), new PaletteColor(e0.Color(0xFF7E98B1L), false, null, 6, null), new PaletteColor(e0.Color(0xFFFFC1C8L), false, null, 6, null), new PaletteColor(e0.Color(0xFFFFC9AFL), false, null, 6, null), new PaletteColor(e0.Color(0xFFF6E199L), false, null, 6, null), new PaletteColor(e0.Color(0xFF9FEEC3L), false, null, 6, null), new PaletteColor(e0.Color(0xFF99CEFAL), false, null, 6, null), new PaletteColor(e0.Color(0xFFC1BEF9L), false, null, 6, null), new PaletteColor(e0.Color(0xFFC0D1E7L), false, null, 6, null), new PaletteColor(e0.Color(0xFFEF5369L), false, null, 6, null), new PaletteColor(e0.Color(0xFFEF6F53L), false, null, 6, null), new PaletteColor(e0.Color(0xFFA6BC00L), false, null, 6, null), new PaletteColor(e0.Color(0xFF409D00L), false, null, 6, null), new PaletteColor(e0.Color(0xFF0593D3L), false, null, 6, null), new PaletteColor(e0.Color(0xFF6164C6L), false, null, 6, null), new PaletteColor(e0.Color(0xFF8CB3BEL), false, null, 6, null), new PaletteColor(e0.Color(0xFF781B33L), true, null, 4, null), new PaletteColor(e0.Color(4287970100L), true, null, 4, null), new PaletteColor(e0.Color(0xFF5F6D2BL), true, null, 4, null), new PaletteColor(e0.Color(0xFF1B711DL), true, null, 4, null), new PaletteColor(e0.Color(0xFF1A5490L), true, null, 4, null), new PaletteColor(e0.Color(0xFF5733B1L), true, null, 4, null), new PaletteColor(e0.Color(0xFF456771L), true, null, 4, null)});
    }

    public static final void ColorPanel(InputState inputState0, InputState inputState1, float f, p p0, o o0, int v) {
        A.checkNotNullParameter(inputState0, "alpha");
        A.checkNotNullParameter(inputState1, "color");
        A.checkNotNullParameter(p0, "onDragStopped");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xF1CB48B3);
        int v1 = (v & 14) == 0 ? (((androidx.compose.runtime.s)o1).changed(inputState0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changed(inputState1) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changed(f) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o1, 0);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f1 = ((androidx.compose.runtime.s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((androidx.compose.runtime.s)o1), w0);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a0 = f2.getConstructor();
            if(((androidx.compose.runtime.s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((androidx.compose.runtime.s)o1).startReusableNode();
            if(((androidx.compose.runtime.s)o1).getInserting()) {
                ((androidx.compose.runtime.s)o1).createNode(a0);
            }
            else {
                ((androidx.compose.runtime.s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((androidx.compose.runtime.s)o1));
            p p1 = z.e(f2, o2, n00, o2, f1);
            if(((androidx.compose.runtime.s)o2).getInserting() || !A.areEqual(((androidx.compose.runtime.s)o2).rememberedValue(), v2)) {
                z.w(v2, ((androidx.compose.runtime.s)o2), v2, p1);
            }
            Updater.set-impl(((androidx.compose.runtime.s)o2), w1, f2.getSetModifier());
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 20.0f), ((androidx.compose.runtime.s)o1), 6);
            int v3 = ColorPanelKt.PALETTE_COLOR_LIST.size();
            int v4 = 0;
            Iterator iterator0 = ColorPanelKt.PALETTE_COLOR_LIST.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    v4 = -1;
                    break;
                }
                Object object0 = iterator0.next();
                if(b0.equals-impl0(((PaletteColor)object0).getColorValue-0d7_KjU(), ((b0)inputState1.getValue()).unbox-impl())) {
                    break;
                }
                ++v4;
            }
            ((androidx.compose.runtime.s)o1).startReplaceGroup(-1359050264);
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((((v1 & 0x70) == 0x20 ? 1 : 0) | ((v1 & 14) == 4 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(inputState1, inputState0) {
                    final InputState $alpha;
                    final InputState $color;

                    {
                        this.$color = inputState0;
                        this.$alpha = inputState1;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(boolean z, int v) {
                        b0 b00 = b0.box-impl(((PaletteColor)ColorPanelKt.access$getPALETTE_COLOR_LIST$p().get(v)).getColorValue-0d7_KjU());
                        this.$color.getOnChange().invoke(b00);
                        if(((Number)this.$alpha.getValue()).floatValue() == 0.0f) {
                            this.$alpha.getOnChange().invoke(100.0f);
                        }
                    }
                };
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            ((androidx.compose.runtime.s)o1).endReplaceGroup();
            ItemSliderKt.ItemSlider(null, v3, v4, FunctionStateKt.skippableLambda(((p)object1), ((androidx.compose.runtime.s)o1), 0), null, b.rememberComposableLambda(0x7DC049EC, true, new r(inputState0) {
                final InputState $alpha;

                {
                    this.$alpha = inputState0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, int v, o o0, int v1) {
                    int v2 = (v1 & 14) == 0 ? v1 | (((androidx.compose.runtime.s)o0).changed(z) ? 4 : 2) : v1;
                    if((v1 & 0x70) == 0) {
                        v2 |= (((androidx.compose.runtime.s)o0).changed(v) ? 0x20 : 16);
                    }
                    if((v2 & 731) == 0x92 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                        ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                        return;
                    }
                    if(z) {
                        PaletteColor paletteColor0 = (PaletteColor)ColorPanelKt.access$getPALETTE_COLOR_LIST$p().get(v);
                        String s = String.valueOf(d.roundToInt(((Number)this.$alpha.getValue()).floatValue()));
                        k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getHeadlineMedium();
                        TextKt.Text--4IGK_g(s, null, (paletteColor0.isDarkColor() ? b0.copy-wmQWz5c$default(b0.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : b0.Companion.getBlack-0d7_KjU()), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0, 0, 0xFFFA);
                    }
                }
            }, ((androidx.compose.runtime.s)o1), 54), ComposableSingletons.ColorPanelKt.INSTANCE.getLambda-1$textedit_release(), ((androidx.compose.runtime.s)o1), 0x1B0000, 17);
            KDSliderKt.KDSlider(null, false, ((Number)inputState0.getValue()).floatValue(), inputState0.getOnChange(), f, p0, false, null, 0, Z7.A.rangeTo(0.0f, 100.0f), ((androidx.compose.runtime.s)o1), 0xE000 & v1 << 6 | 0x180000 | v1 << 6 & 0x70000, 387);
            ((androidx.compose.runtime.s)o1).endNode();
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(inputState0, inputState1, f, p0, v) {
                final int $$changed;
                final InputState $alpha;
                final float $alphaDefaultValue;
                final InputState $color;
                final p $onDragStopped;

                {
                    this.$alpha = inputState0;
                    this.$color = inputState1;
                    this.$alphaDefaultValue = f;
                    this.$onDragStopped = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ColorPanelKt.ColorPanel(this.$alpha, this.$color, this.$alphaDefaultValue, this.$onDragStopped, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

