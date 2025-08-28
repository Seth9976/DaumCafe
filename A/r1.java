package a;

import U7.p;
import androidx.room.i;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import t7.g;
import t7.l;

public final class r1 extends SuspendLambda implements p {
    public int a;
    public final b b;

    public r1(b b0, d d0) {
        this.b = b0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new r1(this.b, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new r1(this.b, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                this.a = 1;
                this.b.c.getClass();
                l l0 = (l)this.b.c.a;
                g g0 = new g(l0, System.currentTimeMillis() - 86400000L);
                Object object2 = i.execute(l0.a, true, g0, this);
                if(object2 != a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                return object2 == object1 ? object1 : L.INSTANCE;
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

