package a;

import U7.p;
import androidx.room.i;
import com.kakao.kandinsky.b;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import t7.j;
import t7.l;

public final class v1 extends SuspendLambda implements p {
    public int a;
    public final b b;
    public final List c;

    public v1(b b0, List list0, d d0) {
        this.b = b0;
        this.c = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new v1(this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new v1(this.b, this.c, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                this.a = 1;
                l l0 = (l)this.b.c.a;
                j j0 = new j(l0, this.c);
                Object object2 = i.execute(l0.a, true, j0, this);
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

