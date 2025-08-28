package androidx.compose.material3;

import U7.l;
import g0.A;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lg0/A;", "it", "Lkotlin/L;", "invoke-ozmzZPI", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SliderKt.SliderImpl.1.1.1 extends Lambda implements l {
    final SliderState $state;

    public SliderKt.SliderImpl.1.1.1(SliderState sliderState0) {
        this.$state = sliderState0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke-ozmzZPI(((A)object0).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-ozmzZPI(long v) {
        this.$state.setThumbWidth$material3_release(((float)A.getWidth-impl(v)));
    }
}

