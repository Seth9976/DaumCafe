package androidx.compose.foundation.gestures;

import O.i;
import U7.q;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u00052\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "z", "LO/i;", "p", "r", "Lkotlin/L;", "invoke-d-4ec7I", "(FJF)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt.rememberTransformableState.1.1 extends Lambda implements q {
    final a2 $lambdaState;

    public TransformableStateKt.rememberTransformableState.1.1(a2 a20) {
        this.$lambdaState = a20;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke-d-4ec7I(((Number)object0).floatValue(), ((i)object1).unbox-impl(), ((Number)object2).floatValue());
        return L.INSTANCE;
    }

    public final void invoke-d-4ec7I(float f, long v, float f1) {
        ((q)this.$lambdaState.getValue()).invoke(f, i.box-impl(v), f1);
    }
}

