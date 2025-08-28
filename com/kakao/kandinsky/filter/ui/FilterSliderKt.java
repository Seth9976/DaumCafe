package com.kakao.kandinsky.filter.ui;

import U7.l;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.designsystem.common.KDSliderKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001AM\u0010\n\u001A\u00020\u00052\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0018\u0010\t\u001A\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Filter;", "currentFilter", "", "intensity", "Lkotlin/Function1;", "Lkotlin/L;", "updateIntensityValue", "Lkotlin/Function2;", "Lkotlinx/coroutines/V;", "onDragStopped", "FilterSlider", "(Lcom/kakao/kandinsky/core/kdphoto/Filter;FLU7/l;LU7/p;Landroidx/compose/runtime/o;I)V", "filter_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class FilterSliderKt {
    public static final void FilterSlider(Filter filter0, float f, l l0, p p0, o o0, int v) {
        A.checkNotNullParameter(filter0, "currentFilter");
        A.checkNotNullParameter(l0, "updateIntensityValue");
        A.checkNotNullParameter(p0, "onDragStopped");
        o o1 = ((s)o0).startRestartGroup(0x331420EF);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(filter0) ? 4 : 2) | v : v;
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
            boolean z = filter0.isOriginalFilter();
            boolean z1 = true;
            ((s)o1).startReplaceGroup(-2072814972);
            if((v1 & 0x380) != 0x100) {
                z1 = false;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = new l(l0) {
                    final l $updateIntensityValue;

                    {
                        this.$updateIntensityValue = l0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f) {
                        this.$updateIntensityValue.invoke(((float)(f / 100.0f)));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            KDSliderKt.KDSlider(null, !z, f * 100.0f, ((l)object0), 100.0f, p0, false, null, 0, Z7.A.rangeTo(0.0f, 100.0f), ((s)o1), v1 << 6 & 0x70000 | 0x6186000, 0x81);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(filter0, f, l0, p0, v) {
                final int $$changed;
                final Filter $currentFilter;
                final float $intensity;
                final p $onDragStopped;
                final l $updateIntensityValue;

                {
                    this.$currentFilter = filter0;
                    this.$intensity = f;
                    this.$updateIntensityValue = l0;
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
                    FilterSliderKt.FilterSlider(this.$currentFilter, this.$intensity, this.$updateIntensityValue, this.$onDragStopped, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

