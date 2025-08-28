package androidx.compose.material3;

import U7.l;
import androidx.compose.animation.core.d;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/d;", "", "Landroidx/compose/animation/core/i;", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/d;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.settleAppBarBottom.2 extends Lambda implements l {
    final Ref.FloatRef $lastValue;
    final Ref.FloatRef $remainingVelocity;
    final i $state;

    public AppBarKt.settleAppBarBottom.2(Ref.FloatRef ref$FloatRef0, i i0, Ref.FloatRef ref$FloatRef1) {
        this.$lastValue = ref$FloatRef0;
        this.$state = i0;
        this.$remainingVelocity = ref$FloatRef1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((d)object0));
        return L.INSTANCE;
    }

    public final void invoke(d d0) {
        float f = ((Number)d0.getValue()).floatValue() - this.$lastValue.element;
        float f1 = ((j)this.$state).getHeightOffset();
        ((j)this.$state).setHeightOffset(f1 + f);
        float f2 = Math.abs(f1 - ((j)this.$state).getHeightOffset());
        this.$lastValue.element = ((Number)d0.getValue()).floatValue();
        this.$remainingVelocity.element = ((Number)d0.getVelocity()).floatValue();
        if(Math.abs(f - f2) > 0.5f) {
            d0.cancelAnimation();
        }
    }
}

