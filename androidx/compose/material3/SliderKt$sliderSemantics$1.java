package androidx.compose.material3;

import U7.a;
import U7.l;
import Z7.B;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import i0.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SliderKt.sliderSemantics.1 extends Lambda implements l {
    final boolean $enabled;
    final SliderState $state;

    public SliderKt.sliderSemantics.1(boolean z, SliderState sliderState0) {
        this.$enabled = z;
        this.$state = sliderState0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        if(!this.$enabled) {
            SemanticsPropertiesKt.disabled(w0);
        }
        SemanticsPropertiesKt.setProgress$default(w0, null, new l() {
            final SliderState $state;

            {
                this.$state = sliderState0;
                super(1);
            }

            public final Boolean invoke(float f) {
                float f1 = B.coerceIn(f, ((Number)this.$state.getValueRange().getStart()).floatValue(), ((Number)this.$state.getValueRange().getEndInclusive()).floatValue());
                boolean z = false;
                if(this.$state.getSteps() > 0) {
                    int v = this.$state.getSteps();
                    if(v + 1 >= 0) {
                        float f2 = f1;
                        float f3 = f2;
                        for(int v1 = 0; true; ++v1) {
                            float f4 = b.lerp(((Number)this.$state.getValueRange().getStart()).floatValue(), ((Number)this.$state.getValueRange().getEndInclusive()).floatValue(), ((float)v1) / ((float)(this.$state.getSteps() + 1)));
                            float f5 = f4 - f1;
                            if(Math.abs(f5) <= f2) {
                                f2 = Math.abs(f5);
                                f3 = f4;
                            }
                            if(v1 == v + 1) {
                                break;
                            }
                        }
                        f1 = f3;
                    }
                }
                if(f1 != this.$state.getValue()) {
                    if(f1 != this.$state.getValue()) {
                        if(this.$state.getOnValueChange$material3_release() == null) {
                            this.$state.setValue(f1);
                        }
                        else {
                            l l0 = this.$state.getOnValueChange$material3_release();
                            if(l0 != null) {
                                l0.invoke(f1);
                            }
                        }
                    }
                    a a0 = this.$state.getOnValueChangeFinished();
                    if(a0 != null) {
                        a0.invoke();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).floatValue());
            }
        }, 1, null);
    }
}

