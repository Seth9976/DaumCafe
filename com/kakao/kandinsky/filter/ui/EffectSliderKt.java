package com.kakao.kandinsky.filter.ui;

import U7.l;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import com.kakao.kandinsky.filter.contract.EffectMenu;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001AM\u0010\n\u001A\u00020\u00052\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "menu", "", "value", "Lkotlin/Function1;", "Lkotlin/L;", "updateValue", "Lkotlin/Function2;", "Lkotlinx/coroutines/V;", "onDragStopped", "EffectSlider", "(Lcom/kakao/kandinsky/filter/contract/EffectMenu;FLU7/l;LU7/p;Landroidx/compose/runtime/o;I)V", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class EffectSliderKt {
    public static final void EffectSlider(EffectMenu effectMenu0, float f, l l0, p p0, o o0, int v) {
        A.checkNotNullParameter(effectMenu0, "menu");
        A.checkNotNullParameter(l0, "updateValue");
        A.checkNotNullParameter(p0, "onDragStopped");
        o o1 = ((s)o0).startRestartGroup(2107251541);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(effectMenu0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v & 0x380) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0x1C00) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x800 : 0x400);
        }
        if((v1 & 5851) != 1170 || !((s)o1).getSkipping()) {
            KDSliderKt.KDSlider(null, false, f, l0, 0.0f, p0, false, null, 0, Z7.A.rangeTo(((Number)effectMenu0.getRange().getStart()).floatValue(), ((Number)effectMenu0.getRange().getEndInclusive()).floatValue()), o1, v1 << 3 & 0x1C00 | (v1 << 3 & 0x380 | 0x180000) | v1 << 6 & 0x70000, 403);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(effectMenu0, f, l0, p0, v) {
                final int $$changed;
                final EffectMenu $menu;
                final p $onDragStopped;
                final l $updateValue;
                final float $value;

                {
                    this.$menu = effectMenu0;
                    this.$value = f;
                    this.$updateValue = l0;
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
                    EffectSliderKt.EffectSlider(this.$menu, this.$value, this.$updateValue, this.$onDragStopped, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

