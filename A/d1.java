package a;

import U7.p;
import com.kakao.kandinsky.preview.PreviewAnimator;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

public final class d1 extends SuspendLambda implements p {
    public final PreviewAnimator a;
    public final int b;
    public final int c;

    public d1(PreviewAnimator previewAnimator0, int v, int v1, d d0) {
        this.a = previewAnimator0;
        this.b = v;
        this.c = v1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new d1(this.a, this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((d1)this.create(((V)object0), ((d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        r.throwOnFailure(object0);
        this.a.startBounceAnimation(this.b, this.c);
        return L.INSTANCE;
    }
}

