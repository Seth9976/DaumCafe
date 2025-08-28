package androidx.compose.material3.carousel;

import U7.p;
import androidx.compose.runtime.saveable.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/material3/carousel/o;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/material3/carousel/o;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CarouselState.Companion.Saver.1 extends Lambda implements p {
    public static final CarouselState.Companion.Saver.1 INSTANCE;

    static {
        CarouselState.Companion.Saver.1.INSTANCE = new CarouselState.Companion.Saver.1();
    }

    public CarouselState.Companion.Saver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((o)object1));
    }

    public final List invoke(l l0, o o0) {
        return h0.listOf(new Object[]{o0.getPagerState$material3_release().getCurrentPage(), o0.getPagerState$material3_release().getCurrentPageOffsetFraction(), o0.getPagerState$material3_release().getPageCount()});
    }
}

