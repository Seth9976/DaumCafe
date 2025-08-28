package a;

import U7.p;
import android.graphics.Matrix;
import com.kakao.kandinsky.preview.PreviewAnimator;
import com.kakao.kandinsky.preview.PreviewGestureController;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

public final class n0 extends SuspendLambda implements p {
    public final PreviewGestureController a;
    public final PreviewAnimator b;

    public n0(PreviewGestureController previewGestureController0, PreviewAnimator previewAnimator0, d d0) {
        this.a = previewGestureController0;
        this.b = previewAnimator0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new n0(this.a, this.b, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new n0(this.a, this.b, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        r.throwOnFailure(object0);
        this.a.resetGesture();
        Matrix matrix0 = this.a.getGestureMatrix();
        this.b.updateGestureMatrix(matrix0, false);
        return L.INSTANCE;
    }
}

