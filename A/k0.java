package a;

import U7.p;
import android.content.Context;
import com.kakao.kandinsky.KandinskyActivity;
import d.k;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class k0 extends SuspendLambda implements p {
    public int a;
    public final KandinskyActivity b;
    public final Context c;

    public k0(KandinskyActivity kandinskyActivity0, Context context0, d d0) {
        this.b = kandinskyActivity0;
        this.c = context0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new k0(this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new k0(this.b, this.c, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = j.distinctUntilChangedBy(new k(this.b.a().getUiState()), g0.a);
                com.kakao.kandinsky.a a0 = new com.kakao.kandinsky.a(this.c, null);
                this.a = 1;
                return j.collectLatest(h0, a0, this) == object1 ? object1 : L.INSTANCE;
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

