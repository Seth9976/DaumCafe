package coil.compose;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.v;
import kotlinx.coroutines.flow.i;

public final class g implements v, i {
    public final AsyncImagePainter b;

    public g(AsyncImagePainter asyncImagePainter0) {
        super();
        this.b = asyncImagePainter0;
    }

    public final Object emit(f f0, d d0) {
        Object object0 = coil.compose.AsyncImagePainter.onRemembered.1.invokeSuspend$updateState(this.b, f0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((f)object0), d0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof i) || !(object0 instanceof v) ? false : A.areEqual(this.getFunctionDelegate(), ((v)object0).getFunctionDelegate());
    }

    @Override  // kotlin.jvm.internal.v
    public final h getFunctionDelegate() {
        return new AdaptedFunctionReference(2, this.b, AsyncImagePainter.class, "updateState", "updateState(Lcoil/compose/AsyncImagePainter$State;)V", 4);
    }

    @Override
    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }
}

