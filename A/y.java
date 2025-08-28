package a;

import U7.p;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

public final class y extends SuspendLambda implements p {
    public final KandinskyActivity a;
    public final Orientation b;

    public y(KandinskyActivity kandinskyActivity0, Orientation orientation0, d d0) {
        this.a = kandinskyActivity0;
        this.b = orientation0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new y(this.a, this.b, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new y(this.a, this.b, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        r.throwOnFailure(object0);
        KandinskyActivity.a(this.a, this.b == Orientation.Landscape);
        return L.INSTANCE;
    }
}

