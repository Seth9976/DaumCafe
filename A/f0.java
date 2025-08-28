package a;

import U7.p;
import com.kakao.kandinsky.KandinskyActivity;
import d.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;

public final class f0 extends SuspendLambda implements p {
    public int a;
    public final KandinskyActivity b;

    public f0(KandinskyActivity kandinskyActivity0, d d0) {
        this.b = kandinskyActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new f0(this.b, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new f0(this.b, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                e e0 = new e(this.b.a().getUiState());
                b0 b00 = new b0(this.b, null);
                this.a = 1;
                return j.collectLatest(e0, b00, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

