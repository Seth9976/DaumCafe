package androidx.compose.material3;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {0}, l = {636}, m = "snapElevation", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class FloatingActionButtonElevationAnimatable.snapElevation.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public FloatingActionButtonElevationAnimatable.snapElevation.1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable0, kotlin.coroutines.d d0) {
        FloatingActionButtonElevationAnimatable.this = floatingActionButtonElevationAnimatable0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return FloatingActionButtonElevationAnimatable.access$snapElevation(FloatingActionButtonElevationAnimatable.this, this);
    }
}

